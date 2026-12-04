import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private final List<Assistent> assistents = new ArrayList<>();
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        this.placesDisponibles = placesMaximes;
    }

    public synchronized void ferReserva(Assistent assistent) throws InterruptedException {
        // while i no if: en despertar cal tornar a comprovar si queda plaça
        while (placesDisponibles == 0) {
            wait();
        }
        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        // remove retorna false si l'assistent no és a la llista
        if (assistents.remove(assistent)) {
            placesDisponibles++;
            System.out.println(assistent.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
    }
}