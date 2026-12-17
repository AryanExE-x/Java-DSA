package SWING;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
public class MyFrame extends JFrame {
    public MyFrame(){
        JFrame frame = new JFrame(); //a GUI window to add compoments to

        //!or we can remove ^^1st line and replace frame.xyz with this.xyz IT WILL ACT LIKE CONSTRUCTOR 

        frame.setVisible(true); //make frame visible
        frame.setTitle("First Time Of GUI"); //sets the title
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of application. by default it is "HIDE_ON_CLOSE"
        frame.setResizable(false); //prevent frame from being resized
        frame.setSize(420,420); //sets x-dimesnion, y-dimension of the frame
        
        //create an ImageIcon
        ImageIcon image = new ImageIcon("src\\SWING\\Futuristic Neon A Emblem.png"); 
        frame.setIconImage(image.getImage()); //change icon of frame
        
        // frame.getContentPane().setBackground(Color.green);
        frame.getContentPane().setBackground(new Color(0,0,51)); ///0,0,0, black to 255,255,255 white //(red,green,blue)
        //we can also put a hex color code inside instead of rgb
    }
}
