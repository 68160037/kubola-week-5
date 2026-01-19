import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class lab4 {


    public static void main(String[] args) {



        JFrame frame = new JFrame("Progam with JTextArea");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


     
        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);       
        textArea.setWrapStyleWord(true); 


     
        JScrollPane scrollPane = new JScrollPane(textArea);


       
        JPanel p1 = new JPanel();
        JButton button = new JButton("Show message");
        JButton Save = new JButton("Save");
        p1.add(button);
        p1.add(Save);


      
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();
                JOptionPane.showMessageDialog(frame, text,
                        "Your message: ", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        Save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();


                File dir = new File("D:\\68160018");
                if (!dir.exists()) {
                    dir.mkdirs(); 
                }


                File file = new File(dir, "Message.txt");


                try {
                    FileWriter fw = new FileWriter(file);
                    fw.write(text);
                    fw.close();


                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });


  
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(p1, BorderLayout.SOUTH);


   
        frame.setVisible(true);
    }
}