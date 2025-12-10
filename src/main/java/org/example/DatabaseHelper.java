package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.*;

public class DatabaseHelper {

    private static final String DB_FILE = "database.xlsx";
    private Workbook workbook;

    public DatabaseHelper() {
        try {
            File file = new File(DB_FILE);
            System.out.println("Database fayl yo'li: " + file.getAbsolutePath());

            if (file.exists() && file.length() > 0) {
                System.out.println("Database mavjud, ochilmoqda...");
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                fis.close();
                System.out.println("✅ Database yuklandi!");
            } else {
                System.out.println("Database topilmadi, yangi yaratilmoqda...");
                createNewDatabase();
            }
        } catch (Exception e) {
            System.out.println("❌ Database xatolik: " + e.getMessage());
            e.printStackTrace();
            createNewDatabase();
        }
    }

    // Yangi database yaratish
    private void createNewDatabase() {
        try {
            System.out.println("🔨 Yangi database yaratilmoqda...");
            workbook = new XSSFWorkbook();

            // Products sheet
            Sheet productsSheet = workbook.createSheet("Products");
            Row header = productsSheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Brand");
            header.createCell(2).setCellValue("Name");
            header.createCell(3).setCellValue("Price");
            header.createCell(4).setCellValue("ImageURL");

            // Sample data
            addSampleProducts(productsSheet);

            // Users sheet
            Sheet usersSheet = workbook.createSheet("Users");
            Row userHeader = usersSheet.createRow(0);
            userHeader.createCell(0).setCellValue("ChatID");
            userHeader.createCell(1).setCellValue("FirstName");
            userHeader.createCell(2).setCellValue("LastName");
            userHeader.createCell(3).setCellValue("Username");
            userHeader.createCell(4).setCellValue("RegisterDate");

            // Orders sheet
            Sheet ordersSheet = workbook.createSheet("Orders");
            Row orderHeader = ordersSheet.createRow(0);
            orderHeader.createCell(0).setCellValue("OrderID");
            orderHeader.createCell(1).setCellValue("ChatID");
            orderHeader.createCell(2).setCellValue("Products");
            orderHeader.createCell(3).setCellValue("TotalPrice");
            orderHeader.createCell(4).setCellValue("OrderDate");
            orderHeader.createCell(5).setCellValue("Status");

            saveDatabase();
            System.out.println("✅ Database yaratildi va saqlandi!");
        } catch (Exception e) {
            System.out.println("❌ Database yaratishda xatolik: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Sample mahsulotlar qo'shish
    private void addSampleProducts(Sheet sheet) {
        System.out.println("Sample mahsulotlar qo'shilmoqda...");

        String[][] products = {
                // HERMES - resources/images/hermes/ papkasidagi rasmlar
                {"1", "HERMES", "HERMES 30", "3Osm 279000so'm 35sm 300so'm", "C://Users//Downloads/photo_2025-10-30_15-33-51.jpg"},
                {"2", "HERMES", "HERMES 25", "3Osm 279000so'm 35sm 300so'm", "C://Users//user//Downloads//photo_2025-10-30_15-36-19.jpg"},
                {"3", "HERMES", "HERMES 24", "3Osm 279000so'm 35sm 300so'm", "C://Users//user//Downloads//photo_2025-10-30_15-42-02.jpg"},
                {"4", "HERMES", "HERMES III", "3Osm 279000so'm 35sm 300so'm", "C://Users//user//Downloads//photo_2025-10-30_15-44-12.jpg"},
                {"5", "HERMES", "HERMES", "3Osm 279000so'm 35sm 300so'm ", "C://Users//user//Downloads//photo_2025-10-31_09-25-38.jpg"},

                // BAGCO
                {"6", "BAGCO", "BAGCO", "325000 so'm", "C://Users//user//Downloads//photo_2025-09-26_16-23-46.jpg"},
                {"7", "BAGCO", "BAGCO", "325000 so'm", "C:/Users/user/Downloads/photo_2025-09-26_16-23-46 (2).jpg"},

                {"8", "BAGCO", "BAGCO", "325000 so'm", "C://Users//user//Downloads//photo_2025-09-26_16-23-47.jpg"},
                {"9", "BAGCO", "BAGCO", "325000 so'm", "C:/Users/user/Downloads/photo_2025-09-26_16-23-48.jpg"},
                {"10", "BAGCO", "BAGCO", "325000 so'm", "C:/Users/user/Downloads/photo_2025-09-26_16-23-49.jpg"},

                // min-min
                {"11", "min-min", "min-min", "170000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-24-22.jpg"},
                {"12", "min-min", "min-min", "170000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-24-17.jpg"},
                {"13", "min-min", "min-min", "170000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-24-10.jpg"},


                // PRADA
                {"16", "PRADA", "PRADA", "290000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-31-47.jpg"},
                {"17", "PRADA", "PRADA", "290000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-31-51.jpg"},
                {"18", "PRADA", "PRADA", "290000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-31-55.jpg"},
                {"19", "PRADA", "PRADA", "290000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-32-00.jpg"},
                {"20", "PRADA", "PRADA", "290000 so'm", "/C:/Users/user/Downloads/photo_2025-11-14_10-32-17.jpg"},


                // ZARA
                {"31", "ZARA", "ZARA", "165000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-43-22.jpg"},
                {"32", "ZARA", "ZARA", "165000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-43-18.jpg"},
                {"33", "ZARA", "ZARA", "165000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-43-13.jpg"},


                // JACQUEMUS
                {"36", "JACQUEMUS", "JACQUEMUS", "180000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-46-59.jpg"},
                {"37", "JACQUEMUS", "JACQUEMUS", "180000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-46-55.jpg"},
                {"38", "JACQUEMUS", "JACQUEMUS", "180000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-46-50.jpg"},
                {"39", "JACQUEMUS", "JACQUEMUS", "180000 so'm", "C:/Users/user/Downloads/photo_2025-11-14_10-46-45.jpg"},
                {"40", "JACQUEMUS", "JACQUEMUS", "180000 so'm", "C://Users//user//Downloads//photo_2025-11-14_10-46-42.jpg"}
        };

        for (int i = 0; i < products.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < products[i].length; j++) {
                Cell cell = row.createCell(j);
                if (j == 0 || j == 3) { // ID va Price - numeric
                    cell.setCellValue(Double.parseDouble(products[i][j]));
                } else { // Brand, Name, ImageURL - string
                    cell.setCellValue(products[i][j]);
                }
            }
        }

        System.out.println("✅ " + products.length + " ta mahsulot qo'shildi!");
    }

    // Brend bo'yicha mahsulotlar
    public List<Product> getProductsByBrand(String brand) {
        List<Product> products = new ArrayList<>();
        Sheet sheet = workbook.getSheet("Products");

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                try {

                    String rowBrand = getCellValueAsString(row.getCell(1));
                    if (rowBrand.equalsIgnoreCase(brand)) {
                        products.add(new Product(
                                (int) getCellValueAsNumber(row.getCell(0)),
                                getCellValueAsString(row.getCell(1)),
                                getCellValueAsString(row.getCell(2)),
                                (int) getCellValueAsNumber(row.getCell(3)),
                                getCellValueAsString(row.getCell(4))
                        ));
                    }
                } catch (Exception e) {
                    System.out.println("Row " + i + " o'qishda xatolik: " + e.getMessage());
                }
            }
        }

        return products;
    }

