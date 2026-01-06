package vn.vtluan.test_spam_warehouse;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import vn.vtluan.test_spam_warehouse.services.AESCrypto;
import vn.vtluan.test_spam_warehouse.services.TestSpamService;

import java.io.IOException;
import java.util.Map;

@SpringBootApplication
public class TestSpamWarehouseApplication {

    private final TestSpamService testSpamService;
    private final AESCrypto aesCrypto;

    public TestSpamWarehouseApplication(TestSpamService testSpamService, AESCrypto aesCrypto) {
        this.testSpamService = testSpamService;
        this.aesCrypto = aesCrypto;
    }

    public static void main(String[] args) {
        SpringApplication.run(TestSpamWarehouseApplication.class, args);

    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() throws Exception { // Đổi thành Exception cho bao quát
        System.out.println("=== Kiểm tra / Giải mã SHA-256 ===");

        String encode = "DElGb5q1zRzaPrpZ9sgCveD+CMpqIWM5ztN+mtWaiZkDev1z1gF6I0hYN2PPQ/E/";
        Map<String, Object> data = aesCrypto.decrypt(encode);

        String agent = (String) data.get("agent");
        String saler = (String) data.get("saler");

        System.out.println("agent:" + agent);
        System.out.println("saler:" + saler);
    }
}
