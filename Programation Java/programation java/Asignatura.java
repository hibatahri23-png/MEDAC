public class Asignatura {
    private int idAsignatura;
    private String nombre;
    private int horas;
    private int curso; //Si es para 1º o 2º
    //Constructores vacios ------------------------------------------------------------
    public Asignatura() {
        this.idAsignatura = 0;
        this.nombre = "";
        this.horas = 0;
        this.curso = 0;
    }
    //Constructores con parametros ------------------------------------------------------------
    public Asignatura(int idAsignatura, String nombre, int horas, int curso) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
        this.horas = horas;
        this.curso = curso;
        if(curso <1 || curso >2){
            this.curso = 0; //No metemos un curso erroneo, lo dejamos a 0
        }
    }
    //Getters y setters ------------------------------------------------------------
    public int getIdAsignatura() {
        return idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHoras() {
        return horas;
    }

    public int getCurso() {
        return curso;
    
    }
    public String toString() {
        return "\nAsignatura{" +
                "idAsignatura=" + idAsignatura +
                ", nombre='" + nombre + '\'' +
                ", horas=" + horas +
                ", curso=" + curso +
                '}';
                
    
    public static void main(String[] args) {
        Asignatura asignatura1 = new Asignatura(1, "Matemáticas", 4, 2);
    }
}
