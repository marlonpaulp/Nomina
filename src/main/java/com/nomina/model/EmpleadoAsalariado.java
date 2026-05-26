/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nomina.model;

public class EmpleadoAsalariado extends Empleado {
    private int anios;

    public EmpleadoAsalariado(String nombre, double salarioBase, int anios) {
        super(nombre, salarioBase);
        this.anios = anios;
    }

    @Override
    public double calcularSalario() {
        double bono = (anios > 5) ? salarioBase * 0.10 : 0;
        double alimentacion = 1000000;
        return salarioBase + bono + alimentacion;
    }
}
