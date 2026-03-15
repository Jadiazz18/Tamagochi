package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventGUI implements ActionListener {

    private ControlJuego control;

    public EventGUI(ControlJuego control) {
        this.control = control;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String comando = e.getActionCommand();

        if(comando.equals("Alimentar")) {
            control.alimentarMascota();
        }

        if(comando.equals("Jugar")) {
            control.jugarConMascota();
        }
    }
}