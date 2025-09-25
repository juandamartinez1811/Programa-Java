package src.modelo;

public class mascota {
    int id;
    String nombre;
    String Raza;
    String dueño;

    public mascota(int id,String nombre,String Raza,String dueño){
        this.id=id;
        this.nombre=nombre;
        this.Raza=Raza;
        this.dueño=dueño;
    } 
    public int MostrarId(){
        return id;
    }
    public String MostrarNombre() {
        return nombre;
    }

    public void ModificarNombre(String nombre) {
        this.nombre = nombre;
    }
    public String MostrarRaza(){
        return Raza;
    }
    public void ModificarRaza(String Raza){
        this.Raza=Raza;
    }
    public String MostrarDueño(){
        return dueño;
    }
    @Override
    public String toString() {
        return "Administrador:" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + Raza + '\'' + "Dueño" + dueño;
    }

}
