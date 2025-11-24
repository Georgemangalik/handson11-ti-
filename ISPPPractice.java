package latihan4_isp;

import java.util.*;

// ========================= BAD PRACTICE =========================
class BadDocument {
    protected String name;

    public BadDocument(String name) {
        this.name = name;
    }

    public void read() {
        throw new UnsupportedOperationException("read() not supported");
    }

    public void edit(String content) {
        throw new UnsupportedOperationException("edit() not supported");
    }

    public void print() {
        throw new UnsupportedOperationException("print() not supported");
    }

    public void calculate(String formula) {
        throw new UnsupportedOperationException("calculate() not supported");
    }

    public void resize(int width, int height) {
        throw new UnsupportedOperationException("resize() not supported");
    }
}

class PdfBad extends BadDocument {
    public PdfBad(String name) {
        super(name);
    }

    @Override
    public void read() {
        System.out.println("[PDF] Reading document: " + name);
    }

    @Override
    public void print() {
        System.out.println("[PDF] Printing document: " + name);
    }

    @Override
    public void edit(String c) {
        throw new UnsupportedOperationException("PDF documents cannot be edited");
    }
}

class ImageBad extends BadDocument {
    public ImageBad(String name) {
        super(name);
    }

    @Override
    public void read() {
        System.out.println("[IMAGE] Reading image: " + name);
    }

    @Override
    public void print() {
        throw new UnsupportedOperationException("Image documents cannot be printed");
    }
}



// ========================= GOOD PRACTICE =========================
// Interfaces capability-based
interface Readable {
    void read();
}

interface Editable {
    void edit(String content);
}

interface Printable {
    void print();
}

interface Calculable {
    void calculate(String formula);
}

interface Resizable {
    void resize(int width, int height);
}


// Document Implementations
class PdfDocument implements Readable, Printable {
    private String name;

    public PdfDocument(String name) {
        this.name = name;
    }

    @Override
    public void read() {
        System.out.println("[PdfDocument] Reading PDF: " + name);
    }

    @Override
    public void print() {
        System.out.println("[PdfDocument] Printing PDF: " + name);
    }
}

class WordDocument implements Readable, Editable, Printable {
    private String name;

    public WordDocument(String name) {
        this.name = name;
    }

    @Override
    public void read() {
        System.out.println("[WordDocument] Reading Word: " + name);
    }

    @Override
    public void edit(String content) {
        System.out.println("[WordDocument] Editing Word: " + name + " with content: " + content);
    }

    @Override
    public void print() {
        System.out.println("[WordDocument] Printing Word: " + name);
    }
}

class SpreadsheetDocument implements Readable, Editable, Printable, Calculable {
    private String name;

    public SpreadsheetDocument(String name) {
        this.name = name;
    }

    @Override
    public void read() {
        System.out.println("[SpreadsheetDocument] Reading Spreadsheet: " + name);
    }

    @Override
    public void edit(String content) {
        System.out.println("[SpreadsheetDocument] Editing Spreadsheet: " + name + " with content: " + content);
    }

    @Override
    public void calculate(String formula) {
        System.out.println("[SpreadsheetDocument] Calculating formula: " + formula + " = 5500");
    }

    @Override
    public void print() {
        System.out.println("[SpreadsheetDocument] Printing Spreadsheet: " + name);
    }
}

class ImageDocument implements Readable, Resizable {
    private String name;

    public ImageDocument(String name) {
        this.name = name;
    }

    @Override
    public void read() {
        System.out.println("[ImageDocument] Reading Image: " + name);
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("[ImageDocument] Resizing Image: " + name + " to " + width + "x" + height);
    }
}



// ================================ MAIN ===================================
public class ISPPractice {
    public static void main(String[] args) {

        // ======================== BAD PRACTICE ========================
        System.out.println("=== BAD PRACTICE: Melanggar ISP ===\n");

        System.out.println("--- Testing PDF Document ---");
        BadDocument pdf = new PdfBad("Contract.pdf");
        pdf.read();
        pdf.print();

        System.out.println("\nTrying to edit PDF (not supported):");
        try {
            pdf.edit("New content");
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Testing Image Document ---");
        BadDocument image = new ImageBad("Photo.jpg");
        image.read();

        System.out.println("\nTrying to print image (not supported):");
        try {
            image.print();
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }


        System.out.println("\n" + "=".repeat(70) + "\n");

        // ======================== GOOD PRACTICE ========================
        System.out.println("=== GOOD PRACTICE: Mengikuti ISP ===\n");

        System.out.println("--- Testing PDF Document ---");
        PdfDocument goodPdf = new PdfDocument("Contract.pdf");
        goodPdf.read();
        goodPdf.print();

        System.out.println("\n--- Testing Word Document ---");
        WordDocument word = new WordDocument("Report.docx");
        word.read();
        word.edit("Updated content for report");
        word.print();

        System.out.println("\n--- Testing Spreadsheet Document ---");
        SpreadsheetDocument sheet = new SpreadsheetDocument("Budget.xlsx");
        sheet.read();
        sheet.edit("A1: 1000");
        sheet.calculate("SUM(A1:A10)");
        sheet.print();

        System.out.println("\n--- Testing Image Document ---");
        ImageDocument goodImage = new ImageDocument("Photo.jpg");
        goodImage.read();
        goodImage.resize(800, 600);

        System.out.println("\n--- Polymorphic Usage ---");
        Readable r1 = new PdfDocument("Doc1.pdf");
        Readable r2 = new ImageDocument("Image1.jpg");
        r1.read();
        r2.read();

        System.out.println("\nPrinting all printable documents:");
        List<Printable> printables = new ArrayList<>();
        printables.add(new PdfDocument("Doc.pdf"));
        printables.add(new WordDocument("Report.docx"));
        printables.add(new SpreadsheetDocument("Data.xlsx"));

        for (Printable doc : printables) {
            doc.print();
        }
    }
}
