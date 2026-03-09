package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFolderPath {
    String filePath = "excelFolderPath.txt";
    String folderPath;
    public String getFolderPath() {
        return folderPath;
    };

    public ReadFolderPath() {
        this.filePath = filePath;
        try{
            FileReader fileReader = new FileReader(filePath);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                folderPath = line; //citim linia
            }
            bufferedReader.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}