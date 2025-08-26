import javax.swing.*;
import java.awt.*;

public class TRENING {
    public static void main(String[] args) {
        String tall;
        tall = JOptionPane.showInputDialog("Skriv inn et desimaltall:");

        double desimalTall = 1;


        try {
            desimalTall = Double.parseDouble(tall);
    } catch (Exception e) {
            desimalTall = 0;
            JOptionPane.showMessageDialog(null, "Du har ikke skrevet inn et tall.");
        }
        System.out.println("Tallet er "+desimalTall);

    }
}