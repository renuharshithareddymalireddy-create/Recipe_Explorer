package test;



import javax.swing.*;

public class ImageTest {
    public static void main(String[] args) {

        ImageIcon icon = new ImageIcon("images/chicken_biryani.jpg");
        JLabel label = new JLabel(icon);
        JOptionPane.showMessageDialog(null, label);

    }
}