package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentEquipment;

public class PerimeterBarricade implements IncidentEquipment {

    public String getEquipmentName(){
        return "Security Barricade";
    }

    public void utilize(){
        System.out.println("  [USE] Perimeter secured with barricades");
    }
}
