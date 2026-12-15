import java.util.Arrays;
/**
 * Curso
 * 
 * Clase que representa un Ciclo Formativo de Grado Medio o Superoir
 * 
 * @author Efrén Sánchez
 * @version 1.0
 * @see Alumno
 * @since 25/11/2026
 */
public class Curso {
    private int idCurso;
    private String nombre;
    private String aula;
    private Asignatura [] asignaturas;

    // Constructores ----------------------------------------------------------
    // Constructor por defecto o con parámetros
    public Curso(int idCurso, String nombre, String aula, Asignatura [] asignaturas) {
        this.idCurso     = idCurso;
        this.nombre      = nombre;
        this.aula        = aula;
        this.asignaturas = asignaturas;
    }

    // Constructor vacío
    public Curso() {
        this.idCurso     = 0;
        this.nombre      = "";
        this.aula        = "";
        this.asignaturas = new Asignatura[0];
    }

    // Costructor de copia
    public Curso(Curso c) {
        this.idCurso     = c.idCurso;
        this.nombre      = c.nombre;
        this.aula        = c.aula;
        this.asignaturas = c.asignaturas;
    }
    // Getters y Setters ------------------------------------------------------
    public void setIdCurso(int idCurso) {  this.idCurso = idCurso; }
    public void setNombre(String nombre) { this.nombre = nombre;   }
    public void setAula(String aula) {     this.aula = aula;       }
    public void setAsignaturas(Asignatura[] asignaturas) { this.asignaturas = asignaturas; }

    public int getIdCurso() {              return idCurso;     }
    public String getNombre() {            return nombre;      }
    public String getAula() {              return aula;        }
    public Asignatura[] getAsignaturas() { return asignaturas; }

    // Métodos comunes
    @Override
    public String toString() {
        /*
        // Opción 1 - Mala, no se imprime correctamente el vector de asignaturas
        String salida = "\n\nCurso:\n------" + 
                        "\n- idCurso:\t" + this.idCurso + 
                        "\n- nombre:\t" + this.nombre + 
                        "\n- aula:\t" + this.aula +  
                        "\n- asignaturas:\t" + this.asignaturas; 
        return salida;
        */
        // Opción 2
        String salida = "\n\nCurso:\n------" + 
                        "\n- idCurso:\t" + this.idCurso + 
                        "\n- nombre:\t" + this.nombre + 
                        "\n- aula:\t\t" + this.aula + 
                        "\n--- Asignaturas:";
    
        for (int i = 0; i < asignaturas.length; i++)
            salida += ("\nA" + (i+1) + ": " + asignaturas[i].getNombre());
        
        return salida;
        /*
        // Opción 3
        String salida = "\n\nCurso:\n------" + 
                        "\n- idCurso:\t" + this.idCurso + 
                        "\n- nombre:\t" + this.nombre + 
                        "\n- aula:\t\t" + this.aula + 
                        "\n--- Asignaturas:";

        // Muestra todo el detalle de las asignaturas
        for (int i = 0; i < asignaturas.length; i++)
            salida += ("\nA" + (i+1) + ": " + asignaturas[i].toString());

        return salida;
        */
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (o == this) return true;
        if (!(o.getClass().equals(this.getClass()))) return false;

        Curso c = (Curso) o;
        
        if (c.asignaturas.length != this.asignaturas.length) return false;
        /*
        // Para comparar las asignaturas 1 a 1
        boolean iguales = true;
        for (int i =0; i < this.asignaturas.length; i++) {
            if (!(this.asignaturas[i].equals(c.asignaturas[i]))) {
                iguales = false;
                break;
            }
        }

        // Comparamos los vectores de asignaturas utilizando la clase Arrays
        return (iguales && 
                c.idCurso == this.idCurso && 
                c.nombre.equals(this.nombre) && 
                c.aula.equals(this.aula));
        */    
        return (Arrays.equals(c.asignaturas, this.asignaturas) && 
                c.idCurso == this.idCurso && 
                c.nombre.equals(this.nombre) && 
                c.aula.equals(this.aula));

    }

    public static void main(String[] args) {
        Asignatura prog = new Asignatura(1, "Programación", 250, 1);
        Asignatura bd = new Asignatura(2, "Bases de Datos", 150, 1);
        Asignatura si = new Asignatura(3, "Sistemas Informáticos", 150, 1);
        Asignatura pi = new Asignatura(4, "Proyecto Intermodular", 50, 1);

        Asignatura [] asignaturas = new Asignatura[4];
        asignaturas[0] = prog;
        asignaturas[1] = bd;
        asignaturas[2] = si;
        asignaturas[3] = pi;

        Curso dam = new Curso(1, "Desarrollo de Aplicaciones Multiplataforma", "Aula 10", asignaturas);

        System.out.println(dam);

        Curso daw = new Curso(dam);

        if (dam.equals(daw)) 
            System.out.println("Los dos cursos son iguales");
        else                    
            System.out.println("Los dos cursos NO son iguales");

        daw.setIdCurso(2);
        daw.setNombre("Desarrollo de Aplicaciones Web");
        System.out.println(daw);

        if (dam.equals(daw)) 
            System.out.println("Los dos cursos son iguales");
        else                    
            System.out.println("Los dos cursos NO son iguales");
        
    }
}