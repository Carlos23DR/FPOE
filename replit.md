# Overview

QuickType is a JavaFX-based typing game application built with Maven. The project follows a Model-View-Controller (MVC) architecture pattern and implements a modular design using Java modules. The application features a welcome screen that navigates to the main game interface, providing users with an interactive typing experience.

# User Preferences

Preferred communication style: Simple, everyday language.

# System Architecture

## Project Structure
The application follows a standard Maven project structure with JavaFX integration:
- **Module System**: Uses Java 9+ module system with `module-info.java` for dependency management
- **MVC Pattern**: Separates concerns into distinct model, view, and controller packages
- **Package Organization**: Base package `org.example.quicktype` with specialized sub-packages

## Frontend Architecture
- **JavaFX Framework**: Primary UI framework for desktop application development
- **FXML Integration**: Uses FXML files for declarative UI design with controller binding
- **Stage Management**: Implements custom stage classes (WelcomeStage) with singleton pattern
- **Navigation System**: Screen-to-screen navigation between welcome and main game interfaces

## Core Components
- **MainApp**: Entry point extending JavaFX Application class
- **WelcomeStage**: Singleton-based welcome screen implementation
- **Controller Package**: Houses UI controllers for FXML binding
- **Model Package**: Contains business logic with sub-packages for players and alerts
- **View Package**: Manages UI components and stage definitions

## Design Patterns
- **Singleton Pattern**: Used for stage management (WelcomeStage.getInstance())
- **MVC Pattern**: Clear separation between data (model), presentation (view), and logic (controller)
- **Module Pattern**: Java module system for encapsulation and dependency management

## Documentation Standards
- **Javadoc Integration**: All classes and interfaces include basic Javadoc with @author and @version tags
- **Code Documentation**: Consistent documentation approach across the codebase

# External Dependencies

## JavaFX Modules
- **javafx.controls**: UI controls and components
- **javafx.fxml**: FXML loading and binding capabilities
- **javafx.graphics**: Core graphics, Stage, and Scene management

## Build System
- **Maven**: Project build and dependency management tool
- **Java Module System**: Modern Java modularization for better encapsulation

## Development Tools
- **JavaFX Scene Builder**: Likely used for FXML file creation and editing
- **IDE Integration**: Standard Java IDE support for Maven and JavaFX development