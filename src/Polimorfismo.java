import java.util.Arrays;

public class Polimorfismo {
    public static void main(String[] args) {

        Empleado empleadoJose = new Empleado("Jose", 30000, 2026);
        Empleado empleadoAbraham = new Empleado("Abraham" , 25000, 2029);
        Empleado empleadaMaria = new Empleado("Maria" , 55000, 2029);

        /**
         * Creando Jefes
         */

        Jefatura jefe_RRHH = new Jefatura("Jefe", 70000, 3123);
        jefe_RRHH.estableceIncentivo(5000);

        /**
         * Usando polimorfismo, creo un array de tipo Empleados, pero al agregar empleados de tipo jefe
         * estoy usando el concepto de polimorfismo. Para que esto funcione es necesario que la subclase
         * Jefatura que crea objetjos para jefes pertenezca o sea sublcase de la clase Empleado
         */

        Empleado[] misEmpleados = new Empleado[5];
        misEmpleados[0] = empleadoJose;
        misEmpleados[1] = empleadaMaria;
        misEmpleados[2] = empleadoAbraham;
        misEmpleados[3] = jefe_RRHH;
        misEmpleados[4] = new Jefatura("Cuek", 50000, 2022);

        /**
         * Haciendo uso de casting para usar el metodo establece incentivo que pertenece a la clase Jefatura
         * en un objeto del array de tipo Empleado
         */

        //misEmpleados[5].estableceIncentivo No es posbile porque el array es de tipo Empleado

        Jefatura jefaCuek = (Jefatura) misEmpleados[4];
        jefaCuek.estableceIncentivo(50000);


        //((Jefatura) misEmpleados[4]).estableceIncentivo(50000); OTRA MANERA DE HACER EL CAST

        /**
         * Subiendo sueldo a todos los empleados haciendo uso del bucle for y metodo subeSueldo
         */

        for (Empleado e : misEmpleados){
            e.subeSueldo(5);
        }

        /***
         * Haciendo uso de la interfaz comparable para ordenar los objetos empleados de acuerdo a su sueldo
         */

        Arrays.sort(misEmpleados);

        /**
         * Recorriendo el array para mostrar informacion
         */

        for(Empleado e : misEmpleados){
            System.out.println("Nombre: " + e.dameNombnre()
                                + ", Sueldo: " +  e.dameSueldo());
        }

        Empleado director_comercial = new Jefatura("Sandra", 2000, 2000);
        Comparable ejemplo = new Empleado("Elisabeth", 9555, 2000);

        if(director_comercial instanceof Empleado){
            System.out.println("Es de tipo Empleado");
        }

        if(ejemplo instanceof Comparable){
            System.out.println("Implementa la interfaz comparable");
        }

        System.out.println(((Jefatura) director_comercial).tomarDecisiones("Subir sueldo en un 10% a todos los empleados"));
        System.out.println(director_comercial.estableceBonus(500));
        System.out.println(empleadoJose.estableceBonus(500));

    }
}

class Empleado implements Comparable, Trabajadores{
    private String nombre;
    private double sueldo;
    private int agnoIngreso;

    public Empleado(String nombre, double sueldo, int agnoIngreso){
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.agnoIngreso = agnoIngreso;
    }

    public void subeSueldo(int aumentoSueldo){
        sueldo += sueldo*((double) aumentoSueldo /100);
    }

    public double dameSueldo(){
        return sueldo;
    }

    public String dameNombnre(){
        return nombre;
    }


    @Override
    public int compareTo(Object unEmpleado) {
        Empleado unEmpleado1 = (Empleado) unEmpleado;

        if(this.dameSueldo() < unEmpleado1.dameSueldo()){
            return -1;
        }
        if(this.dameSueldo() > unEmpleado1.dameSueldo()){
            return 1;
        }
        return 0;
    }


    @Override
    public double estableceBonus(double gratificacion) {
        return Trabajadores.bonus_base + gratificacion;
    }
}

class Jefatura extends Empleado implements Jefes{

    private double incentivo;

    public Jefatura(String nombre, double sueldo, int agnoIngreso){
        super(nombre, sueldo, agnoIngreso);
    }

    public double dameSueldo(){
        return super.dameSueldo() + incentivo;
    }

    public void estableceIncentivo(double incentivo){
        this.incentivo = incentivo;
    }


    @Override
    public String tomarDecisiones(String decision) {
        return "Un miembro de la direccion ha tomado una decision: " + decision;
    }

    @Override
    public double estableceBonus(double gratificacion) {
        double prima = 2000;
        return Trabajadores.bonus_base + gratificacion + prima;
    }
}


