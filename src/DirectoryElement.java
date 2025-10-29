import java.util.ArrayList;
import java.util.List;

// Concrete Element: Directory

public class DirectoryElement implements FileSystemElement {
    private String name;
    private List<FileSystemElement> elements = new ArrayList<>();

    public DirectoryElement(String name) {
        this.name = name;
    }

    public void addElement(FileSystemElement element) {
        elements.add(element);
    }

    public List<FileSystemElement> getElements() {
        return elements;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
        for (FileSystemElement element : elements) {
            element.accept(visitor);
        }
    }
}