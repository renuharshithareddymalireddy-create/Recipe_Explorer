package com;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
public class ImageUtil {
    public static ImageIcon loadScaled(String path, int width, int height) {
        try {
            if (path == null || path.isEmpty()) {
                return placeholder(width, height);
            }
            File f = new File(path);
            if (!f.exists()) {
                f = new File("images", path);
            }
            if (!f.exists()) {
                return placeholder(width, height);
            }

            ImageIcon icon = new ImageIcon(f.getAbsolutePath());
            if (icon.getIconWidth() <= 0 || icon.getIconHeight() <= 0) {
                return placeholder(width, height);
            }

            Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (Exception e) {
            return placeholder(width, height);
        }
    }
    private static ImageIcon placeholder(int w, int h) {
        Image img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = (Graphics2D) img.getGraphics();
        g2.setColor(new Color(240, 240, 240));
        g2.fillRect(0, 0, w, h);
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawRect(5, 5, w - 10, h - 10);
        g2.drawString("No image", 10, h / 2);
        g2.dispose();
        return new ImageIcon(img);
    }
}