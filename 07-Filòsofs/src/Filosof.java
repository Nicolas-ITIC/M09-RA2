import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                mostrar("agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    mostrar("agafa la forquilla dreta " + forquillaDreta.getNumero());

                    mostrar("menja");
                    Thread.sleep(1000 + random.nextInt(1001)); // entre 1s i 2s
                    mostrar("ha acabat de menjar");

                    gana = 0;
                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    haMenjat = true;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    mostrar("deixa l'esquerra(" + forquillaEsquerra.getNumero()
                            + ") i espera (dreta ocupada)");
                }
            }

            if (!haMenjat) {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                Thread.sleep(500 + random.nextInt(501)); // entre 0,5s i 1s
            }
        }
    }

    public void pensar() throws InterruptedException {
        mostrar("pensant");
        Thread.sleep(1000 + random.nextInt(1001)); // entre 1s i 2s
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void mostrar(String missatge) {
        System.out.println("Filòsof: " + getName() + " " + missatge);
    }
}