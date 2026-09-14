package vn.vtluan.test_spam_warehouse.design_pattern.creational.singleton;

// Singleton: dam bao ca ung dung chi co dung mot instance duy nhat, truy cap qua getInstance()
public class AppConfig {
    private String environment = "dev";

    private AppConfig() {
    }

    // Holder class chi duoc JVM khoi tao (lazy) khi getInstance() duoc goi lan dau, ma van thread-safe
    // ma khong can synchronized
    private static class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }
}
