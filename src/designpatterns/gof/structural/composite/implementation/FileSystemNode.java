package designpatterns.gof.structural.composite.implementation;

/** Component shared by individual files and directories. */
public interface FileSystemNode {

    String getName();

    long getSizeBytes();

    String print(String indentation);
}
