package com.nihilent.controller;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.IOException;

public class HeaderFooterPageEvent extends PdfPageEventHelper {
    Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
    Font footerFont = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10);
    Image logo;
    Font nameFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
    Font addressFont = FontFactory.getFont(FontFactory.HELVETICA, 10);



    public void onStartPage(PdfWriter writer, Document document) {
        Rectangle rect = writer.getBoxSize("art");
       // ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase("Top Left"), rect.getLeft()+20 , rect.getTop() - 20 , 0);
        ColumnText.showTextAligned(writer.getDirectContent(),Element.ALIGN_CENTER, new Phrase("Top Right"), rect.getRight()-20, rect.getTop() -20 , 0);
    }
    public void onEndPage(PdfWriter writer, Document document) {
//        Rectangle rect = writer.getBoxSize("art");
//        ColumnText.showTextAligned(writer.getDirectContent(),Element.ALIGN_CENTER, new Phrase("Bottom Left"), rect.getLeft()-20 , rect.getBottom() +20 , 0);
//        ColumnText.showTextAligned(writer.getDirectContent(),Element.ALIGN_CENTER, new Phrase("Bottom Right"), rect.getRight()+20, rect.getBottom() +20, 0);
        Phrase footer = new Phrase("Page " + writer.getPageNumber(), footerFont);

        PdfContentByte cb = writer.getDirectContent();
        float x = document.leftMargin();
        float y = document.top() + 20;

        // Draw logo
        logo.setAbsolutePosition(x, y - 60);
        try {
            cb.addImage(logo);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        // Draw name
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT,
                new Phrase("EBank Application", nameFont),
                x + 60, y - 20, 0);

        // Draw address
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT,
                new Phrase("123 Business Street, Mumbai, MH", addressFont),
                x + 60, y - 30, 0);
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT,
                new Phrase("Mumbai - 411033", addressFont),
                x + 60, y - 40, 0);

//        PdfContentByte canvas = writer.getDirectContent();
//        ColumnText ct = new ColumnText(canvas);
//
//        // Create a font
//        Font font = new Font(Font.FontFamily.HELVETICA, 12);
//
//        // Set custom leading (line spacing)
//        Phrase phrase = new Phrase();
//        phrase.setLeading(20f); // 20 points between lines
//
//        phrase.add(new Chunk("EBank Application\n", font));
//        phrase.add(new Chunk("123 Business Street, Mumbai, MH\n", font));
//        phrase.add(new Chunk("Mumbai - 411033", font));
//
//        ct.setSimpleColumn(phrase, 36, 750, 559, 780, 20, Element.ALIGN_LEFT);
//        try {
//            ct.go();
//        } catch (DocumentException e) {
//            throw new RuntimeException(e);
//        }


        ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
                footer, (document.right() - document.left()) / 2 + document.leftMargin(),
                document.bottom() - 10, 0);


    }

    public HeaderFooterPageEvent() throws IOException, BadElementException {
        // Load logo image
        logo = Image.getInstance("C:/Users/jyoti.madkar/IdeaWorkspace/NedbankPoc/profile-service/src/main/resources/images/logo.png");
        logo.scaleToFit(50, 50); // Resize if needed
    }


}
