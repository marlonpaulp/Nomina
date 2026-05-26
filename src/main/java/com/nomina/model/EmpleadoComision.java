/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nomina.model;

public class EmpleadoComision extends Empleado {
    private double ventas;
    private double porcentaje;

    public EmpleadoComision(String nombre, double salarioBase, double ventas, double porcentaje) {
        super(nombre, salarioBase);
        this.ventas = ventas;
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularSalario() {
        if (ventas < 0) throw new IllegalArgumentException("Ventas inválidas");

        double comision = ventas * porcentaje;
        double bono = (ventas > 20000000) ? ventas * 0.03 : 0;
        double alimentacion = 1000000;

        return salarioBase + comision + bono + alimentacion;
    }
}
