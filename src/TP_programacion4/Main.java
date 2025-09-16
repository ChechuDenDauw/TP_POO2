
package TP_programacion4;


public class Main {

    public static void main(String[] args) {

        
        Empleado e1 = new Empleado(1001, "Ana García", "Desarrolladora", 70000);

        
        Empleado e2 = new Empleado("Luis Pérez", "Tester");
        Empleado e3 = new Empleado("Carla Romero", "Analista");

       
        e1.actualizarSalario(10); // aumento del 10%
        e2.actualizarSalario(5000); // aumento fijo de $5000

        
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

       
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}
