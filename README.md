# Grazioso-Salvare-Rescue-Animal-Tracker
A Java program that tracks, searches, and lists each rescue animal and updates their animal profiles.

**Project Summary**

The Grazioso Salvare Rescue Animal Tracker was created to manage, intake, and reserve search-and-rescue animals across training locations and update their individual profile pages. Building on an existing codebase (RescueAnimal.java, Dog.java, and Driver.java), I designed and implemented a new Monkey subclass and expanded the main menu system in Driver.java to support animal intake, reservation workflows, and filtering by subclass domain.

**Implementation of the Code**

To follow object-oriented programming best practices, Monkey.java inherits from the RescueAnimal parent class and encapsulates monkey-specific attributes (tail length, height, body length, and species), along with overloaded constructors, getters, and setters. In Driver.java, I implemented a validated menu loop in main() along with intakeNewDog(), intakeNewMonkey(), reserveAnimal(), and printAnimals() using ArrayList collections and Scanner input validation. This prevents duplicate animal entries, validates eligible monkey species, updates reservation statuses by animal type and country, and displays formatted lists of dogs, monkeys, and unreserved animals.

**Transferable Skills & Maintainability**

Expanding the multi-file codebase supported my understanding of core object-oriented design principles, such as inheritance, encapsulation, and working within established class specifications. I focused on clear variable names, modular methods, and user-friendly comments to ensure developers can easily read, maintain, and improve the application.
