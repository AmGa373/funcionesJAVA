package org.example;

import java.lang.classfile.constantpool.DoubleEntry;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //Programar una funcion que permita calcular el salario basico de
        //un analista de datos de SURA
        //en contrato de practicas

        //tenga en cuenta lo siguiente
        //1. calcular las cesantias

        //2. calcular los intereses de las cesantias

        //3. calcular la prima de servicios

        //4. calcular las vacaciones

        //Paso 1:  Simulando el cliente para pedir datos
        Scanner leerTeclado = new Scanner(System.in);

        System.out.print("Digita el nombre completo del empleado: ");
        String nombre = leerTeclado.nextLine();

        System.out.print("Digite el documento del empleado: ");
        String documento = leerTeclado.nextLine();

        System.out.print("Digite el correo del empleado: ");
        String correo = leerTeclado.nextLine();

        System.out.print("Digite la direccion del empleado: ");
        String direccion = leerTeclado.nextLine();

        System.out.print("Digite el numero de cuenta del empleado: ");
        String numeroCuenta = leerTeclado.nextLine();

        System.out.print("Digite el salario mensual del empleado: ");
        Double salarioMensual = leerTeclado.nextDouble();

        System.out.print("Digite el valor de las horas extra: ");
        Double valorHorasExtra = leerTeclado.nextDouble();

        System.out.print("Digite el numero de horas extra trabajadas por el empleado: ");
        Integer numeroHorasExtra = leerTeclado.nextInt();

        //LLAMANDO CONTRATOS DE LAS FUNCIONES

        //LLAMANDO A CALCULAR CESANTIAS
        Double cesantias = calcular_cesantias(salarioMensual, 360);
        //LLAMANDO A CALCULAR INTERESES DE CESANTIAS
        Double interesesCesantias = calcular_intereses_cesantias(salarioMensual);
        //LLAMANDO A CALCULAR PRIMA DE SERVICIOS
        Double primaDeServicios = calcular_prima_de_servicios(salarioMensual,360);
        //LLAMANADO A CALCULAR VACACIONES
        Double vacaciones= calcular_vacaciones(salarioMensual);

        //SALIDAS
        System.out.println("Cesantias: $"+ cesantias);
        System.out.println("Intereses de cesantias: $"+ interesesCesantias);
        System.out.println("Prima de servicios: $"+ primaDeServicios);
        System.out.println("Vacaciones: $"+ vacaciones);

        Double totalLiquidacion = cesantias + interesesCesantias + primaDeServicios + vacaciones;
        System.out.println("\nTotal: $"+totalLiquidacion);
    }

    //FABRICA DE FUNCIONES

    public static Double calcular_cesantias (Double salarioMensual, Integer diasTrabajados) {
        Double cesantias = (salarioMensual * diasTrabajados) / 360;
        return cesantias;
    }
    public static double calcular_intereses_cesantias (Double salarioMensual){
        Double intereses = salarioMensual * 0.12;
        return intereses;
    }
    public static double calcular_prima_de_servicios (Double salarioMensual, Integer diasTrabajados){
        Double prima = (salarioMensual * diasTrabajados) / 360;
        return prima;
    }
    public static double calcular_vacaciones (Double salarioMensual){
        Double vacaciones = salarioMensual * 0.5;
        return vacaciones;
    }
}
