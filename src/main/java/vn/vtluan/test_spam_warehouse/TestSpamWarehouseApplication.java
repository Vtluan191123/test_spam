package vn.vtluan.test_spam_warehouse;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.metadata.WriteSheet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.ClassPathResource;
import vn.vtluan.test_spam_warehouse.dto.ProductRow;
import vn.vtluan.test_spam_warehouse.dto.UserExcelDTO;
import vn.vtluan.test_spam_warehouse.service.AsynService;
import vn.vtluan.test_spam_warehouse.services.TestSpamService;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class TestSpamWarehouseApplication {
    public static void main(String[] args) {
        SpringApplication.run(TestSpamWarehouseApplication.class, args);

    }

}
