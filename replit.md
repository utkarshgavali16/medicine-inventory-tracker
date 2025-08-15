# Medicine Inventory & Expiry Tracker

## Overview

A console-based Medicine Inventory & Expiry Tracker built with core Java concepts for small pharmacy management. This application helps small pharmacies track medicine stock levels, expiry dates, and manage their inventory efficiently.

## User Preferences

Preferred communication style: Simple, everyday language.

## Project Architecture

### Application Structure
- **Language**: Java 17
- **Architecture Pattern**: Object-Oriented Design with clear separation of concerns
- **User Interface**: Console-based menu-driven application
- **Build System**: Direct Java compilation with javac

### Core Components

#### Entity Classes
- **Medicine.java**: Entity class representing individual medicine items
  - Properties: name, batch number, quantity, expiry date, price, category
  - Features: Expiry checking, near-expiry warnings, formatted display
  - Implements Serializable for persistence

#### Data Management
- **Inventory.java**: Manages collection of medicines using core Java collections
  - Uses ArrayList for medicine storage
  - Uses HashMap for category-based indexing
  - Provides search, update, and filtering capabilities

#### Business Logic
- **InventoryManager.java**: Handles business operations and user interactions
  - Medicine addition, updating, deletion
  - Search functionality (by name/category)
  - Sales processing and stock management
  - Expiry monitoring and reporting

#### Data Persistence
- **FileHandler.java**: Manages data persistence using Java serialization
  - Automatic data saving/loading
  - Backup creation functionality
  - CSV export capabilities
  - Creates data directory structure

#### Application Entry Point
- **Main.java**: Console application with interactive menu system
  - Menu-driven user interface
  - Input validation and error handling
  - Graceful shutdown with data saving

### Core Java Concepts Implemented

1. **Classes and Objects**: Well-structured OOP design
2. **Collections**: ArrayList for medicine storage, HashMap for category mapping
3. **File Handling**: Serialization for data persistence, CSV export
4. **Date Handling**: LocalDate for expiry date management
5. **Exception Handling**: Comprehensive error handling throughout
6. **Encapsulation**: Private fields with getter/setter methods
7. **Inheritance**: Implements Serializable interface

### Features

#### Inventory Management
- Add new medicines with complete details
- Update medicine quantities
- Delete medicines from inventory
- Search by medicine name or category

#### Expiry Tracking
- Monitor medicines near expiry (configurable warning days)
- Identify expired medicines
- Automatic expiry status checking

#### Sales Processing
- Process medicine sales
- Automatic stock level updates
- Insufficient stock validation

#### Reporting
- Complete inventory reports
- Low stock alerts
- Expired medicine lists
- Total inventory value calculation

#### Data Persistence
- Automatic data saving on exit
- Manual save functionality
- Backup creation with timestamps
- CSV export for external use

### File Structure
```
├── data/
│   └── inventory.dat          # Serialized inventory data
├── Main.java                  # Application entry point
├── Medicine.java              # Medicine entity class
├── Inventory.java             # Collection management
├── InventoryManager.java      # Business logic
└── FileHandler.java           # Data persistence
```

### Running the Application
- Compile: `javac *.java`
- Run: `java Main`
- Requires Java 17 or higher

---

*Last updated: August 15, 2025*