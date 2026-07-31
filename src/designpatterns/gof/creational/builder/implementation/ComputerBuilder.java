package designpatterns.gof.creational.builder.implementation;

/** Fluent builder that validates the computer before creating the immutable product. */
public final class ComputerBuilder {

    private String processor;
    private int memoryGb = 8;
    private int storageGb = 256;
    private boolean dedicatedGpu;
    private String operatingSystem = "Linux";

    public ComputerBuilder processor(String processor) {
        this.processor = processor;
        return this;
    }

    public ComputerBuilder memoryGb(int memoryGb) {
        this.memoryGb = memoryGb;
        return this;
    }

    public ComputerBuilder storageGb(int storageGb) {
        this.storageGb = storageGb;
        return this;
    }

    public ComputerBuilder dedicatedGpu(boolean dedicatedGpu) {
        this.dedicatedGpu = dedicatedGpu;
        return this;
    }

    public ComputerBuilder operatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
        return this;
    }

    public Computer build() {
        if (processor == null || processor.isBlank()) {
            throw new IllegalStateException("O processador é obrigatório.");
        }
        if (memoryGb < 4) {
            throw new IllegalStateException("A memória deve ter pelo menos 4 GB.");
        }
        if (storageGb < 128) {
            throw new IllegalStateException("O armazenamento deve ter pelo menos 128 GB.");
        }
        if (operatingSystem == null || operatingSystem.isBlank()) {
            throw new IllegalStateException("O sistema operacional é obrigatório.");
        }
        return new Computer(processor, memoryGb, storageGb, dedicatedGpu, operatingSystem);
    }
}
