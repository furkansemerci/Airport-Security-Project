package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentEquipment;

public class FirstAidKit implements IncidentEquipment{

    public String getEquipmentName(){
        return "First Aid Kit";
    }
    public void utilize(){
        System.out.println("  [USE] First aid supplies distributed");
    }
}
