public class Alumno {
    private string nombre;
    private string apellido;
    private string apellido2;
    private string dni;
    private int idAlumno;

    //Constructores
    public alumno(String nombre, String apellido, String apellido2, String dni, int idAlumno){
        this.nombre = nombre;
        this.apellido = apellido;
        this.apellido2 = apellido2;
        this.dni = dni;
        this.idAlumno = idAlumno;
    
    }
    //constroctur vacio 
    public alumno (alumno a){
        this.nombre = a.nomber; 
        this.apellido = a.apellido;
        this.apellido2 = a.apellido2;
        this.dni = a.dni;

    }
    //Getters
        public string getNombre() {
            return nombre;
        }
    
        public string getApellido() {
            return apellido;
        }

        public string getApellido2() {
            return apellido2;
        }

        public string getDni() {
            return dni;
        }

        public int getIdAlumno() {
            return idAlumno;
        }
    //setters
        public void setNombre(string nombre) {
            this.nombre = nombre;
        }

        public void setApellido(string apellido) {
            this.apellido = apellido;
        }

        public void setApellido2(string apellido2) {
            this.apellido2 = apellido2;
        }

        public void setDni(string dni) {
            this.dni = dni;
        }

        public void setIdAlumno(int idAlumno) {
            this.idAlumno = idAlumno;
        }
        //Getters y setters
    ----
