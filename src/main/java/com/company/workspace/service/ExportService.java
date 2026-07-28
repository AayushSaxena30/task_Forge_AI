package com.company.workspace.service;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Project;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Service
public class ExportService {

    private final NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    public byte[] generateAttendanceExcel(List<Employee> employees) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Attendance Roster");

            CellStyle headerStyle = createHeaderStyle(workbook, IndexedColors.DARK_BLUE.getIndex());

            Row headerRow = sheet.createRow(0);
            String[] columns = {"Emp ID", "Employee Name", "Designation", "Department", "Work Status", "Location", "Phone", "Current Project"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            CellStyle dataStyle = createDataStyle(workbook);
            for (Employee emp : employees) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(emp.getId() != null ? emp.getId() : 0);
                row.createCell(1).setCellValue(emp.getName() != null ? emp.getName() : "");
                row.createCell(2).setCellValue(emp.getDesignation() != null ? emp.getDesignation() : "");
                row.createCell(3).setCellValue(emp.getDepartment() != null ? emp.getDepartment() : "");
                row.createCell(4).setCellValue(emp.getAttendanceStatus() != null ? emp.getAttendanceStatus() : "ONSITE");
                row.createCell(5).setCellValue(emp.getLocation() != null ? emp.getLocation() : "");
                row.createCell(6).setCellValue(emp.getPhoneNumber() != null ? emp.getPhoneNumber() : "");
                row.createCell(7).setCellValue(emp.getCurrentProjectTitle() != null ? emp.getCurrentProjectTitle() : "Unassigned");

                for (int i = 0; i < columns.length; i++) {
                    row.getCell(i).setCellStyle(dataStyle);
                }
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] generateAttendancePdf(List<Employee> employees) throws DocumentException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
        PdfWriter.getInstance(document, out);

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
        Paragraph title = new Paragraph("taskForge Enterprise AI Platform - Attendance Roster", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        Font subFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
        Paragraph sub = new Paragraph("Generated on: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " | Total Workforce: " + employees.size(), subFont);
        sub.setAlignment(Element.ALIGN_CENTER);
        sub.setSpacingAfter(15);
        document.add(sub);

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 3.5f, 3.5f, 2.5f, 2.5f, 3f, 3.5f});

