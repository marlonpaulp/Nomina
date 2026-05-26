/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nomina.model;

public class EmpleadoPorHoras extends Empleado {
    private int horasTrabajadas;
    private double tarifa;
    private int anios;
    private boolean fondoAhorro;

    public EmpleadoPorHoras(String nombre, double tarifa, int horas, int anios, boolean fondo) {
        super(nombre, 0);
        this.tarifa = tarifa;
        this.horasTrabajadas = horas;
        this.anios = anios;
        this.fondoAhorro = fondo;
    }

    @Override
    public double calcularSalario() {
        if (horasTrabajadas < 0) throw new IllegalArgumentException("Horas inválidas");

        double salario = (horasTrabajadas <= 40) ?
                horasTrabajadas * tarifa :
                (40 * tarifa) + ((horasTrabajadas - 40) * tarifa * 1.5);

        if (anios > 1 && fondoAhorro) {
            salario += salario * 0.02;
        }

        return salario;
    }
}
