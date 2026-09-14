package vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Button;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Checkbox;

// Khai bao mot ho san pham lien quan (Button + Checkbox) can duoc tao dong bo cung theme
public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
