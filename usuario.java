public class Usuario {

    private String nombre;
    private String documento;

    public Usuario(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }

    public void mostrarUsuario() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
    }
}