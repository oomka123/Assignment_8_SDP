// Concrete Visitor 2: Calculate total size
public class SizeCalculatorVisitor implements FileSystemVisitor {
    private int totalSize = 0;

    @Override
    public void visit(FileElement file) {
        totalSize += file.getSize();
    }

    @Override
    public void visit(DirectoryElement directory) {
        // only files have a size
    }

    public int getTotalSize() {
        return totalSize;
    }
}