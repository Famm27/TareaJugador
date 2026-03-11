
import java.util.Date;
public class Jugador {
    int id;
    String name;
    int dorsal;
    Date nacimiento;
    float altura;
    float peso;
    String equipo;

    public void correr() {
        System.out.println(name + " está corriendo");
    }
    public boolean patear(float potencia, String direccion) {
        System.out.println(name + " patea con potencia " + potencia + " hacia " + direccion);
        return true;
    }
    public boolean pasar(Jugador receptor, float fuerza) {
        System.out.println(name + " pasa el balón a " + receptor.name + " con fuerza " + fuerza);
        return true;
    }

}