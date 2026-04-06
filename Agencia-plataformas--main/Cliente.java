public class Cliente {

    protected String nombre;
    protected String apellido;
    protected String telefono;
    protected String cedula;

    public Cliente(String nombre, String apellido, String telefono, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.cedula = cedula;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getTelefono() { return telefono; }
    public String getCedula() { return cedula; }


    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }


    public String nombreFormateado() {
        return nombre.substring(0,1).toUpperCase() + nombre.substring(1).toLowerCase() + " " +
               apellido.substring(0,1).toUpperCase() + apellido.substring(1).toLowerCase();
    }

    public String telefonoFormateado() {
        if (telefono != null && telefono.length() == 10) {
            return telefono.substring(0,3) + "-" + telefono.substring(3,6) + "-" + telefono.substring(6);
        }
        return telefono;
    }

    public boolean telefonoValido() {
        return telefono != null && telefono.matches("\\d{7,10}");
    }

    public boolean cedulaValida() {
        return cedula != null && cedula.matches("\\d+");
    }

    public boolean datosValidos() {
        return nombre != null && !nombre.isEmpty() &&
               apellido != null && !apellido.isEmpty() &&
               telefonoValido() &&
               cedulaValida();
    }


    public String generarReporte() {
        return "===== CLIENTE =====\n" +
               "Nombre: " + nombreFormateado() + "\n" +
               "Cédula: " + cedula + "\n" +
               "Teléfono: " + telefonoFormateado() + "\n";
    }


    public void saludar() {
        System.out.println("Hola, soy " + nombreFormateado());
    }


    @Override
    public String toString() {
        return "Cliente{" +
               "nombre='" + nombreFormateado() + '\'' +
               ", cedula='" + cedula + '\'' +
               ", telefono='" + telefonoFormateado() + '\'' +
               '}';
    }
}