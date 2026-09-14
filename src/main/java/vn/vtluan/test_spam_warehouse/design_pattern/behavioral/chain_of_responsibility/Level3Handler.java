package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility;

public class Level3Handler extends SupportHandler {
    @Override
    protected boolean canHandle(int level) {
        return level <= 3;
    }
}
