package vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Button;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Checkbox;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.LightButton;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.LightCheckbox;

public class LightFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}
