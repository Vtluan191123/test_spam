package vn.vtluan.test_spam_warehouse.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;


@Service
public class TestSpamService {

    private final ObjectMapper objectMapper;
    private final RestTemplate restTemplate;
    private final String URL = "http://localhost:8080/api/page/rs-inoutward/create";
    private final String TOKEN = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJxdXluaGJlbGwiLCJhdXRoIjoiMDEsMDEwMiwwMTAzLDAyLDAyMDEsMDIwMiwwMjAzLDAyMDQsMDIwNSwwMywwMzAxLDAzMDIsMDMwMywwMzA0LDAzMDUsMDQsMDQwMSwwNDAyLDA0MDMsMDQwNCwwNDA1LDA1LDA1MDEsMDUwMiwwNTAzLDA1MDQsMDYsMDYwMSwwNjAyLDA2MDMsMDYwNCwwNjA1LDA2MDYsMDcsMDcwMSwwNzAyLDA3MDMsMDcwNCwwNzA1LDA3MDYsMDcwNywwOCwwODAxLDA4MDIsMDgwMywwODA0LDA4MDUsMDgwNiwwODA3LDA5LDA5MDEsMDkwMiwwOTAzLDA5MDQsMDkwNSwxMCwxMDAxLDEwMDIsMTAwMywxMDA0LDEwMDUsMTEsMTEwMSwxMTAyLDEyLDEyMDEsMTIwMiwxMjAzLDEyMDQsMTMsMTMwMSwxMzAyLDEzMDMsMTQsMTQwMSwxNDAyLDE0MDMsMTQwNCwxNSwxNTAxLDE1MDIsMTUwMywxNTA0LDE2LDE2MDEsMTYwMiwxNjAzLDE2MDQsMTYwNSwxNywxOCwxODAxLDE4MDIsMTgwMywxODA0LDE5LDE5MDEsMTkwMiwyMCwyMDAxLDIwMDIsMjAwMywyMDA0LDIwMDUsMjEsMjEwMSwyMTAyLDIxMDMsMjEwNCwyMiwyMjAxLDIyMDIsMjIwMywyMjA0LDIzLDIzMDEsMjMwMiwyMzAzLDIzMDQsMjQsMjQwMSwyNDAyLDI0MDMsMjQwNCwyNSwyNTAxLDI1MDIsMjUwMywyNTA0LDI2LDI2MDEsMjYwMiwyNjAzLDI2MDQsMjcsMjcwMSwyNzAyLDI3MDMsMDEwMSwwMTA0LDI5LDI5MDEsMjkwMiwyOTAzLDI5MDQsMjkwNSwzMCwzMDAxLDMwMDIsMzEsMzEwMSwzMTAyLDMxMDMsMzEwNCwzMTA1LDMxMDYsMzEwNywzMTA4LDMzLDMzMDEsMDcwOCwwNzA5LDA3MTAsMDcxMSwwNzEyLDA3MTMsMDgwOCwyNzAxMDEsMjcwMTAyLDI3MDEwMywyNzAxMDQsMjcwMTA1LDI3MDEwNiwyNzAxMDcsMjcwMTA4LDI3MDEwOSwyNzAxMTAsMjcwMjAxLDI3MDIwMiwyNzAyMDMsMjcwMjA0LDI3MDIwNSwyNzAyMDYsMjcwMjA3LDI3MDIwOCwyNzAyMDksMjcwMjEwLDI3MDMwMSwyNzAzMDIsMjcwMzAzLDI3MDMwNCwyNzAzMDUsMjcwMzA2LDI3MDMwNywyNzAzMDgsMjcwMzA5LDI3MDMxMCwzNywzNzA0LDM3MDMsMzcwMiwzNzAxLDM2LDM2MDQsMzYwMywzNjAyLDM2MDEsMjcwMTExLDI3MDExMiwyNzAyMTEsMjcwMjEyLDI3MDMxMSwyNzAzMTIsMjcwMTEzLDI3MDIxMywyNzAzMTMsMDcxNCwwNzE1LDI3MDExNCwyNzAyMTQsMjcwMzE0LDI3MDExNSwyNzAyMTUsMjcwMzE1LDM1LDM1MDEsMzUwMiwzNTAyMDEsMzUwMjAyLDM1MDMsMzUwMzAxLDM1MDQsMzUwNSwzNTA2LDM1MDcsMzgsMzgwMSwzODAxMDEsMzgwMTAyLDM5LDM5MDEsMzkwMTAxLDM5MDEwMiwzOTAyLDA3MDIwMSwwNzAyMDIsNDAsNDAwMSw0MDAxMDEsNDAwMTAyLDQwMDIsNDAwMjAxLDQwMDIwMiw0MDAzLDQxLDQxMDEsNDEwMiw0MTAzLDQxMDQsMzgwMTAzIiwiaWQiOjE1MjAsImNvbXBhbnlJZCI6MTY0OSwiY29tcGFueU5hbWUiOiJDw7RuZyB0eSBOVFEgY29uIiwidGF4Q29kZSI6IjAxMDAxMDkxMDYtNTA5IiwicGFzc3dvcmRWZXJzaW9uIjo0OSwic2VydmljZSI6IkVJIiwiZXhwIjoxNzYyNTcyMjUxfQ.kGLANPmDqaw6R0rE-UrGQgjTIw90N69INR2-WGjj_PVli70NfvwTvr6OL7hzcsQa3PTM-N5rtxB71P20S9gf7Q";
    private final String TOKEN2 ="eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJxdXluaGJlbGwiLCJhdXRoIjoiMDEsMDEwMiwwMTAzLDAyLDAyMDEsMDIwMiwwMjAzLDAyMDQsMDIwNSwwMywwMzAxLDAzMDIsMDMwMywwMzA0LDAzMDUsMDQsMDQwMSwwNDAyLDA0MDMsMDQwNCwwNDA1LDA1LDA1MDEsMDUwMiwwNTAzLDA1MDQsMDYsMDYwMSwwNjAyLDA2MDMsMDYwNCwwNjA1LDA2MDYsMDcsMDcwMSwwNzAyLDA3MDMsMDcwNCwwNzA1LDA3MDYsMDcwNywwOCwwODAxLDA4MDIsMDgwMywwODA0LDA4MDUsMDgwNiwwODA3LDA5LDA5MDEsMDkwMiwwOTAzLDA5MDQsMDkwNSwxMCwxMDAxLDEwMDIsMTAwMywxMDA0LDEwMDUsMTEsMTEwMSwxMTAyLDEyLDEyMDEsMTIwMiwxMjAzLDEyMDQsMTMsMTMwMSwxMzAyLDEzMDMsMTQsMTQwMSwxNDAyLDE0MDMsMTQwNCwxNSwxNTAxLDE1MDIsMTUwMywxNTA0LDE2LDE2MDEsMTYwMiwxNjAzLDE2MDQsMTYwNSwxNywxOCwxODAxLDE4MDIsMTgwMywxODA0LDE5LDE5MDEsMTkwMiwyMCwyMDAxLDIwMDIsMjAwMywyMDA0LDIwMDUsMjEsMjEwMSwyMTAyLDIxMDMsMjEwNCwyMiwyMjAxLDIyMDIsMjIwMywyMjA0LDIzLDIzMDEsMjMwMiwyMzAzLDIzMDQsMjQsMjQwMSwyNDAyLDI0MDMsMjQwNCwyNSwyNTAxLDI1MDIsMjUwMywyNTA0LDI2LDI2MDEsMjYwMiwyNjAzLDI2MDQsMjcsMjcwMSwyNzAyLDI3MDMsMDEwMSwwMTA0LDI5LDI5MDEsMjkwMiwyOTAzLDI5MDQsMjkwNSwzMCwzMDAxLDMwMDIsMzEsMzEwMSwzMTAyLDMxMDMsMzEwNCwzMTA1LDMxMDYsMzEwNywzMTA4LDMzLDMzMDEsMDcwOCwwNzA5LDA3MTAsMDcxMSwwNzEyLDA3MTMsMDgwOCwyNzAxMDEsMjcwMTAyLDI3MDEwMywyNzAxMDQsMjcwMTA1LDI3MDEwNiwyNzAxMDcsMjcwMTA4LDI3MDEwOSwyNzAxMTAsMjcwMjAxLDI3MDIwMiwyNzAyMDMsMjcwMjA0LDI3MDIwNSwyNzAyMDYsMjcwMjA3LDI3MDIwOCwyNzAyMDksMjcwMjEwLDI3MDMwMSwyNzAzMDIsMjcwMzAzLDI3MDMwNCwyNzAzMDUsMjcwMzA2LDI3MDMwNywyNzAzMDgsMjcwMzA5LDI3MDMxMCwzNywzNzA0LDM3MDMsMzcwMiwzNzAxLDM2LDM2MDQsMzYwMywzNjAyLDM2MDEsMjcwMTExLDI3MDExMiwyNzAyMTEsMjcwMjEyLDI3MDMxMSwyNzAzMTIsMjcwMTEzLDI3MDIxMywyNzAzMTMsMDcxNCwwNzE1LDI3MDExNCwyNzAyMTQsMjcwMzE0LDI3MDExNSwyNzAyMTUsMjcwMzE1LDM1LDM1MDEsMzUwMiwzNTAyMDEsMzUwMjAyLDM1MDMsMzUwMzAxLDM1MDQsMzUwNSwzNTA2LDM1MDcsMzgsMzgwMSwzODAxMDEsMzgwMTAyLDM5LDM5MDEsMzkwMTAxLDM5MDEwMiwzOTAyLDA3MDIwMSwwNzAyMDIsNDAsNDAwMSw0MDAxMDEsNDAwMTAyLDQwMDIsNDAwMjAxLDQwMDIwMiw0MDAzLDQxLDQxMDEsNDEwMiw0MTAzLDQxMDQsMzgwMTAzIiwiaWQiOjE1MjAsImNvbXBhbnlJZCI6MTY0OSwiY29tcGFueU5hbWUiOiJDw7RuZyB0eSBOVFEgY29uIiwidGF4Q29kZSI6IjAxMDAxMDkxMDYtNTA5IiwicGFzc3dvcmRWZXJzaW9uIjo0OSwic2VydmljZSI6IkVJIiwiZXhwIjoxNzYyODQ5MzE4fQ.ZCPG1g8qK9feTMRw-JXC0og3J_yULIoJ3h-blgX_4VhJhO1JLvb-d3QYPX7SwD0qTsra6lEzrmFxo21bL2BaTg";
    public TestSpamService(ObjectMapper objectMapper, RestTemplate restTemplate) {
        this.objectMapper = objectMapper;
        this.restTemplate = restTemplate;
    }

