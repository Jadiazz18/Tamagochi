package test;

import control.ControlJuego;
import control.EventGUI;
import modelo.Mascota;
import vista.GUI;

public class Main {

    public static void main(String[] args) {

        Mascota mascota = new Mascota();
        GUI gui = new GUI();

        ControlJuego control = new ControlJuego(mascota, gui);

        EventGUI evento = new EventGUI(control);

        gui.addAlimentarListener(evento);
        gui.addJugarListener(evento);

        gui.actualizarEnergia(mascota.getEnergia());
        gui.actualizarFelicidad(mascota.getFelicidad());
    }
}