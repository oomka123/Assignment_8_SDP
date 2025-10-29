// Concrete Element: File

public class FileElement implements FileSystemElement {
    private String name;
    private int size; // в КБ

    public FileElement(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}