    @Async("taskExecutor")
    public void testSpamGlobal() throws IOException {
        Object req = objectMapper.readValue(
                new File("jsonTest/reqBobyImportWarehouse.json"),
                Object.class
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(TOKEN2);

        HttpEntity<Object> entity = new HttpEntity<>(req, headers);

        try {
            ResponseEntity<Object> response = restTemplate.exchange(
                    URL, HttpMethod.POST, entity, Object.class
            );
            System.out.println("Thread running: " + Thread.currentThread().getName() + " - Response: " + response.getStatusCode());
        } catch (Exception e) {
            System.err.println("Error in thread " + Thread.currentThread().getName() + ": " + e.getMessage());
        }

    }

    @Async("taskExecutor")
    public void testSpamGlobal1() throws IOException {
        Object req = objectMapper.readValue(
                new File("jsonTest/reqBodyExpostWarehouse.json"),
                Object.class
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(TOKEN2);

        HttpEntity<Object> entity = new HttpEntity<>(req, headers);

        try {
            ResponseEntity<Object> response = restTemplate.exchange(
                    URL, HttpMethod.POST, entity, Object.class
            );
            System.out.println("Thread running: " + Thread.currentThread().getName() + " - Response: " + response.getStatusCode());
        } catch (Exception e) {
            System.err.println("Error in thread " + Thread.currentThread().getName() + ": " + e.getMessage());
        }

    }



}
