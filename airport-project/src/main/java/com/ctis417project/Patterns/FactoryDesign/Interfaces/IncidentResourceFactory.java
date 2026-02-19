package com.ctis417project.Patterns.FactoryDesign.Interfaces;

public interface IncidentResourceFactory{

    IncidentUnit createUnit();
    IncidentStaff createStaff();

    IncidentEquipment createEquipment();
}