package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentUnit;

public class PoliceUnit implements IncidentUnit{

    public String getUnitType(){
        return "Police Squad";
    }

    public void deploy(){
        System.out.println("  [DEPLOY] Police unit securing area");
    }
}
