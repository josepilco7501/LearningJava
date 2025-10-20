import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class PruebaTemporizador {

    public static void main(String[] args) {

        DameLaHora oyente = new DameLaHora();
        Timer miTemporizador = new Timer(5000,oyente);
        miTemporizador.start();

        JOptionPane.showMessageDialog(null, "Pulsa aceptar para detener");
        System.exit(0);
    }
}

class DameLaHora implements ActionListener{

    @Override
    public void actionPerformed(ActionEvent e) {

        Date horaAhora = new Date();
        System.out.println("Imprimendo la hora acutal cada 3sg: " + horaAhora);
        Toolkit.getDefaultToolkit().beep();

    }
}