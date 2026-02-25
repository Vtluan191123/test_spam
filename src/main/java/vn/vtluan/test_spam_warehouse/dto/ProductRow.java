package vn.vtluan.test_spam_warehouse.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRow {
    @ExcelProperty("STT")
    private Integer stt;

    @ExcelProperty("Tên sản phẩm")
    private String name;

    @ExcelProperty("Giá")
    private Long price;
}