    // ID bo'yicha mahsulot
    public Product getProductById(int id) {
        Sheet sheet = workbook.getSheet("Products");

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                try {
                    int rowId = (int) getCellValueAsNumber(row.getCell(0));
                    if (rowId == id) {
                        return new Product(
                                rowId,
                                getCellValueAsString(row.getCell(1)),
                                getCellValueAsString(row.getCell(2)),
                                (int) getCellValueAsNumber(row.getCell(3)),
                                getCellValueAsString(row.getCell(4))
                        );
                    }
                } catch (Exception e) {
                    System.out.println("Row " + i + " o'qishda xatolik: " + e.getMessage());
                }
            }
        }

        return null;
    }

    // Helper: Cell qiymatini String sifatida olish
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }

    // Helper: Cell qiymatini Number sifatida olish
    private double getCellValueAsNumber(Cell cell) {
        if (cell == null) return 0;

        switch (cell.getCellType()) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                try {
                    return Double.parseDouble(cell.getStringCellValue());
                } catch (NumberFormatException e) {
                    return 0;
                }
            default:
                return 0;
        }
    }

    // Foydalanuvchini ro'yxatdan o'tkazish
    public void registerUser(Long chatId, String firstName, String lastName, String username) {
        Sheet sheet = workbook.getSheet("Users");

        // Tekshirish - user bormi
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row != null && (long) row.getCell(0).getNumericCellValue() == chatId) {
                return; // Allaqachon bor
            }
        }

        // Yangi user qo'shish
        Row newRow = sheet.createRow(sheet.getLastRowNum() + 1);
        newRow.createCell(0).setCellValue(chatId);
        newRow.createCell(1).setCellValue(firstName);
        newRow.createCell(2).setCellValue(lastName != null ? lastName : "");
        newRow.createCell(3).setCellValue(username != null ? username : "");
        newRow.createCell(4).setCellValue(new Date().toString());

        saveDatabase();
    }

    // Buyurtmani saqlash
    public void saveOrder(Long chatId, List<CartItem> cart) {
        Sheet sheet = workbook.getSheet("Orders");

        StringBuilder products = new StringBuilder();
        int total = 0;

        for (CartItem item : cart) {
            products.append(item.getName()).append(", ");
            total += item.getPrice();
        }

        Row newRow = sheet.createRow(sheet.getLastRowNum() + 1);
        newRow.createCell(0).setCellValue(sheet.getLastRowNum()); // OrderID
        newRow.createCell(1).setCellValue(chatId);
        newRow.createCell(2).setCellValue(products.toString());
        newRow.createCell(3).setCellValue(total);
        newRow.createCell(4).setCellValue(new Date().toString());
        newRow.createCell(5).setCellValue("pending");

        saveDatabase();
    }

    // Database saqlash
    private void saveDatabase() {
        try {
            File file = new File(DB_FILE);
            FileOutputStream fos = new FileOutputStream(file);
            workbook.write(fos);
            fos.close();
            System.out.println("💾 Database saqlandi: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Database saqlashda xatolik: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
