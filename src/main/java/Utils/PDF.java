package Utils;

import Model.Bill;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.FileOutputStream;
/**
 * Utility class for generating PDF documents, specifically bills.
 * Uses the iText library to create professional-looking PDF files.
 */
public class PDF {
    /**
     * Generates a PDF bill document from a Bill record.
     * The PDF will be saved as "Bill_[orderId].pdf" in the working directory.
     *
     * @param bill The Bill object containing order details to include in the PDF
     */
    public static void generateBillPDF(Bill bill) {
        Document document = new Document();
        try {
            String fileName = "Bill_" + bill.orderId() + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            document.add(new Paragraph("Factura", titleFont));
            document.add(new Paragraph("Comanda ID: " + bill.orderId(), bodyFont));
            document.add(new Paragraph("Client: " + bill.clientName(), bodyFont));
            document.add(new Paragraph("Produs: " + bill.productName(), bodyFont));
            document.add(new Paragraph("Cantitate : " + bill.quantity(), bodyFont));
            document.add(new Paragraph("Pret total: " + bill.totalPrice(), bodyFont));

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
