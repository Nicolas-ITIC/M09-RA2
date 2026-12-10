public class Taula {
    
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numeroFilosofs) {
        comensals = new Filosof[numeroFilosofs];
        forquilles = new Forquilla[numeroFilosofs];

        for (int i = 0; i < numeroFilosofs; i++) {
            comensals[i] = new Filosof("fil" + i);
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numeroFilosofs; i++) {
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(forquilles[(i + 1) % numeroFilosofs]);
        }
    }

    public void showTaula() {
        for (Filosof filosof : comensals) {
            System.out.println("Comensal:" + filosof.getName()
                    + " esq:" + filosof.getForquillaEsquerra().getNumero()
                    + " dret:" + filosof.getForquillaDreta().getNumero());
        }
        System.out.println("-----------------------------");
    }

    public void cridarATaula() {
        for (Filosof filosof : comensals) {
            filosof.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}