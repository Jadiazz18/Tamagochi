package modelo;

public class Mascota implements IMascota {

    private int energia;
    private int felicidad;

    public Mascota() {
        energia = 50;
        felicidad = 50;
    }

    @Override
    public void alimentar() {
        energia += 20;
        felicidad -= 10;
    }

    @Override
    public void jugar() {
        felicidad += 25;
        energia -= 15;
    }

    @Override
    public boolean estaViva() {
        return energia > 0 && felicidad > 0;
    }

    @Override
    public int getEnergia() {
        return energia;
    }

    @Override
    public int getFelicidad() {
        return felicidad;
    }
}
