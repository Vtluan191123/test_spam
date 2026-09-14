package vn.vtluan.test_spam_warehouse.util;

import vn.vtluan.test_spam_warehouse.dto.RequestHttp;

import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * Parse chuỗi curl (copy từ Postman / Chrome DevTools) thành {@link RequestHttp}.
 * Hỗ trợ: -X/--request, -H/--header, -d/--data/--data-raw/--data-binary/--data-urlencode,
 * -u/--user, --url, và URL đứng độc lập (không có flag).
 */
public class CurlParser {

    private CurlParser() {
    }

    public static RequestHttp parse(String curlCommand) {
        if (curlCommand == null || curlCommand.isBlank()) {
            throw new IllegalArgumentException("Chuỗi curl không được để trống");
        }

        // Nối các dòng bị ngắt bởi ký tự tiếp diễn của bash (\) hoặc cmd (^)
        String normalized = curlCommand
                .replace("\r\n", "\n")
                .replaceAll("\\\\\\n", " ")
                .replaceAll("\\^\\n", " ");

        List<String> tokens = tokenize(normalized);

        RequestHttp request = new RequestHttp();
        request.setHeaders(new LinkedHashMap<>());
        String explicitMethod = null;
        StringBuilder body = new StringBuilder();

        int i = 0;
        // Bỏ qua token "curl" đầu tiên nếu có
        if (!tokens.isEmpty() && tokens.get(0).equalsIgnoreCase("curl")) {
            i = 1;
        }

        for (; i < tokens.size(); i++) {
            String token = tokens.get(i);

            switch (token) {
                case "-X":
                case "--request":
                    explicitMethod = tokens.get(++i);
                    break;

                case "-H":
                case "--header":
                    String header = tokens.get(++i);
                    int idx = header.indexOf(':');
                    if (idx > 0) {
                        String name = header.substring(0, idx).trim();
                        String value = header.substring(idx + 1).trim();
                        request.getHeaders().put(name, value);
                    }
                    break;

                case "-d":
                case "--data":
                case "--data-raw":
                case "--data-binary":
                case "--data-ascii":
                case "--data-urlencode":
                    if (!body.isEmpty()) {
                        body.append("&");
                    }
                    body.append(tokens.get(++i));
                    break;

                case "-u":
                case "--user":
                    String credentials = tokens.get(++i);
                    String basic = Base64.getEncoder().encodeToString(credentials.getBytes());
                    request.getHeaders().put("Authorization", "Basic " + basic);
                    break;

                case "--url":
                    request.setUrl(tokens.get(++i));
                    break;

                case "-k":
                case "--insecure":
                case "-s":
                case "--silent":
                case "-i":
                case "--include":
                case "-L":
                case "--location":
                case "--compressed":
                    // các cờ không ảnh hưởng tới nội dung request, bỏ qua
                    break;

                default:
                    if (request.getUrl() == null && looksLikeUrl(token)) {
                        request.setUrl(token);
                    }
                    break;
            }
        }

        if (request.getUrl() == null) {
            throw new IllegalArgumentException("Không tìm thấy URL trong chuỗi curl");
        }

        if (!body.isEmpty()) {
            request.setBody(body.toString());
        }

        if (explicitMethod != null) {
            request.setMethod(explicitMethod.toUpperCase());
        } else if (!body.isEmpty()) {
            request.setMethod("POST");
        } else {
            request.setMethod("GET");
        }

        return request;
    }

    private static boolean looksLikeUrl(String token) {
        return token.startsWith("http://") || token.startsWith("https://");
    }

    /**
     * Tách chuỗi curl thành các token, tôn trọng dấu nháy đơn/kép và ký tự escape.
     */
    private static List<String> tokenize(String input) {
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inSingleQuote = false;
        boolean inDoubleQuote = false;
        boolean hasToken = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (inSingleQuote) {
                if (c == '\'') {
                    inSingleQuote = false;
                } else {
                    current.append(c);
                }
                continue;
            }

            if (inDoubleQuote) {
                if (c == '\\' && i + 1 < input.length() && (input.charAt(i + 1) == '"' || input.charAt(i + 1) == '\\')) {
                    current.append(input.charAt(++i));
                } else if (c == '"') {
                    inDoubleQuote = false;
                } else {
                    current.append(c);
                }
                continue;
            }

            if (c == '\'') {
                inSingleQuote = true;
                hasToken = true;
            } else if (c == '"') {
                inDoubleQuote = true;
                hasToken = true;
            } else if (Character.isWhitespace(c)) {
                if (hasToken) {
                    tokens.add(current.toString());
                    current.setLength(0);
                    hasToken = false;
                }
            } else if (c == '\\' && i + 1 < input.length()) {
                current.append(input.charAt(++i));
                hasToken = true;
            } else {
                current.append(c);
                hasToken = true;
            }
        }

        if (hasToken) {
            tokens.add(current.toString());
        }

        return tokens;
    }
}