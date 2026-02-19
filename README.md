# ✈️ Airport Customer Service & Incident Management System (CLI)

A **CLI-based Airport Customer Service & Incident Management System** designed to handle passenger inquiries and operational incidents through a terminal interface used by airport staff.  
The system focuses on **clean architecture**, **extensibility** and the practical application of **software design patterns**, running entirely in a **console environment**.

---

## Project Scope

This project enables airport operators to:

- Create, process, assign, and resolve incident tickets via CLI commands
- Handle urgent and non-urgent incidents with different workflows
- Integrate with legacy flight data sources
- Generate text-based notifications and reports
- Manage complex workflows using classic design patterns

All interactions are performed through a **command-line interface**, simulating a real-world airport customer service and incident response system.

---

## System Architecture Overview

The system consists of the following core components:

- Ticket Management System
- Incident Resource Management
- Inquiry Processing Pipeline
- Notification & Messaging System
- Legacy Flight System Integration

The architecture is designed to keep components loosely coupled while remaining easy to extend.

---

## Design Patterns Used

This project intentionally applies multiple **Gang of Four (GoF)** design patterns.

---

### 1. Abstract Factory Pattern

**Purpose:**  
Create families of related incident resources without tightly coupling the system to concrete classes.

**Usage:**  
When an operator creates a major incident (e.g. `create-incident medical`), the system generates a consistent set of related resources.

**Examples:**
- `MedicalEmergencyFactory`
  - AmbulanceUnit
  - MedicalStaff
  - FirstAidKit
- `SecurityThreatFactory`
  - PoliceUnit
  - K9Squad
  - PerimeterBarricade

**Benefit:**  
Ensures consistent object creation and improves scalability when adding new incident types.

---

### 2. Iterator Pattern

**Purpose:**  
Provide a uniform way to traverse different ticket collections.

**Usage:**  
- Urgent tickets are stored in a `PriorityQueue`
- Non-urgent tickets are stored in a `LinkedList`

The `IncidentIterator` allows the system to iterate through all tickets in a unified way for reporting purposes.

**Benefit:**  
Decouples traversal logic from the underlying data structures.

---

### 3. Chain of Responsibility Pattern (Shuffled)

**Purpose:**  
Process inquiries through a chain of handlers until one can handle the request.

**Usage:**  
The inquiry chain consists of:
1. `AutomatedBotHandler`
2. `JuniorAgentHandler`
3. `SeniorManagerHandler`

The chain order can be dynamically rearranged (e.g. Emergency Mode prioritizes senior management).

**Benefit:**  
Flexible and configurable inquiry processing without modifying handler implementations.

---

### 4. Command Pattern

**Purpose:**  
Encapsulate user commands as objects.

**Usage:**  
Commands such as:
- `assign-ticket`
- `resolve-ticket`
- `undo`

are implemented as command objects and executed by a `TerminalInvoker`, which also maintains a command history.

**Benefit:**  
Supports undo functionality and clean separation between input parsing and execution logic.

---

### 5. Bridge Pattern

**Purpose:**  
Decouple message types from message delivery mechanisms.

**Usage:**  
- **Message types:** `UrgentAlert`, `DailyReport`
- **Senders:** `SMS`, `Email`, `Pager`

Messages and sending platforms can be extended independently.

**Benefit:**  
Avoids class explosion and improves extensibility of the notification system.

---

### 6. Adapter Pattern

**Purpose:**  
Integrate legacy systems with incompatible interfaces.

**Usage:**  
The `FlightSystemAdapter` wraps a legacy XML-based flight service and converts its output into clean domain objects.

**Benefit:**  
Isolates legacy complexity and keeps the core system clean and maintainable.

---

## Sample CLI Commands

```bash
create-incident medical
assign-ticket 102
resolve-ticket 404
verify-flight A12
print-all-tickets
undo
