import java.util.Random;

public class Filosof extends Thread {
    private int numero;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random = new Random();

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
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
        System.out.println(getName() + " menja");
        Thread.sleep(1000 + random.nextInt(1001));
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void agafarForquilles() throws InterruptedException {
        agafarForquillaEsquerra();

        while (!agafarForquillaDreta()) {
            deixarForquilla(forquillaEsquerra);
            Thread.sleep(tempsEspera());
            agafarForquillaEsquerra();
        }

        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        System.out.println(getName() + " intenta agafar forquilla esquerra");

        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:"
                        + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait(tempsEspera());
            }
            forquillaEsquerra.setPropietari(numero);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla dreta en mans de:"
                        + forquillaDreta.getPropietari());
                return false;
            }
            forquillaDreta.setPropietari(numero);
            return true;
        }
    }

    public void dixarForquilles() {
        deixarForquilla(forquillaEsquerra);
        deixarForquilla(forquillaDreta);
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        Thread.sleep(1000 + random.nextInt(1001)); // entre 1s i 2s
    }

    @Override
    public void run() {
        try {
            while (true) {
                agafarForquilles();
                menjar();
                dixarForquilles();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void deixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    private int tempsEspera() {
        return 500 + random.nextInt(501); // entre 0,5s i 1s
    }
}
