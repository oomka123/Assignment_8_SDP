//Client

public class Main {
    public static void main(String[] args) {
        DirectoryElement root = new DirectoryElement("Root");
        DirectoryElement images = new DirectoryElement("Images");
        DirectoryElement docs = new DirectoryElement("Documents");

        root.addElement(new FileElement("README.txt", 10));
        root.addElement(images);
        root.addElement(docs);

        images.addElement(new FileElement("photo1.jpg", 500));
        images.addElement(new FileElement("photo2.png", 300));
        docs.addElement(new FileElement("report.pdf", 200));

        // Print structure
        System.out.println("=== File System Structure ===");
        PrintStructureVisitor printVisitor = new PrintStructureVisitor();
        root.accept(printVisitor);

        // Calculate total size
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("\nTotal size: " + sizeVisitor.getTotalSize() + " KB");
    }
}