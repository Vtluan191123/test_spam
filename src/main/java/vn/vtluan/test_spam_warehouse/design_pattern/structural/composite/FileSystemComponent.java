package vn.vtluan.test_spam_warehouse.design_pattern.structural.composite;

// Component: ca la (File) va nhanh (Directory) deu implement chung interface nay
// -> client duyet cay ma khong can phan biet dang xu ly la hay nhanh
public interface FileSystemComponent {
    String display(String indent);
}
