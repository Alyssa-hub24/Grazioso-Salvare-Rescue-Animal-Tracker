package grazioso;

import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    // Instance variables (if needed)
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();

    public static void main(String[] args) {


        initializeDogList();
        initializeMonkeyList();

        // Add a loop that displays the menu, accepts the users input
        // and takes the appropriate action.
        Scanner scnr = new Scanner(System.in);
        String menuChoice = "";

	// For the project submission you must also include input validation
        // and appropriate feedback to the user.
        // Hint: create a Scanner and pass it to the necessary
        // methods 
	// Hint: Menu options 4, 5, and 6 should all connect to the printAnimals() method.

        // While loop forces the terminal menu to continuously display until
        // the exit variable "q" has been selected
        while (!menuChoice.equalsIgnoreCase("q")) {
            displayMenu();
            menuChoice = scnr.nextLine().trim(); // .trim() was added to ensure no trailing spaces are included
            switch (menuChoice) {
                case "1":
                    intakeNewDog(scnr);
                    break;
                case "2":
                    intakeNewMonkey(scnr);
                    break;
                case "3":
                    reserveAnimal(scnr);
                    break;
                case "4":
                    printAnimals("dog");
                    break;
                case "5":
                    printAnimals("monkey");
                    break;
                case "6":
                    printAnimals("available");
                    break;
                case "q":
                    System.out.println("Exiting application. Have a nice day!");
                    break;
                default:
                    System.out.println("Invalid option. Please enter again.");
                    break;
            }
        }

    }

    // This method prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }

    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {
        Monkey monkey1 = new Monkey("Steve", "Monkey", "male", "6", "11.6", "10-04-2025", "United States", "In progress", false, "United States", "Squirrel monkey", "5.7", "12.5", "16.8");
        monkeyList.add(monkey1);

    }


    // Complete the intakeNewDog method
    // The input validation to check that the dog is not already in the list
    // is done for you
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine();
        for(Dog dog: dogList) {
            if(dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; //returns to menu
            }
        }

        // Add the code to instantiate a new dog and add it to the appropriate list
        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine();

        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine();

        System.out.println("What is the dog's age?");
        String age = scanner.nextLine();

        System.out.println("How much does the dog weight?");
        String weight = scanner.nextLine();

        System.out.println("What is the dog's acquisition date? (Please type as: MM-DD-YYYY)");
        String acquisitionDate = scanner.nextLine();

        System.out.println("What is the dog's acquisition country?");
        String acquisitionCountry = scanner.nextLine();

        System.out.println("What is the dog's training status?");
        String trainingStatus = scanner.nextLine();

        System.out.println("What is the dog's reserved status? (true/false)?");
        boolean reserved = scanner.nextBoolean();
        scanner.nextLine();

        System.out.println("What is the dog's in-service country?");
        String inServiceCountry = scanner.nextLine();

        // Dog object constructor
        Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate, 
                            acquisitionCountry, trainingStatus, reserved, inServiceCountry);
        
        dogList.add(newDog);
        System.out.println("\nDog has been successfully added to the system.\n");

    }


        // Complete intakeNewMonkey
	//Instantiate and add the new monkey to the appropriate list
        // For the project submission you must also validate the input
	// to make sure the monkey doesn't already exist and the species type is allowed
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

            // Tests and prompts for species type
            System.out.println("What is the monkey's species?");
            String species = scanner.nextLine();
            if (!(species.equalsIgnoreCase("Capuchin") ||
                species.equalsIgnoreCase("Guenon") ||
                species.equalsIgnoreCase("Macaque") ||
                species.equalsIgnoreCase("Marmoset") ||
                species.equalsIgnoreCase("Squirrel monkey") ||
                species.equalsIgnoreCase("Tamarin"))) {
                System.out.println("Error: This is not a species allowed.");
                return;
            }

            // Remaining Attributes for monkeyList
            System.out.println("What is the monkey's gender?");
            String gender = scanner.nextLine();

            System.out.println("What is the monkey's age?");
            String age = scanner.nextLine();

            System.out.println("What is the monkey's weight?");
            String weight = scanner.nextLine();

            System.out.println("What is the monkey's height?");
            String height = scanner.nextLine();

            System.out.println("What is the tail length of the monkey?");
            String tailLength = scanner.nextLine();

            System.out.println("What is the length of the monkey's body?");
            String bodyLength = scanner.nextLine();

            System.out.println("What is the monkey's acquisition date? (Please enter in: MM-DD-YYYY)");
            String acquisitionDate = scanner.nextLine();

            System.out.println("What is the monkey's acquisition country?");
            String acquisitionCountry = scanner.nextLine();

            System.out.println("What is the monkey's training status?");
            String trainingStatus = scanner.nextLine();

            System.out.print("Is the monkey reserved? (true/false)");
            boolean reserved = scanner.nextBoolean();
            scanner.nextLine();

            System.out.println("What is the monkey's in-service country?");
            String inServiceCountry = scanner.nextLine();

            // Constructor for monkeyList
            Monkey newMonkey = new Monkey(name, "Monkey", gender, age, weight, 
            					acquisitionDate, acquisitionCountry, trainingStatus, reserved, 
            					inServiceCountry, species, tailLength, height, bodyLength);
            
            monkeyList.add(newMonkey);

            System.out.println("\nNew monkey was added to the system successfully.\n");

        }

        // Complete reserveAnimal
        // You will need to find the animal by animal type and in service country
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

            // If type is monkey: then set Reserved to true and output a success message
            else if (animalType.equalsIgnoreCase("monkey")) {
                for (Monkey monkey : monkeyList) {
                    if (monkey.getInServiceCountry().equalsIgnoreCase(country) &&
                    monkey.getTrainingStatus().equalsIgnoreCase("in service") &&
                    !monkey.getReserved()) {

                        monkey.setReserved(true);
                        System.out.println(monkey.getName() + " has been succcessfully reserved.");
                        return;    
                        }
                    }
                }

            // If entered value was not a dog or monkey variable output a error message
            else {
                System.out.println("Entered a invalid animal type.");
                return;
            }
            // Outputs a error message if the country does not supply that animal type
            System.out.println("There is no in-service animal types in" + country + " .");

        }

        // Complete printAnimals
        // Include the animal name, status, acquisition country and if the animal is reserved.
	// Remember that this method connects to three different menu items.
        // The printAnimals() method has three different outputs
        // based on the listType parameter
        // dog - prints the list of dogs
        // monkey - prints the list of monkeys
        // available - prints a combined list of all animals that are
        // fully trained ("in service") but not reserved 
	// Remember that you only have to fully implement ONE of these lists. 
	// The other lists can have a print statement saying "This option needs to be implemented".
	// To score "exemplary" you must correctly implement the "available" list.
        public static void printAnimals(String listType) {

            // Loop for available list
            if (listType.equalsIgnoreCase("available")) {
                System.out.println("\n--- AVAILABLE ANIMALS (that are in-service but not reserved) ---\n");

                // For loop for dog that includes: name, status, country, reserved
                for (Dog dog : dogList) {
                    if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
                     System.out.println("(Dog) Name: " + dog.getName() + "| Status: " + dog.getTrainingStatus() +
                     " | Country: " + dog.getAcquisitionLocation() + " | Reserved: " + dog.getReserved());   
                    }
                }

                // For loop for monkey that includes: name, status, country, reserved
                for (Monkey monkey : monkeyList) {
                    if (monkey.getTrainingStatus().equalsIgnoreCase("in service") && !monkey.getReserved()) {
                        System.out.println("(Monkey) Name: " + monkey.getName() + " | Status: " + monkey.getTrainingStatus() +
                        " | Country: " + monkey.getAcquisitionLocation() + " | Reserved: " + monkey.getReserved());
                    }
                }
            }

            else if (listType.equalsIgnoreCase("dog")) {
            	System.out.println("\n--- ALL DOGS IN THE SYSTEM ---\n");
            	for (Dog dog : dogList) {
            		System.out.println("(Dog) Name: " + dog.getName() + "| Status: " + dog.getTrainingStatus() +
                            " | Country: " + dog.getAcquisitionLocation() + " | Reserved: " + dog.getReserved());
            	}
                
            }

            else if (listType.equalsIgnoreCase("monkey")) {
                System.out.println("\n--- ALL MONKEYS IN THE SYSTEM ---\n");
                for (Monkey monkey : monkeyList) {
                	System.out.println("(Monkey) Name: " + monkey.getName() + " | Status: " + monkey.getTrainingStatus() +
                            " | Country: " + monkey.getAcquisitionLocation() + " | Reserved: " + monkey.getReserved());
                }
            }
        }
}

