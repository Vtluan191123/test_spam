package vn.vtluan.test_spam_warehouse.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SpamRequest {

    /**
     * Số luồng chạy đồng thời.
     */
    private int concurrency = 1;

    /**
     * Tổng số lần gọi API.
     */
    private int countRequest = 1;

    /**
     * Nếu true, body sẽ được gửi dạng multipart/form-data kèm file đọc từ thư mục fileTestSpam.
     */
    @JsonProperty("isRequireFile")
    private boolean requireFile = false;
}