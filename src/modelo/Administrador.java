package src.modelo;

public class Administrador {
    private int id;
    private String nombre;
    private String correo;
    private String contraseña;

    // --- Constructor vacío (requerido en muchos frameworks) ---
    public Administrador() {
    }

    // --- Constructor con parámetros ---
    public Administrador(int id, String nombre, String correo, String contraseña) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
    }

    // --- Getters y Setters ---
    public int  MostrarId() {
        return id;
    }

    public String MostrarNombre() {
        return nombre;
    }

    public void ModificarNombre(String nombre) {
        this.nombre = nombre;
    }

    public String MostrarCorreo() {
        return correo;
    }

    public void ModificarCorreo(String correo) {
        this.correo = correo;
    }

    public String Mostrarcontraseña() {
        return contraseña;
    }

    public void Cambiarcontraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    // --- Método opcional: para verificar credenciales ---
    public boolean verificarCredenciales(String correo, String contraseña) {
        return this.correo.equals(correo) && this.contraseña.equals(contraseña);
    }

    @Override
    public String toString() {
        return "Administrador:" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' ;
    }
}
