package vn.vtluan.test_spam_warehouse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpamResult {

    private int concurrency;
    private int countRequest;
    private int successCount;
    private int failCount;
    private long durationMs;
    private double avgResponseMs;
}