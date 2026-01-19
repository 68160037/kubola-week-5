import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class lab6 {

    public static void main(String[] args) {

       
        JFrame frame = new JFrame("Open Text File");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

      
        JButton btnOpen = new JButton("Open File .txt");

  
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);

     
        JScrollPane scrollPane = new JScrollPane(textArea);

        frame.add(btnOpen, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

   
        btnOpen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File file = fileChooser.getSelectedFile();

                    try {
                        BufferedReader reader = new BufferedReader(
                                new FileReader(file)
                        );

                        textArea.setText(""); // ล้างข้อความเก่า
                        String line;

                        while ((line = reader.readLine()) != null) {
                            textArea.append(line + "\n");
                        }

                        reader.close();

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(
                                frame,
                                "Cannot read file.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        });

    
        frame.setVisible(true);
    }
}