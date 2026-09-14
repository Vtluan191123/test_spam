package vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Button;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Checkbox;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.DarkButton;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.DarkCheckbox;

public class DarkFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}
