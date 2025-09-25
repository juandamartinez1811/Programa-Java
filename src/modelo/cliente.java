package src.modelo;

public class cliente {
    private int id;
    private String nombre;
    private String correo;
    private String contraseña;


    public cliente(int id,String nombre,String correo,String contraseña) {
        this.id=id;
        this.nombre=nombre;
        this.correo=correo;
        this.contraseña=contraseña;
    }

    public int MostrarId() {
        return id;
    }   
    public String MostrarNombre(){
        return nombre;
    }
    public void ModificarNombre(String nombre){
        this.nombre=nombre;
    }
    public String MostrarCorreo(){
        return correo;
    }
    public void ModificarCorreo(String correo){
        this.correo=correo;
    }
    public String Mostrarcontraseña(){
        return contraseña;
    }
    public void Mostrarcontraseña(String contraseña){
        this.contraseña=contraseña;
    }
    // --- Método opcional: para verificar credenciales ---
    public boolean verificarCredenciales(String correo, String contraseña) {
        return this.correo.equals(correo) && this.contraseña.equals(contraseña);
    }
    @Override
    public String toString() {
        return "Cliente:" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' ;
    }

    
}
