package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentEquipment;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentResourceFactory;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentStaff;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentUnit;

public class SecurityThreatFactory implements IncidentResourceFactory{

    public IncidentUnit createUnit(){
        return new PoliceUnit();
    }

    public IncidentStaff createStaff(){
        return new K9Squad();
    }
    public IncidentEquipment createEquipment(){
        return new PerimeterBarricade();
    }
}
