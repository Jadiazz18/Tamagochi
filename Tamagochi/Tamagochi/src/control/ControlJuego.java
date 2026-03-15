package control;

import modelo.IMascota;
import vista.IGUI;

public class ControlJuego {

    private IMascota mascota;
    private IGUI gui;

    public ControlJuego(IMascota mascota, IGUI gui) {
        this.mascota = mascota;
        this.gui = gui;
    }

    public void alimentarMascota() {
        mascota.alimentar();
        actualizarVista();
    }

    public void jugarConMascota() {
        mascota.jugar();
        actualizarVista();
    }

    private void actualizarVista() {

        gui.actualizarEnergia(mascota.getEnergia());
        gui.actualizarFelicidad(mascota.getFelicidad());

        if(!mascota.estaViva()) {
            gui.mostrarGameOver();
        }
    }
}