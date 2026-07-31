package designpatterns.gof.creational.builder.implementation;

import java.util.Objects;

/** Immutable product assembled by {@link ComputerBuilder}. */
public final class Computer {

    private final String processor;
    private final int memoryGb;
    private final int storageGb;
    private final boolean dedicatedGpu;
    private final String operatingSystem;

    Computer(String processor, int memoryGb, int storageGb, boolean dedicatedGpu,
            String operatingSystem) {
        this.processor = Objects.requireNonNull(processor);
        this.memoryGb = memoryGb;
        this.storageGb = storageGb;
        this.dedicatedGpu = dedicatedGpu;
        this.operatingSystem = Objects.requireNonNull(operatingSystem);
    }

    public String getProcessor() {
        return processor;
    }

    public int getMemoryGb() {
        return memoryGb;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public boolean hasDedicatedGpu() {
        return dedicatedGpu;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    @Override
    public String toString() {
        return "Computador{" + "processador='" + processor + '\'' + ", memória=" + memoryGb
                + " GB, armazenamento=" + storageGb + " GB, GPU dedicada="
                + (dedicatedGpu ? "sim" : "não") + ", sistema='" + operatingSystem + "'}";
    }
}
