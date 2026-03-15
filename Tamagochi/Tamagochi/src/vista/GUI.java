package vista;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;

public class GUI extends JFrame implements IGUI {

    private JLabel imagenMascota;
    private JButton btnAlimentar;
    private JButton btnJugar;
    private JProgressBar barraEnergia;
    private JProgressBar barraFelicidad;

    public GUI() {
        setTitle("MiPequeñoAmiguito");
        setSize(500,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        //He intentado poner imagenes para cada estado, pero no me ha salido

       //imagenMascota = new JLabel(new ImageIcon("normal.png"));
      //add(imagenMascota);

        barraEnergia = new JProgressBar(0, 100);
        barraFelicidad = new JProgressBar(0, 100);

        btnAlimentar = new JButton("Alimentar");
        btnJugar = new JButton("Jugar");

        add(new JLabel("Energia"));
        add(barraEnergia);

        add(new JLabel("Felicidad"));
        add(barraFelicidad);

        add(btnAlimentar);
        add(btnJugar);

        setVisible(true);
    }

    public void addAlimentarListener(ActionListener listener) {
        btnAlimentar.addActionListener(listener);
    }

    public void addJugarListener(ActionListener listener) {
        btnJugar.addActionListener(listener);
    }

    @Override
    public void actualizarEnergia(int energia) {
        barraEnergia.setValue(energia);
        if (energia > 70) {
            barraEnergia.setForeground(Color.GREEN);
        } else if (energia > 30) {
            barraEnergia.setForeground(Color.ORANGE);
        } else {
            barraEnergia.setForeground(Color.RED);
        }
    }

    @Override
    public void actualizarFelicidad(int felicidad) {
        barraFelicidad.setValue(felicidad);
        if (felicidad > 70) {
            barraFelicidad.setForeground(Color.GREEN);
        } else if (felicidad > 30) {
            barraFelicidad.setForeground(Color.ORANGE);
        } else {
            barraFelicidad.setForeground(Color.RED);
        }
    }

   // @Override
   // public void actualizarImagen(int energia, int felicidad) {
     //   if (energia <= 0 || felicidad <= 0) {
     //       imagenMascota.setIcon(new ImageIcon("muerto.png"));
     //   } else if (felicidad > 80) {
    //        imagenMascota.setIcon(new ImageIcon("feliz.png"));
    //    } else if (energia < 30) {
     //       imagenMascota.setIcon(new ImageIcon("hambriento.png"));
     //   } else {
       //     imagenMascota.setIcon(new ImageIcon("normal.png"));
     //   }
  //  }

    @Override
    public void mostrarGameOver() {
        JOptionPane.showMessageDialog(this, "Tu criaturita ha muerto :( ");
        btnAlimentar.setEnabled(false);
        btnJugar.setEnabled(false);
    }
}