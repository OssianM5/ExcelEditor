package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class AdminFrame extends JFrame implements ActionListener {
    JButton selectButton;
    AdminFrame(){

        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());

        selectButton= new JButton("select");
        selectButton.addActionListener(this);
        this.add(selectButton);
        this.pack();
        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==selectButton){
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int response = jFileChooser.showOpenDialog(null);
            if(response==JFileChooser.APPROVE_OPTION){
                super.dispose();
                System.out.println(jFileChooser.getSelectedFile()); //
                String content = jFileChooser.getSelectedFile().toString();
                LoginFrame loginFrame = new LoginFrame();
                try {
                    // Specify the file path
                    String filePath = "excelFolderPath.txt";

                    // Create a FileWriter object
                    FileWriter writer = new FileWriter(filePath);

                    // Write the content to the file
                    writer.write(content);

                    // Close the writer to release resources
                    writer.close();

                    System.out.println("Content written to the file.");
                } catch (IOException exc) {
                    exc.printStackTrace();
                }
            }
        }
    }
}
