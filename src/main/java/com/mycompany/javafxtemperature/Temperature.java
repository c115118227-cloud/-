/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxtemperature;
public class Temperature {
    private double celsius;

    public void setCelsius(double c) {
        this.celsius = c;
    }

    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public String suggest() {
        if (celsius < 15.0) {
            return "冷";
        } else if (celsius <= 27.0) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}


/**
 *
 * @author 黃敬恩
 */
