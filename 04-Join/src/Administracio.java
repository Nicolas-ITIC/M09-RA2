public class Administracio {

    private final int num_poblacio_activa = 50;
    private final Treballador[] poblacio_activa = new Treballador[num_poblacio_activa];

    public Administracio() {
        for (int i = 0; i < num_poblacio_activa; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000f, 20, 65);
        }
    }

    public void inicia() {
        for (Treballador t : poblacio_activa) {
            t.start();
        }
        // Esperem que tots acabin abans de mostrar estadístiques
        for (Treballador t : poblacio_activa) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        for (Treballador t : poblacio_activa) {
            String total = String.format("%.2f", t.getCobrat()).replace('.', ',');
            System.out.println(t.getName() + " -> edat: " + t.getEdat() + " / total: " + total);
        }
    }

    public static void main(String[] args) {
        new Administracio().inicia();
    }
}