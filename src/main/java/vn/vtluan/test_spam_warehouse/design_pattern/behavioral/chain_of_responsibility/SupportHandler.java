package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility;

// Moi handler tu quyet dinh xu ly hay day request cho handler tiep theo trong chuoi
public abstract class SupportHandler {
    private SupportHandler next;

    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;
    }

    public void handle(int level, String issue) {
        if (canHandle(level)) {
            System.out.println(getClass().getSimpleName() + " resolved: " + issue);
        } else if (next != null) {
            next.handle(level, issue);
        } else {
            System.out.println("No handler available for: " + issue);
        }
    }

    protected abstract boolean canHandle(int level);
}
