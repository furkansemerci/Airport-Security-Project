package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentStaff;

public class K9Squad implements IncidentStaff {
    public String getRole(){
        return "K9 Handler";
    }
    public void respond(){
        System.out.println("  [RESPOND] K9 squad conducting sweep");
    }
}
