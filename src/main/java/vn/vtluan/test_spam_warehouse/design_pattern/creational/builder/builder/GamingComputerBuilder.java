package vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.product.Computer;

public class GamingComputerBuilder implements ComputerBuilder {
    private final Computer computer = new Computer();

    @Override
    public ComputerBuilder buildCpu(String cpu) {
        computer.setCpu(cpu);
        return this;
    }

    @Override
    public ComputerBuilder buildRam(String ram) {
        computer.setRam(ram);
        return this;
    }

    @Override
    public ComputerBuilder buildStorage(String storage) {
        computer.setStorage(storage);
        return this;
    }

    @Override
    public ComputerBuilder buildGpu(String gpu) {
        computer.setGpu(gpu);
        return this;
    }

    @Override
    public Computer getResult() {
        return computer;
    }
}
