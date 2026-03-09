package org.example;

import org.apache.poi.ss.formula.functions.Replace;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.impl.common.SAXHelper;
import org.w3c.dom.NameList;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class InsertIntoExcel {

    InsertIntoExcel(){
    }


      int Insert(String Path, String sheet, String Text, String Name,String Date, String Replacement) {
        try (FileInputStream fileInputStream = new FileInputStream(Path)) {

            Workbook workbook = new XSSFWorkbook(fileInputStream);

            Sheet sheetByName = workbook.getSheet(sheet);

            int nextRowIndex = sheetByName.getLastRowNum() + 1;

            Row NewRow = sheetByName.createRow(nextRowIndex);

            int lastRowIndex = -1;

            for (int rowIndex = sheetByName.getLastRowNum(); rowIndex >= sheetByName.getFirstRowNum(); rowIndex--) {
                Row row = sheetByName.getRow(rowIndex);
                if (row != null) {
                    Cell cell = row.getCell(3); // Column D (0-indexed)
                    if (cell != null && cell.getCellType() == CellType.STRING) {
                        String cellValue = cell.getStringCellValue().trim();
                        if (!cellValue.isEmpty()) {
                            lastRowIndex = rowIndex;
                            break;
                        }
                    }
                }
            }
            lastRowIndex+=1;
            Row LastRow = sheetByName.createRow(lastRowIndex);
            System.out.println(lastRowIndex);

            if (sheetByName != null) {

                Cell DateCell=LastRow.createCell(3);
                DateCell.setCellValue(Date);

                Cell TextCell = LastRow.createCell(4);
                TextCell.setCellValue(Text);

                Cell ReplacementCell = LastRow.createCell(6);
                ReplacementCell.setCellValue(Replacement);

                Cell NameCell= LastRow.createCell(7);
                NameCell.setCellValue(Name);

                try (FileOutputStream outputStream = new FileOutputStream(Path)) {
                    workbook.write(outputStream);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Sheet not found!");
            }
            workbook.close();

        }catch (java.io.IOException e){
            e.printStackTrace();
        }
         return 0;
    }
}
