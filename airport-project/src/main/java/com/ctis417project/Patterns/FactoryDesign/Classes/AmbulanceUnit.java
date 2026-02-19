package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentUnit;

public class AmbulanceUnit implements IncidentUnit {
    public String getUnitType(){
        return "Ambulance";
    }
    public void deploy(){
        System.out.println("  [DEPLOY] Ambulance dispatched to scene");
    }
}
