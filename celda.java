public class Celda {

    private int numero;
    private boolean ocupada;

    public Celda(int numero) {
        this.numero = numero;
        this.ocupada = false;
    }

    public void ocuparCelda() {
        ocupada = true;
    }

    public void liberarCelda() {
        ocupada = false;
    }

    public void mostrarEstado() {
        System.out.println("Celda: " + numero + " Ocupada: " + ocupada);
    }
}