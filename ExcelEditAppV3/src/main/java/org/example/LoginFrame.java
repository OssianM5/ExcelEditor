package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame implements ActionListener{
    JFrame jFrame = new JFrame();
    JButton buttonUser = new JButton("User");
    JButton buttonAdmin= new JButton("Admin");
    LoginFrame(){
        buttonUser.setBounds(200,200,100,50);
        buttonUser.addActionListener(this);
        buttonAdmin.setBounds(500,200,100,50);
        buttonAdmin.addActionListener(this);

        jFrame.add(buttonUser);
        jFrame.add(buttonAdmin);
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        jFrame.setSize(800,800);
        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==buttonAdmin){
            jFrame.dispose();
            AdminFrame adminFrame = new AdminFrame();
        }
        else if(e.getSource()==buttonUser){
            jFrame.dispose();
            UserFrame userFrame = new UserFrame();

        }
    }
}
