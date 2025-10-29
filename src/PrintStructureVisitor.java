// Concrete Visitor 1: Print file system structure

public class PrintStructureVisitor implements FileSystemVisitor {
    private int depth = 0;

    private void printIndent() {
        for (int i = 0; i < depth; i++) System.out.print("  ");
    }

    @Override
    public void visit(FileElement file) {
        printIndent();
        System.out.println("File: " + file.getName() + " (" + file.getSize() + "KB)");
    }

    @Override
    public void visit(DirectoryElement directory) {
        printIndent();
        System.out.println("Directory: " + directory.getName());
        depth++;
    }
}