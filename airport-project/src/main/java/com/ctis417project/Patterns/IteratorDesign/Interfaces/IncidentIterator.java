package com.ctis417project.Patterns.IteratorDesign.Interfaces;

import com.ctis417project.Model.Ticket;

public interface IncidentIterator {

    boolean hasNext();
    Ticket next();
}
