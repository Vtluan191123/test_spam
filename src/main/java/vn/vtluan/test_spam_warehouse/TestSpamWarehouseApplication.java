package vn.vtluan.test_spam_warehouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import vn.vtluan.test_spam_warehouse.services.TestSpamService;

import java.io.IOException;

@SpringBootApplication
public class TestSpamWarehouseApplication {

    private final TestSpamService testSpamService;

    public TestSpamWarehouseApplication(TestSpamService testSpamService) {
        this.testSpamService = testSpamService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TestSpamWarehouseApplication.class, args);

    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() throws IOException {
        System.out.println("=== Spam đã sẵn sàng ===");

        for (  int i = 0; i < 20; i++) {
            testSpamService.testSpamGlobal();
            testSpamService.testSpamGlobal1();
        }
    }

}
