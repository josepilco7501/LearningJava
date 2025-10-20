import java.util.Arrays;

public class ClasesAbstractas {
    public static void main(String[] args) {

        Persona[] personas = new Persona[2];

        Persona persona1 = new Empleado2("Pedro", 2000, 2032);

        personas[0] = persona1;
        personas[1] = new Alumno("Jose", "Disegno y Desarrollo de Software");

        for (Persona p: personas){
            System.out.println(p.dameDescripcion());
        }
    }
}

abstract class Persona{

    private String nombre;

    public Persona (String nombre){
        this.nombre = nombre;
    }

    public String dameNombre(){
        return nombre;
    }
    public abstract String dameDescripcion();
}

class Empleado2 extends Persona {

    private double sueldo;
    private int agnoIngreso;

    public Empleado2(String nombre, double sueldo, int agnoIngreso) {
        super(nombre);
        this.sueldo = sueldo;
        this.agnoIngreso = agnoIngreso;
    }

    public void subeSueldo(int aumentoSueldo) {
        sueldo += sueldo * ((double) aumentoSueldo / 100);
    }

    public double dameSueldo() {
        return sueldo;
    }

    public String dameDescripcion() {
        return "Este empleado tiene un nombre: " + dameNombre() + " con un sueldo de "
                + sueldo;
    }
}

    class Alumno extends Persona {

        private String carrera;

        public Alumno(String nombre, String carrera) {
            super(nombre);
            this.carrera = carrera;
        }

        public String dameDescripcion() {
            return "El alumno " + dameNombre() + " estudia la carrera " + carrera;
        }
    }



