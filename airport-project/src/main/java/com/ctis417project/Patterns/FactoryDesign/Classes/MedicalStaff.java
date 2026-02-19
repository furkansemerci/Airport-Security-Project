package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentStaff;

public class MedicalStaff implements IncidentStaff{

    public String getRole(){
        return "Paramedic";
    }

    public void respond(){
        System.out.println("  [RESPOND] Medical staff providing emergency care");
    }
}
