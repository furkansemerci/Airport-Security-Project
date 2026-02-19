package com.ctis417project.Patterns.FactoryDesign.Classes;

import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentEquipment;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentResourceFactory;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentStaff;
import com.ctis417project.Patterns.FactoryDesign.Interfaces.IncidentUnit;

public class MedicalEmergencyFactory implements IncidentResourceFactory {

    public IncidentUnit createUnit(){
        return new AmbulanceUnit();
    }

    public IncidentStaff createStaff(){
        return new MedicalStaff();
    }
    public IncidentEquipment createEquipment(){
        return new FirstAidKit();
    }
}
