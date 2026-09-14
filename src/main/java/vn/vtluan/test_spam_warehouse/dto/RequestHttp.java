package vn.vtluan.test_spam_warehouse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedHashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestHttp {

    private String method = "GET";
    private String url;
    private Map<String, String> headers = new LinkedHashMap<>();
    private String body;
}