        String[] headers = {"ID", "Name", "Designation", "Department", "Mode", "Location", "Current Project"};
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE)));
            cell.setBackgroundColor(new Color(30, 41, 59)); 
            cell.setPadding(6);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }

        for (Employee emp : employees) {
            table.addCell(createPdfCell(String.valueOf(emp.getId())));
            table.addCell(createPdfCell(emp.getName()));
            table.addCell(createPdfCell(emp.getDesignation()));
            table.addCell(createPdfCell(emp.getDepartment()));

            String mode = emp.getAttendanceStatus() != null ? emp.getAttendanceStatus() : "ONSITE";
            PdfPCell modeCell = createPdfCell(mode);
            if ("ONSITE".equalsIgnoreCase(mode)) {
                modeCell.setBackgroundColor(new Color(220, 252, 231)); 
            } else if ("WORK_FROM_HOME".equalsIgnoreCase(mode)) {
                modeCell.setBackgroundColor(new Color(224, 242, 254)); 
            } else {
                modeCell.setBackgroundColor(new Color(254, 235, 200)); 
            }
            table.addCell(modeCell);

            table.addCell(createPdfCell(emp.getLocation()));
            table.addCell(createPdfCell(emp.getCurrentProjectTitle() != null ? emp.getCurrentProjectTitle() : "Unassigned"));
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }

    public byte[] generateExpenditureExcel(List<Project> projects) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Project Expenditure");

            CellStyle headerStyle = createHeaderStyle(workbook, IndexedColors.TEAL.getIndex());

            Row headerRow = sheet.createRow(0);
            String[] columns = {"ID", "Project Title", "Client Name", "Domain", "Status", "Completion %", "Allocated Budget (INR)", "Spent Amount (INR)", "Variance / Remaining (INR)"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            CellStyle dataStyle = createDataStyle(workbook);
            double totalBudget = 0;
            double totalSpent = 0;

            for (Project proj : projects) {
                Row row = sheet.createRow(rowIdx++);
                double budget = proj.getBudgetInRupees() != null ? proj.getBudgetInRupees() : 0.0;
                double spent = proj.getSpentInRupees() != null ? proj.getSpentInRupees() : 0.0;
                double variance = budget - spent;

                totalBudget += budget;
                totalSpent += spent;

                row.createCell(0).setCellValue(proj.getId() != null ? proj.getId() : 0);
                row.createCell(1).setCellValue(proj.getTitle() != null ? proj.getTitle() : "");
                row.createCell(2).setCellValue(proj.getClientName() != null ? proj.getClientName() : "N/A");
                row.createCell(3).setCellValue(proj.getDomain() != null ? proj.getDomain() : "");
                row.createCell(4).setCellValue(proj.getStatus() != null ? proj.getStatus() : "");
                row.createCell(5).setCellValue((proj.getCompletionPercentage() != null ? proj.getCompletionPercentage() : 0) + "%");
                row.createCell(6).setCellValue(budget);
                row.createCell(7).setCellValue(spent);
                row.createCell(8).setCellValue(variance);

                for (int i = 0; i < columns.length; i++) {
                    row.getCell(i).setCellStyle(dataStyle);
                }
            }

            Row summaryRow = sheet.createRow(rowIdx);
            Cell totalLabelCell = summaryRow.createCell(1);
            totalLabelCell.setCellValue("TOTAL PORTFOLIO SUMMARY");
            totalLabelCell.setCellStyle(headerStyle);

            Cell budgetCell = summaryRow.createCell(6);
            budgetCell.setCellValue(totalBudget);
            budgetCell.setCellStyle(headerStyle);

            Cell spentCell = summaryRow.createCell(7);
            spentCell.setCellValue(totalSpent);
            spentCell.setCellStyle(headerStyle);

            Cell varCell = summaryRow.createCell(8);
            varCell.setCellValue(totalBudget - totalSpent);
            varCell.setCellStyle(headerStyle);

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] generateExpenditurePdf(List<Project> projects) throws DocumentException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
        PdfWriter.getInstance(document, out);

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
        Paragraph title = new Paragraph("taskForge Enterprise AI Platform - Portfolio Budget & Expenditure Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        Font subFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
        Paragraph sub = new Paragraph("Generated on: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " | Total Projects Evaluated: " + projects.size(), subFont);
        sub.setAlignment(Element.ALIGN_CENTER);
        sub.setSpacingAfter(15);
        document.add(sub);

        PdfPTable table = new PdfPTable(8);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 3.5f, 2.5f, 2f, 2f, 2f, 3f, 3f});

        String[] headers = {"ID", "Project Title", "Client Name", "Domain", "Status", "Progress", "Budget (INR)", "Spent (INR)"};
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE)));
            cell.setBackgroundColor(new Color(15, 118, 110)); 
            cell.setPadding(6);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }

        double totalBudget = 0;
        double totalSpent = 0;

        for (Project proj : projects) {
            double budget = proj.getBudgetInRupees() != null ? proj.getBudgetInRupees() : 0.0;
            double spent = proj.getSpentInRupees() != null ? proj.getSpentInRupees() : 0.0;
            totalBudget += budget;
            totalSpent += spent;

            table.addCell(createPdfCell(String.valueOf(proj.getId())));
            table.addCell(createPdfCell(proj.getTitle()));
            table.addCell(createPdfCell(proj.getClientName() != null ? proj.getClientName() : "N/A"));
            table.addCell(createPdfCell(proj.getDomain()));
            table.addCell(createPdfCell(proj.getStatus()));
            table.addCell(createPdfCell((proj.getCompletionPercentage() != null ? proj.getCompletionPercentage() : 0) + "%"));
            table.addCell(createPdfCell(currencyFormatter.format(budget)));
            table.addCell(createPdfCell(currencyFormatter.format(spent)));
        }

        PdfPCell totalTitleCell = new PdfPCell(new Phrase("TOTAL PORTFOLIO", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE)));
        totalTitleCell.setColspan(6);
        totalTitleCell.setBackgroundColor(new Color(15, 118, 110));
        totalTitleCell.setPadding(6);
        totalTitleCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(totalTitleCell);

        PdfPCell bCell = new PdfPCell(new Phrase(currencyFormatter.format(totalBudget), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE)));
        bCell.setBackgroundColor(new Color(15, 118, 110));
        bCell.setPadding(6);
        table.addCell(bCell);

        PdfPCell sCell = new PdfPCell(new Phrase(currencyFormatter.format(totalSpent), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE)));
        sCell.setBackgroundColor(new Color(15, 118, 110));
        sCell.setPadding(6);
        table.addCell(sCell);

        document.add(table);
        document.close();
        return out.toByteArray();
    }

    public byte[] generateEmployeeRosterExcel(List<Employee> employees) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Corporate Roster");

            CellStyle headerStyle = createHeaderStyle(workbook, IndexedColors.INDIGO.getIndex());

            Row headerRow = sheet.createRow(0);
            String[] columns = {"ID", "Name", "Role", "Designation", "Department", "Skills", "Bandwidth %", "Rating", "Location", "Phone", "Email"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            CellStyle dataStyle = createDataStyle(workbook);

            for (Employee emp : employees) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(emp.getId() != null ? emp.getId() : 0);
                row.createCell(1).setCellValue(emp.getName() != null ? emp.getName() : "");
                row.createCell(2).setCellValue(emp.getRole() != null ? emp.getRole().toString() : "");
                row.createCell(3).setCellValue(emp.getDesignation() != null ? emp.getDesignation() : "");
                row.createCell(4).setCellValue(emp.getDepartment() != null ? emp.getDepartment() : "");
                row.createCell(5).setCellValue(emp.getSkills() != null ? emp.getSkills() : "");
                row.createCell(6).setCellValue((emp.getBandwidth() != null ? emp.getBandwidth() : 0) + "%");
                row.createCell(7).setCellValue(emp.getRating() != null ? emp.getRating() : 0.0);
                row.createCell(8).setCellValue(emp.getLocation() != null ? emp.getLocation() : "");
                row.createCell(9).setCellValue(emp.getPhoneNumber() != null ? emp.getPhoneNumber() : "");
                row.createCell(10).setCellValue(emp.getEmail() != null ? emp.getEmail() : "");

                for (int i = 0; i < columns.length; i++) {
                    row.getCell(i).setCellStyle(dataStyle);
                }
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] generateEmployeeRosterPdf(List<Employee> employees) throws DocumentException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
        PdfWriter.getInstance(document, out);

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
        Paragraph title = new Paragraph("taskForge Enterprise AI Platform - Corporate Directory", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        Font subFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
        Paragraph sub = new Paragraph("Generated on: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " | Total Staff Roster: " + employees.size(), subFont);
        sub.setAlignment(Element.ALIGN_CENTER);
        sub.setSpacingAfter(15);
        document.add(sub);

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 3f, 3.5f, 2.5f, 4f, 2f, 1.5f});

        String[] headers = {"ID", "Name", "Designation", "Department", "Skills", "Bandwidth", "Rating"};
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE)));
            cell.setBackgroundColor(new Color(67, 56, 202)); 
            cell.setPadding(6);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }

        for (Employee emp : employees) {
            table.addCell(createPdfCell(String.valueOf(emp.getId())));
            table.addCell(createPdfCell(emp.getName()));
            table.addCell(createPdfCell(emp.getDesignation()));
            table.addCell(createPdfCell(emp.getDepartment()));
            table.addCell(createPdfCell(emp.getSkills()));
            table.addCell(createPdfCell((emp.getBandwidth() != null ? emp.getBandwidth() : 0) + "%"));
            table.addCell(createPdfCell(String.valueOf(emp.getRating() != null ? emp.getRating() : 0.0)));
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }

    private CellStyle createHeaderStyle(Workbook workbook, short bgColor) {
        CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(bgColor);
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle createDataStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }

    private PdfPCell createPdfCell(String content) {
        PdfPCell cell = new PdfPCell(new Phrase(content != null ? content : "", FontFactory.getFont(FontFactory.HELVETICA, 8, Color.BLACK)));
        cell.setPadding(5);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        return cell;
    }
}
