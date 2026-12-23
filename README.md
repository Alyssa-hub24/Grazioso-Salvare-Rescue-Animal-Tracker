# Grazioso-Salvare-Rescue-Animal-Tracker
A Java program that tracks, searches, and lists each rescue animal and updates their animal profiles.

- **[View Main Application & Workflow Logic (`Driver.java`)](./Driver.java)**
- **[View Monkey Subclass & Attributes (`Monkey.java`)](./Monkey.java)**
- **[View Dog Subclass (`Dog.java`)](./Dog.java)**
- **[View Base RescueAnimal Class (`RescueAnimal.java`)](./RescueAnimal.java)**

**Project Summary**

The Grazioso Salvare Rescue Animal Tracker was created to manage, intake, and reserve search-and-rescue animals across training locations and update their individual profile pages. Building on an existing codebase (RescueAnimal.java, Dog.java, and Driver.java), I designed and implemented a new Monkey subclass and expanded the main menu system in Driver.java to support animal intake, reservation workflows, and filtering by subclass domain.

**Implementation of the Code**

To follow object-oriented programming best practices, Monkey.java inherits from the RescueAnimal parent class and encapsulates monkey-specific attributes (tail length, height, body length, and species), along with overloaded constructors, getters, and setters. In Driver.java, I implemented a validated menu loop in main() along with intakeNewDog(), intakeNewMonkey(), reserveAnimal(), and printAnimals() using ArrayList collections and Scanner input validation. This prevents duplicate animal entries, validates eligible monkey species, updates reservation statuses by animal type and country, and displays formatted lists of dogs, monkeys, and unreserved animals.

**Transferable Skills & Maintainability**

Expanding the multi-file codebase supported my understanding of core object-oriented design principles, such as inheritance, encapsulation, and working within established class specifications. I focused on clear variable names, modular methods, and user-friendly comments to ensure developers can easily read, maintain, and improve the application.

**Main Java Code Used for Business Rule Application & Workflow Validation**

- Species Eligibility & Duplicate Intake Forms (intakeNewMonkey):

```sql
       public static void intakeNewMonkey(Scanner scanner) {
            // Prompts monkey name
            System.out.println("What is the monkey's name?");
            String name = scanner.nextLine();

            // Tests if name in monkeyList already exists
            for(Monkey monkey : monkeyList) {
                if(monkey.getName().equalsIgnoreCase(name)) {
                    System.out.println("\nThis monkey is already in the system. Try another name\n");
                    return;
                }
            }
```

- Availability & Location Based Reservation System (reserveAnimal):

```sql
        public static void reserveAnimal(Scanner scanner) {
            // Prompts for animal type and in-service status
            System.out.println("Enter the animal type (dog or monkey): ");
            String animalType = scanner.nextLine().trim();

            System.out.println("Enter the in-service country of animal: ");
            String country = scanner.nextLine().trim();

            // If type is dog: then set Reserved to true and output a success message
            if (animalType.equalsIgnoreCase("dog")) {
                for (Dog dog : dogList) {
                    if (dog.getInServiceCountry().equalsIgnoreCase(country) && 
                    dog.getTrainingStatus().equalsIgnoreCase("in service") && 
                    !dog.getReserved()) {
                        dog.setReserved(true);
                        System.out.println(dog.getName() + " has been successfully reserved.");
                        return;
                    }
                }
            }
```
