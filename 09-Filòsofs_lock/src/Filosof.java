import java.util.Random;

public class Filosof extends Thread {
    private long iniciGana;
    private long fiGana;
    private long gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.iniciGana = System.currentTimeMillis();
        this.gana = 0;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");

        System.out.println(getName() + " menja amb gana " + calcularGana());
        Thread.sleep(1000 + random.nextInt(1001)); // entre 1s i 2s
        System.out.println(getName() + " ha acabat de menjar");

        resetGana();
        deixarForquilles();
        System.out.println(getName() + " deixa les forquilles");
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void deixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
    }

    public void pensar() throws InterruptedException {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");
        Thread.sleep(1000 + random.nextInt(1001)); // entre 1s i 2s
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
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
}
