public class Asignatura {
    private int idAsignatura;
    private String nombre;
    private int horas;
    private int curso;  // Indica si es 1º o 2º

    // Constructores ----------------------------------------------------------
    // Contructor con parámetros
    public Asignatura(int idAsignatura, String nombre, int horas, int curso) {
        this.idAsignatura = idAsignatura;
        this.nombre       = nombre;
        this.horas        = horas;

        // Validamos que el curso pasado como parámetro es correcto (1 o 2)
        if (curso < 1 || curso > 2) 
            this.curso = 0; // No metemos un curso erróneo, metemos 0 para indicarlo
        else
            this.curso        = curso;
    }

    // Contructor vacío
    public Asignatura() {
        this.idAsignatura = 0;
        this.nombre       = "";
        this.horas        = 0;
        this.curso        = 0;
    }

    // Contructor de copia
    public Asignatura(Asignatura a) {
        this.idAsignatura = a.idAsignatura;
        this.nombre       = a.nombre;
        this.horas        = a.horas;
        this.curso        = a.curso;
    }

    // Getters y Setters ------------------------------------------------------
    // Getters
    public int getIdAsignatura() { return idAsignatura;  }
    public String getNombre()    { return nombre;        }
    public int getHoras()        { return horas;         }
    public int getCurso()        { return curso;         }

    // Setters
    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public void setCurso(int curso) {
        // Validamos que el curso pasado como parámetro es correcto (1 o 2)
        if (curso < 1 || curso > 2) 
            this.curso = 0; // No metemos un curso erróneo, metemos 0 para indicarlo
        else
            this.curso        = curso;
    }

    // Métodos comunes --------------------------------------------------------
    @Override
    public String toString() {
        return "\n\n\n-----------\nAsignatura:\n-----------" + 
               "\n- idAsignatura:\t" + this.idAsignatura + 
               "\n- Nombre:\t" + this.nombre + 
               "\n- Horas:\t" + this.horas + 
               "\n- Curso:\t" + this.curso + "\n";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (o == this) return true;
        if (!(o.getClass().equals(this.getClass()))) return false;

        Asignatura a = (Asignatura) o;

        return (this.idAsignatura == a.idAsignatura);
    }

    // Pruebas unitarias ------------------------------------------------------
    public static void main(String[] args) {
        Asignatura prog = new Asignatura(1, "Programación", 250, 1);

        System.out.println(prog);

        Asignatura prog2 = new Asignatura(prog);
        System.out.println(prog2);

        if (prog.equals(prog2)) System.out.println("Las asignaturas son iguales");
        else  System.out.println("Las asignaturas son distintas");

        Asignatura si = new Asignatura();
        si.setIdAsignatura(2);
        si.setNombre("Sistemas Informáticos");
        si.setHoras(160);
        si.setCurso(1);

        System.out.println(si);

        //prog.equals(null);
        //prog.equals(prog);
    }
}
