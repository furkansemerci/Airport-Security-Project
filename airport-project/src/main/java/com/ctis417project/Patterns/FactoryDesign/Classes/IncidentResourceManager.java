package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentEquipment;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentResourceFactory;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentStaff;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentUnit;

public class IncidentResourceManager {
    public void createIncident(String type){

        System.out.println("\n[ABSTRACT FACTORY PATTERN]");

        IncidentResourceFactory factory;

        if(type.equalsIgnoreCase("medical")){
            factory=new MedicalEmergencyFactory();
        }
        else if(type.equalsIgnoreCase("security")){
            factory= new SecurityThreatFactory();
        }
        else{
            System.out.println("Invalid type");
            return;
        }

        IncidentUnit unit=factory.createUnit();
        IncidentStaff staff=factory.createStaff();
        IncidentEquipment equipment=factory.createEquipment();

        System.out.println("Created: " + unit.getUnitType());
        unit.deploy();

        System.out.println("Created: " + staff.getRole());
        staff.respond();

        System.out.println("Created: " + equipment.getEquipmentName());
        equipment.utilize();
    }
}
