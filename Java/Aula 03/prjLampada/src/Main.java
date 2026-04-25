public class Main {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();

        lampada1.setLigada(true);
        lampada1.mostrarEstado();

        System.out.println(lampada1.getLigada());

        lampada1.desligar();
        lampada1.mostrarEstado();
        lampada1.ligar();
        lampada1.mostrarEstado();

    }
}