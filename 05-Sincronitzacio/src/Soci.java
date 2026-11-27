import java.util.Random;

public class Soci extends Thread {

    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random random = new Random();
    private final int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstance();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int mes = 0; mes < maxAnys * 12; mes++) {
            synchronized (compte) {
                if (mes % 2 == 0) {
                    compte.setSaldo(compte.getSaldo() + aportacio);
                } else {
                    compte.setSaldo(compte.getSaldo() - aportacio);
                }
            }

            try {
                Thread.sleep(random.nextInt(esperaMax));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}