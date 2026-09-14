package vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.director;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder.ComputerBuilder;

// Director biet "cac buoc lap rap theo thu tu nao" nhung khong biet chi tiet tung buoc do Builder nao thuc hien
public class ComputerDirector {

    public void constructGamingComputer(ComputerBuilder builder) {
        builder.buildCpu("Intel Core i9")
                .buildRam("32GB")
                .buildStorage("2TB SSD")
                .buildGpu("RTX 4090");
    }

    public void constructOfficeComputer(ComputerBuilder builder) {
        builder.buildCpu("Intel Core i5")
                .buildRam("16GB")
                .buildStorage("512GB SSD");
    }
}
