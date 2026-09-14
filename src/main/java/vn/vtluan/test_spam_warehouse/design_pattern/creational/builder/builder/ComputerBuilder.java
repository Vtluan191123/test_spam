package vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.product.Computer;

public interface ComputerBuilder {
    ComputerBuilder buildCpu(String cpu);
    ComputerBuilder buildRam(String ram);
    ComputerBuilder buildStorage(String storage);
    ComputerBuilder buildGpu(String gpu);
    Computer getResult();
}
