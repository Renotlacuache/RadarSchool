package com.renotlacuache.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void generateStudentReport(
            String filePath,
            String name, String lastname, String email,
            String phone, String enrollment, String groupName) {

        Document document = new Document(PageSize.A4, 50, 50, 70, 50);

        try {
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filePath));

            // Encabezado y pie de página
            HeaderFooterPageEvent event = new HeaderFooterPageEvent();
            writer.setPageEvent(event);

            document.open();

            // Fuente y colores
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, new BaseColor(33, 66, 99));
            Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, BaseColor.BLACK);
            Font textFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL, BaseColor.DARK_GRAY);

            // Título
            Paragraph title = new Paragraph("Reporte del Alumno", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(30);
            document.add(title);

            // Datos del alumno
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(20f);
            table.setWidths(new float[]{1.5f, 3.5f});

            addRow(table, "Nombre:", name, subtitleFont, textFont);
            addRow(table, "Apellido(s):", lastname, subtitleFont, textFont);
            addRow(table, "Matrícula:", enrollment, subtitleFont, textFont);
            addRow(table, "Correo:", email, subtitleFont, textFont);
            addRow(table, "Teléfono:", phone, subtitleFont, textFont);
            addRow(table, "Grupo:", groupName, subtitleFont, textFont);

            document.add(table);

            Paragraph footer = new Paragraph("Generado automáticamente por RadarSchool",
                    new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC, BaseColor.GRAY));
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();

            javax.swing.JOptionPane.showMessageDialog(null,
                    "PDF generado correctamente:\n" + filePath,
                    "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error al generar el PDF.",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void addRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell cell1 = new PdfPCell(new Phrase(label, labelFont));
        cell1.setBorder(Rectangle.NO_BORDER);
        cell1.setBackgroundColor(new BaseColor(230, 240, 255));
        cell1.setPadding(8);

        PdfPCell cell2 = new PdfPCell(new Phrase(value, valueFont));
        cell2.setBorder(Rectangle.NO_BORDER);
        cell2.setPadding(8);

        table.addCell(cell1);
        table.addCell(cell2);
    }

    private static class HeaderFooterPageEvent extends PdfPageEventHelper {

        @Override
        public void onEndPage(PdfWriter writer, Document document) {
            PdfContentByte cb = writer.getDirectContent();
            Phrase header = new Phrase("RadarSchool - Reporte Académico",
                    new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.GRAY));
            Phrase footer = new Phrase("Página " + writer.getPageNumber(),
                    new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.GRAY));

            ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, header,
                    (document.right() - document.left()) / 2 + document.leftMargin(),
                    document.top() + 20, 0);

            ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer,
                    (document.right() - document.left()) / 2 + document.leftMargin(),
                    document.bottom() - 20, 0);
        }
    }
}