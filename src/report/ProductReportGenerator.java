package report;

import catalog.Product;
import catalog.ProductCatalog;
import analytics.AnalyticsService;

import java.io.FileOutputStream;
import java.util.Map;

import org.apache.poi.xwpf.usermodel.*;

public class ProductReportGenerator {

    public static void generate(ProductCatalog catalog, AnalyticsService analytics) {

        try {

            XWPFDocument document = new XWPFDocument();

            // Title
            XWPFParagraph title = document.createParagraph();
            XWPFRun run = title.createRun();
            run.setText("RetailPulse - System Report");
            run.setBold(true);
            run.setFontSize(18);

            document.createParagraph().createRun().setText(" ");

            // ================= PRODUCT TABLE =================

            XWPFParagraph productTitle = document.createParagraph();
            XWPFRun run2 = productTitle.createRun();
            run2.setText("Product Information");
            run2.setBold(true);

            XWPFTable table = document.createTable();

            XWPFTableRow header = table.getRow(0);
            header.getCell(0).setText("Product Name");
            header.addNewTableCell().setText("Barcode");
            header.addNewTableCell().setText("Initial Stock");
            header.addNewTableCell().setText("Total Sold");
            header.addNewTableCell().setText("Current Stock");

            for (Map.Entry<String, Product> entry :
                    catalog.getAllProducts().entrySet()) {

                Product p = entry.getValue();

                XWPFTableRow row = table.createRow();
                row.getCell(0).setText(p.getName());
                row.getCell(1).setText(p.getBarcode());
                row.getCell(2).setText(String.valueOf(p.getInitialStock()));
                row.getCell(3).setText(String.valueOf(p.getTotalSold()));
                row.getCell(4).setText(String.valueOf(p.getStock()));
            }

            document.createParagraph().createRun().setText(" ");

            // ================= COUNTER TABLE =================

            XWPFParagraph counterTitle = document.createParagraph();
            XWPFRun run3 = counterTitle.createRun();
            run3.setText("Counter Billing Statistics");
            run3.setBold(true);

            XWPFTable counterTable = document.createTable();

            XWPFTableRow counterHeader = counterTable.getRow(0);
            counterHeader.getCell(0).setText("Counter Number");
            counterHeader.addNewTableCell().setText("Number of Billings");

            for (Map.Entry<Integer, Integer> entry :
                    analytics.getCounterSales().entrySet()) {

                XWPFTableRow row = counterTable.createRow();

                row.getCell(0).setText(String.valueOf(entry.getKey()));
                row.getCell(1).setText(String.valueOf(entry.getValue()));
            }



            FileOutputStream out =
                    new FileOutputStream("RetailPulse_System_Report.docx");

            document.write(out);
            out.close();
            document.close();

            System.out.println("DOC Report Generated Successfully!");

        } catch (Exception e) {

            System.out.println("Error generating report: " + e.getMessage());
        }
    }
}