import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class ClasesInternas {
    public static void main(String[] args) {

        Reloj miReloj = new Reloj();
        miReloj.enMarcha(3000,true);

    }
}

class Reloj{

    public void enMarcha(int intervalo, boolean sonido){

        class DameLaHoraySonido implements ActionListener {

            @Override
            public void actionPerformed(ActionEvent evento) {
                Date horaActual = new Date();
                System.out.println("Imprimiendo la hora cada 3 segundos: " + horaActual);

                if (sonido){
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        }

        ActionListener oyente = new DameLaHoraySonido();
        Timer temporizador = new Timer(intervalo, oyente);
        temporizador.start();
        JOptionPane.showMessageDialog(null, "Pulsa Aceptar para detener");
        System.exit(0);


    }

}