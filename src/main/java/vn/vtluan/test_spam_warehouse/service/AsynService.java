package vn.vtluan.test_spam_warehouse.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

@Service
public class AsynService {

    private final Executor taskExecutor;
    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public AsynService(Executor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

//    @Async("taskExecutor")
    public CompletableFuture<String> asyncService() {
        return  CompletableFuture.supplyAsync(()->{
            System.out.println(Thread.currentThread().getName());
            final int[] count = {1};
            ScheduledFuture<?> scheduledFuture = scheduler.scheduleAtFixedRate(() -> {
                System.out.println(count[0]);
                count[0]++;
            }, 0, 1, TimeUnit.SECONDS);
            try {
                Thread.sleep(5000);
            }catch (Exception e){
                throw new RuntimeException(e);
            }
            scheduledFuture.cancel(true);
            scheduler.shutdown();
            return "Hello World!";
        },taskExecutor);
    }

}
