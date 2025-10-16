/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.c5d419tarea1;

/**
 *
 * @author Usuario
 */
public class WaterConsumption {

    //Atributos
    private int productionConsumption;
    private int cleaningConsumption;
    private int officeConsumption;
    private int consumptionLimit;

    //Metodos
    public void setProductionConsumption(int liters) {
        this.productionConsumption = liters;
    }

    public void setCleaningConsumption(int liters) {
        this.cleaningConsumption = liters;
    }

    public void setOfficeConsumption(int liters) {
        this.officeConsumption = liters;
    }

    public int getTotalConsumption() {
        return productionConsumption + cleaningConsumption + officeConsumption;
    }

    public String getAreaWithHighestConsumption() {
        if (productionConsumption >= cleaningConsumption && productionConsumption >= officeConsumption) {
            return "Producción";
        } else if (cleaningConsumption >= productionConsumption && cleaningConsumption >= officeConsumption) {
            return "Limpieza";
        } else {
            return "Oficinas";
        }
    }

    public String getConsumptionStatus() {
        int total = getTotalConsumption();
        if (total > consumptionLimit) {
            return "El consumo excede el límite (" + consumptionLimit + " litros)";
        } else if (total == consumptionLimit) {
            return "El consumo cumple exactamente el límite";
        } else {
            return "El consumo está por debajo del límite";
        }
    }

    public String getAverages() {
        int total = getTotalConsumption();
        if (total == 0) {
            return "No hay consumo registrado.";
        }

        double prod = (productionConsumption * 100.0) / total;
        double clean = (cleaningConsumption * 100.0) / total;
        double office = (officeConsumption * 100.0) / total;

        return "Porcentaje de consumo: "
                + "n\1. Produccion: " + prod
                + "n\2. Limpieza: " + clean
                + "n\3. oficina: " + office;
    }

    public void reset() {
        productionConsumption = 0;
        cleaningConsumption = 0;
        officeConsumption = 0;
    }
}
