import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class Uletno extends JFrame {
    private static Uletno uletno_uletno;
    private static long last_frame_time;
    private static Image logo;
    private static Image plane;
    private static float plane_x = 0;
    private static float plane_y = 500;
    private static float target_x;
    private static float target_y;
    private static float speed = 100;
    private static boolean is_moving = true;
    
    public static void main(String[] args) throws IOException {
        logo = ImageIO.read(Uletno.class.getResourceAsStream("улетно логотип.png"));
        plane = ImageIO.read(Uletno.class.getResourceAsStream("самолет.png"));
        
        uletno_uletno = new Uletno();
        uletno_uletno.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        uletno_uletno.setLocation(200, 50);
        uletno_uletno.setSize(900, 600);
        uletno_uletno.setResizable(false);
        
        Field field = new Field();
        field.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                is_moving = !is_moving;
                if (!is_moving) {
                    plane_x = e.getX() - plane.getWidth(null)/2;
                    plane_y = e.getY() - plane.getHeight(null)/2;
                }
            }
        });
        
        uletno_uletno.add(field);
        uletno_uletno.setVisible(true);
        last_frame_time = System.nanoTime();
    }
    
    public static void onRepaint(Graphics g) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        
        g.drawImage(logo, 0, 0, null);
        
        if (is_moving) {
            target_x = uletno_uletno.getWidth() - plane.getWidth(null);
            target_y = 0;
            
            float dx = target_x - plane_x;
            float dy = target_y - plane_y;
            float distance = (float) Math.sqrt(dx*dx + dy*dy);
            
            if (distance > 1) {
                plane_x += (dx / distance) * speed * delta_time;
                plane_y += (dy / distance) * speed * delta_time;
            } else {
                plane_x = 0;
                plane_y = 500;
            }
        }
        
        g.drawImage(plane, (int)plane_x, (int)plane_y, null);
    }
    
    public static class Field extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    }
}