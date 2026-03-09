package org.example;

import org.apache.poi.ss.formula.functions.Replace;

import javax.swing.*;
import javax.swing.plaf.DesktopPaneUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class UserFrame extends JFrame implements ActionListener {
    JComboBox ExcelList;
    JComboBox SheetList;
    String[] SheetArray;
    ReadFolderPath readFolderPath = new ReadFolderPath();
    String excelPath = readFolderPath.getFolderPath();

    JButton SubmitButton = new JButton("Submit");

    JTextField DescriptionField = new JTextField();

    JTextField NameField = new JTextField();

    JTextField DateField = new JTextField();
    JTextField ReplacementField = new JTextField();

    UserFrame(){

        GetExcelDocuments getExcelDocuments = new GetExcelDocuments(excelPath);

        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(800,800);
        this.setLayout(new FlowLayout());
        this.setVisible(true);


        DescriptionField.setPreferredSize(new Dimension(600,40));
        NameField.setPreferredSize(new Dimension(150,40));
        ReplacementField.setPreferredSize(new Dimension(250,40));
        DateField.setPreferredSize(new Dimension(250,40));

        DescriptionField.setText("Actiune inteprinsa");
        ReplacementField.setText("Denumie/Cod piesa inlocuita");
        NameField.setText("Efectuat de catre");
        DateField.setText("Data");

        this.add(SubmitButton);
        this.add(DescriptionField);
        this.add(NameField);
        this.add(DateField);
        this.add(ReplacementField);
        SubmitButton.addActionListener(this);

        String[] excelArray = getExcelDocuments.showFiles();
        ExcelList = new JComboBox(excelArray);
        ExcelList.addActionListener(this);

        this.add(ExcelList);
        this.add(SheetList);
        this.pack();

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==ExcelList){
            String absoluteExcelPath = excelPath +"\\"+ ExcelList.getSelectedItem();
            SearchExcelSheets searchExcelSheets = new SearchExcelSheets();
            SheetArray = searchExcelSheets.getExcelSheets(absoluteExcelPath);
            SheetList = new JComboBox(SheetArray);
            for(int i=0;i<SheetArray.length;i++){
                SheetList.addItem(SheetArray[i]);
            }
            this.add(SheetList);

        }

        if(e.getSource()==SubmitButton){
            String ExcelAbsolutePath=excelPath+"\\"+ExcelList.getSelectedItem();

            //System.out.println(ExcelAbsolutePath);

            InsertIntoExcel insertIntoExcel = new InsertIntoExcel();

            insertIntoExcel.Insert(ExcelAbsolutePath,SheetList.getSelectedItem().toString(),DescriptionField.getText(),NameField.getText(),DateField.getText(),ReplacementField.getText());
        }
    }
}
