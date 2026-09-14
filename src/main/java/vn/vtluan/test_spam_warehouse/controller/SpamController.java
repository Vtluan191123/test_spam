package vn.vtluan.test_spam_warehouse.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vtluan.test_spam_warehouse.dto.RequestHttp;
import vn.vtluan.test_spam_warehouse.dto.SpamRequest;
import vn.vtluan.test_spam_warehouse.dto.SpamResult;
import vn.vtluan.test_spam_warehouse.services.SpamRunnerService;
import vn.vtluan.test_spam_warehouse.util.CurlParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping("/api/spam")
public class SpamController {

    private static final String CURL_FILE_PATH = "jsonTest/curlSpam.txt";

    private final SpamRunnerService spamRunnerService;

    public SpamController(SpamRunnerService spamRunnerService) {
        this.spamRunnerService = spamRunnerService;
    }

    @PostMapping("/run")
    public SpamResult run(@RequestBody SpamRequest request) throws IOException {
        String curl = Files.readString(Path.of(CURL_FILE_PATH));

        RequestHttp requestHttp = CurlParser.parse(curl);
        return spamRunnerService.spam(requestHttp, request.getConcurrency(), request.getCountRequest(), request.isRequireFile());
    }
}
