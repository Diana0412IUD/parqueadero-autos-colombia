public class Pago {

    private double valor;

    public Pago(double valor) {
        this.valor = valor;
    }

    public void mostrarPago() {
        System.out.println("Valor del pago: $" + valor);
    }
}