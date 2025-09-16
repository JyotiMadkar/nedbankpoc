package com.nihilent.controller;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfDocument;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;


@RestController
@RequestMapping("/profile-service/v1")
public class ReportController {

    private static String FILE = "ProfileReport.pdf";
    private static Font catFont = new Font(Font.FontFamily.TIMES_ROMAN, 18, Font.BOLD);
    private static Font redFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL, BaseColor.RED);
    private static Font subFont = new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD);
    private static Font smallBold = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);

    public static void main(String[] args) throws BadElementException, IOException {
        Document document = new Document(PageSize.A4);

        PdfWriter writer = null;
        try {
            writer = PdfWriter.getInstance(document, new FileOutputStream("ProfileReport.pdf"));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        Rectangle rectangle = new Rectangle(30, 30, 550, 800);
        writer.setBoxSize("art", rectangle);
        writer.setPageEvent(new HeaderFooterPageEvent());
        document.open();
//        try {
//
//            document.add(new Paragraph("This is Page One"));
//        } catch (DocumentException e) {
//            throw new RuntimeException(e);
//        }


        //Set Border to page
        Rectangle rect= new Rectangle(577,825,18,15); // you can resize rectangle
        rect.enableBorderSide(1);
        rect.enableBorderSide(2);
        rect.enableBorderSide(4);
        rect.enableBorderSide(8);
        rect.setBorderColor(BaseColor.BLACK);
        rect.setBorderWidth(1);
        try {
            document.add(rect);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        document.close();
        System.out.println("Done");
    }

    private static void addMetaData(Document document) {

        Rectangle rect= new Rectangle(577,825,18,15); // you can resize rectangle
        rect.enableBorderSide(1);
        rect.enableBorderSide(2);
        rect.enableBorderSide(4);
        rect.enableBorderSide(8);
        rect.setBorderColor(BaseColor.BLACK);
        rect.setBorderWidth(1);
        try {
            document.add(rect);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        float[] columnWidths = {1, 2, 2};
        PdfPTable table = new PdfPTable(8);
        for(int aw=0;aw<16 ; aw++){
            table.addCell("hi");
        }

        //Table table = new Table(columnWidths);

        PdfPCell c1 = new PdfPCell(new Phrase("Table Header 1"));
        c1.setHorizontalAlignment(Element.ALIGN_CENTER);

        table.addCell(c1);

        c1 = new PdfPCell(new Phrase("Table Header 2"));
        c1.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(c1);

        c1 = new PdfPCell(new Phrase("Table Header 3"));
        c1.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(c1);
        table.setHeaderRows(1);

//        table.addCell("1.0");
//        table.addCell("1.1");
//        table.addCell("1.2");
//        table.addCell("2.1");
//        table.addCell("2.2");
//        table.addCell("2.3");


        // Add the table to the document
        try {
            document.add(table);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }


    }

}
