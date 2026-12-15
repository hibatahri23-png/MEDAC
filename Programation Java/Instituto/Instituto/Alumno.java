public class Alumno {
    private String nombre;
    private String apellido;
    private String dni;
    private int idAlumno;
    private Curso curso;

    // Constructores ----------------------------------------------------------

    // Contructor con parámetros o por defecto
    public Alumno(String nombre, String apellido, String dni, int idAlumno) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.dni      = dni;
        this.idAlumno = idAlumno;
    }

    // Constructor vacío
    public Alumno() {
        this.nombre   = "Nombre por definir";
        this.apellido = "Apellido por definir";
        this.dni      = "DNI por definir";
        this.idAlumno = 0;
    }

    // Constructor de copia
    public Alumno(Alumno a) {
        this.nombre   = a.nombre;
        this.apellido = a.apellido;
        this.dni      = a.dni;
        this.idAlumno = a.idAlumno;
    }

    public Alumno(String nombre) {
        this.nombre   = nombre;
        this.apellido = "Apellido por definir";
        this.dni      = "DNI por definir";
        this.idAlumno = 0;
    }
    // OJO: no puede haber dos constructores con el mismo número y tipo de parámetros
    /*
    public Alumno(String dni) {
        this.nombre   = "Nombre por definir";
        this.apellido = "Apellido por definir";
        this.dni      = dni;
        this.idAlumno = 0;
    }
    */

    public Alumno crearAlumnoConDni(String dni) {
        return new Alumno("", "", dni, 0);
    }

    // Getters y Setters
    public String getNombre()   { return nombre;   }
    public String getApellido() { return apellido; }
    public String getDni()      { return dni;      }
    public int    getIdAlumno() { return idAlumno; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    // Métodos comunes: toString, equals, ...
    @Override
    public String toString() {
        return  "\nAlumno:\n-------\nID: " + this.idAlumno + 
                "\nNombre: " + this.nombre + 
                "\nApellido: " + this.apellido + 
                "\nDNI: " + this.dni;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (o == this) return true;
        if (!(o.getClass().equals(this.getClass()))) return false;

        Alumno a = (Alumno) o;
        
        return (a.dni.equals(this.dni) && a.idAlumno == this.idAlumno);
    }

    // Métodos propios
    public void saludo() {
        System.out.println("El alumno " + this.nombre + " te saluda solemnemente :D");
    }

    // Pruebas unitarias ------------------------------------------------------
    public static void main(String[] args) {
        // Constructor por defecto
        Alumno a = new Alumno("Efrén", "Sánchez", "12345678Z", 1);

        // Constructor nulo
        Alumno b = new Alumno();

        // Constructor de copia
        Alumno c = new Alumno(a);

        // Son equivalentes
        System.out.println(a.toString());
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        b.setNombre("Nuevo alumno");
        b.setApellido("Nuevo alumno");
        b.setDni("22446688A");
        b.setIdAlumno(2);

        System.out.println(b);

        if (a.equals(b)) System.out.println("Algo ha ido mal: a y b son iguales :(");
        else System.out.println("Todo ha ido bien: a y b NO son iguales :)");
        if (a.equals(c)) System.out.println("Todo ha ido bien: a y c son iguales :)");

        a.saludo();
    }
}
