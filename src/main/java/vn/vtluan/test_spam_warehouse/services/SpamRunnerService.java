package vn.vtluan.test_spam_warehouse.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import vn.vtluan.test_spam_warehouse.dto.RequestHttp;
import vn.vtluan.test_spam_warehouse.dto.SpamResult;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

@Service
public class SpamRunnerService {

    private static final Logger log = LoggerFactory.getLogger(SpamRunnerService.class);

    private static final String FILE_TEST_SPAM_DIR = "fileTestSpam";

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public SpamRunnerService(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public SpamResult spam(RequestHttp requestHttp, int concurrency, int countRequest, boolean isRequireFile) {
        int threadCount = Math.max(concurrency, 1);
        int totalRequest = Math.max(countRequest, 1);

        HttpMethod method = HttpMethod.valueOf(requestHttp.getMethod());
        HttpEntity<?> entity = isRequireFile
                ? buildMultipartEntity(requestHttp)
                : buildJsonEntity(requestHttp);

        AtomicInteger requestIndex = new AtomicInteger();
        AtomicInteger successCount = new AtomicInteger();
        AtomicInteger failCount = new AtomicInteger();
        AtomicLong totalResponseMs = new AtomicLong();

        log.info("===== SPAM START | {} threads x {} requests | {} {} | isRequireFile={} =====",
                threadCount, totalRequest, method, requestHttp.getUrl(), isRequireFile);

        List<Callable<Void>> tasks = new ArrayList<>(totalRequest);
        for (int i = 0; i < totalRequest; i++) {
            tasks.add(() -> {
                int index = requestIndex.incrementAndGet();
                long start = System.currentTimeMillis();
                try {
                    ResponseEntity<String> response = restTemplate.exchange(
                            requestHttp.getUrl(), method, entity, String.class
                    );
                    long elapsed = System.currentTimeMillis() - start;
                    successCount.incrementAndGet();
                    log.info("[{}/{}] OK   thread={} status={} time={}ms",
                            index, totalRequest, Thread.currentThread().getName(),
                            response.getStatusCode().value(), elapsed);
                } catch (RestClientResponseException e) {
                    long elapsed = System.currentTimeMillis() - start;
                    failCount.incrementAndGet();
                    log.warn("[{}/{}] FAIL thread={} time={}ms status={} body={}",
                            index, totalRequest, Thread.currentThread().getName(),
                            elapsed, e.getStatusCode().value(), e.getResponseBodyAsString());
                } catch (ResourceAccessException e) {
                    long elapsed = System.currentTimeMillis() - start;
                    failCount.incrementAndGet();
                    log.warn("[{}/{}] FAIL thread={} time={}ms error=Không kết nối được tới server: {}",
                            index, totalRequest, Thread.currentThread().getName(),
                            elapsed, e.getMessage());
                } catch (Exception e) {
                    long elapsed = System.currentTimeMillis() - start;
                    failCount.incrementAndGet();
                    log.warn("[{}/{}] FAIL thread={} time={}ms error={}",
                            index, totalRequest, Thread.currentThread().getName(),
                            elapsed, e.getMessage());
                } finally {
                    totalResponseMs.addAndGet(System.currentTimeMillis() - start);
                }
                return null;
            });
        }

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        long start = System.currentTimeMillis();
        try {
            executor.invokeAll(tasks);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Spam bị gián đoạn", e);
        } finally {
            executor.shutdown();
        }
        long duration = System.currentTimeMillis() - start;

        double avgResponseMs = (double) totalResponseMs.get() / totalRequest;

        log.info("===== SPAM DONE  | success={} fail={} duration={}ms avgResponse={}ms =====",
                successCount.get(), failCount.get(), duration, String.format("%.2f", avgResponseMs));

        return new SpamResult(threadCount, totalRequest, successCount.get(), failCount.get(), duration, avgResponseMs);
    }

    private HttpEntity<String> buildJsonEntity(RequestHttp requestHttp) {
        HttpHeaders headers = new HttpHeaders();
        requestHttp.getHeaders().forEach(headers::add);
        return new HttpEntity<>(requestHttp.getBody(), headers);
    }

    private HttpEntity<MultiValueMap<String, Object>> buildMultipartEntity(RequestHttp requestHttp) {
        File file = resolveSpamFile();

        HttpHeaders headers = new HttpHeaders();
        requestHttp.getHeaders().forEach(headers::add);
        headers.remove(HttpHeaders.CONTENT_TYPE);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new FileSystemResource(file));

        String rawBody = requestHttp.getBody();
        if (rawBody != null && !rawBody.isBlank()) {
            try {
                Map<String, Object> fields = objectMapper.readValue(rawBody, new TypeReference<Map<String, Object>>() {
                });
                fields.forEach((key, value) -> {
                    if (value != null) {
                        body.add(key, String.valueOf(value));
                    }
                });
            } catch (IOException e) {
                log.warn("Body trong curl không phải JSON object hợp lệ, bỏ qua việc thêm field form-data: {}", e.getMessage());
            }
        }

        return new HttpEntity<>(body, headers);
    }

    private File resolveSpamFile() {
        Path dir = Path.of(FILE_TEST_SPAM_DIR);
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new UncheckedIOException("Không tạo được thư mục " + FILE_TEST_SPAM_DIR, e);
        }

        try (Stream<Path> stream = Files.list(dir)) {
            return stream.filter(Files::isRegularFile)
                    .findFirst()
                    .map(Path::toFile)
                    .orElseThrow(() -> new IllegalStateException(
                            "Chưa có file nào trong thư mục " + FILE_TEST_SPAM_DIR
                                    + ", hãy thêm 1 file vào đó rồi spam lại"));
        } catch (IOException e) {
            throw new UncheckedIOException("Không đọc được thư mục " + FILE_TEST_SPAM_DIR, e);
        }
    }
}
