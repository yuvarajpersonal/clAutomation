package commonpackage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class ExcelUtils {

    public static void createRouteUploadExcel(String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("RouteUpload");

        // Header row
        String[] headers = {
                "Route Ref ID*", "Route Name*", "Schedule (days)*", "Shift*", "Status",
                "Leg ID*", "Vendor ref ID*", "Equipment Type*", "Mode*", "Service Level*",
                "Load Type*", "Source*", "Departure Window Start (HH:mm)*", "Departure Window End (HH:mm)*",
                "Departure Timezone", "Destination*", "Arrival Window Start (HH:mm)*", "Arrival Window End (HH:mm)*",
                "Arrival Timezone", "Stop Number*", "Transit Days", "Shipment Creation", "Route Type"
        };

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }

        // Random generators
        Random rand = new Random();
        String routeRefId = "RRID" + rand.nextInt(9000);
        String routeName = "Route" + rand.nextInt(9000);
        String legId1 = String.valueOf(rand.nextInt(9000));
        String legId2 = String.valueOf(rand.nextInt(9000));
        String stopNum1 = String.valueOf(10 + rand.nextInt(90));
        String stopNum2;
        do {
            stopNum2 = String.valueOf(10 + rand.nextInt(90));
        } while (stopNum2.equals(stopNum1)); // Ensure uniqueness

        // Generate time windows
        String[] times = generateTimeWindows(); // depStart, depEnd, arrStart, arrEnd

        // Row 1
        Row row1 = sheet.createRow(1);
        fillRow(row1, routeRefId, routeName, "Monday", "DSD_AM", "Active",
                legId1, "yuvaraj_off_8", "Dump Truck", "Air", "ONEWAY", "LTL",
                "SBUX100-WA", times[0], times[1], "",
                "loc-ash1", times[2], times[3], "", stopNum1, "", "", "");

        // Row 2
        Row row2 = sheet.createRow(2);
        fillRow(row2, routeRefId, routeName, "Monday", "DSD_AM", "Active",
                legId1, "yuvaraj_off_8", "Dump Truck", "Air", "ONEWAY", "LTL",
                "SBUX100-WA", times[0], times[1], "",
                "1234567", times[2], times[3], "", stopNum2, "", "", "");

        // Auto-sizing for columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Write to file
        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        workbook.close();
        fos.close();

        System.out.println("Excel created at: " + filePath);
    }

    private static void fillRow(Row row, String... values) {
        for (int i = 0; i < values.length; i++) {
            row.createCell(i).setCellValue(values[i]);
        }
    }

    private static String[] generateTimeWindows() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        String depStart = now.format(formatter);
        String depEnd = now.plusHours(1).format(formatter);
        String arrStart = now.plusHours(2).format(formatter);
        String arrEnd = now.plusHours(3).format(formatter);

        return new String[]{depStart, depEnd, arrStart, arrEnd};
    }
}
