package org.example;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class SearchExcelSheets {

    public String[] getExcelSheets(String filePath){
        String[] excelSheetList = new String[50];
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            for (int i = 0; i < workbook.getNumberOfSheets(); i++)
            {
                excelSheetList[i]=(workbook.getSheetName(i));
                //System.out.println(workbook.getSheetName(i));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return excelSheetList;
    }
}
