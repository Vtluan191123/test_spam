package vn.vtluan.test_spam_warehouse.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserExcelDTO {
    @ExcelProperty("Tên")
    private String name;

    @ExcelProperty("Tuổi")
    private Integer age;

    @ExcelProperty("Email")
    private String email;


}