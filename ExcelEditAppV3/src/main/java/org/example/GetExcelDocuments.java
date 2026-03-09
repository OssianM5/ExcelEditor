package org.example;

import java.io.File;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetExcelDocuments {
    File folder;
    GetExcelDocuments(String folderPath){
        folder = new File(folderPath);
    }
    public static boolean isExcelFile(File file) {
        try {
            Workbook workbook = WorkbookFactory.create(file);
            // If creating the workbook is successful, the file is an Excel file
            return true;
        } catch (Exception e) {
            // An exception indicates that the file is not an Excel file
            return false;
        }
    }
    public String[] showFiles(){
        String[]  fileArray = new String[50];
        int i =0;
        if (folder.isDirectory()) {
            File[] files = folder.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (isExcelFile(file)) {
                        fileArray[i]=file.getName().toString();
                        i++;
                    } else {
                    }
                }
            }
        }
        return fileArray;
    }

}
