public class curso {
    private int idCurso;
    private String nombre;
    private String aula;
    private Asignatura[] asignaturas;


    



    public curso(int idCurso, String nombre, String aula, Asignatura [] asignaturas) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.aula = aula;
        this.asignaturas = asignaturas; }

    //constructores vacios ------------------------------------------------------------
    public curso() {
        this.idCurso = 0;
        this.nombre = "";
        this.aula = "";
        this.asignaturas = new Asignatura[0];
    }           

    //constructores de copia ------------------------------------------------------------
    public curso(curso c) { 
        this.idCurso = c.idCurso;
        this.nombre = c.nombre;
        this.aula = c.aula;
        this.asignaturas = c.asignaturas;
   }   
    //Getters y setters ------------------------------------------------------------
    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso; }

    public void setNombre(String nombre) {
        this.nombre = nombre; }

    public void setAula(String aula) {
        this.aula = aula; }

    public void setAsignaturas(Asignatura[] asignaturas) {
        this.asignaturas = asignaturas; }

    public int getIdCurso() {
        return idCurso;}

    public String getNombre() {
        return nombre; }

    public String getAula() {
        return aula;}

    public Asignatura[] getAsignaturas() {
        return asignaturas;
    }
    //methhods comonis
    override 
    public String toString() {
        //opcìon 1   
   
        String salida = 











        //opcion 2



        public boolean equals(curso a) {
            if (a == null)  return false;      
            if (a == this) return true; 
            if (a.getClass() != this.getClass()) {  return false;
                curso c = (curso) a;

                if (c.asignaturas.length != this.asignaturas.length) { return false; }

                boolean iguales = true;
                for (int i = 0; i < this.asignaturas.length && iguales; i++) {
                   
                }
                )
            }