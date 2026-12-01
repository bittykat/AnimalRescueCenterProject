import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: [Katherine Shoemaker]
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class Project02AnimalRescue
{
	public static void main(String[] args)
	{
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			// Add code to read the values from the file
			// Implement using lecture and Dealership Example
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();
		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

	    double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
}

//animal class, stores information about an animal in an object (name, species, weight, daily food intake)
//has methods to return animal instance information
//has methods to caluculate weight class and weekly food intake of an animal
class Animal {

    private String name;
    private String species;
    private double weight;
    private double dailyFoodAmount;

    //constructor
    public Animal(String name, String species, double weight, double dailyFoodAmount) {

        this.name = name;
        this.species = species;
        this.weight = weight;
        this.dailyFoodAmount = dailyFoodAmount;
    }

    //getters
    public String getName() {

        return this.name;
    }

    public String getSpecies() {

        return this.species;
    }

    public double getWeight() {

        return this.weight;
    }

    public double getDailyFoodAmount() {

        return this.dailyFoodAmount;
    }

    //calculates weekly food amount
    public double calculateWeeklyFood() {

        return dailyFoodAmount * 7;
    }

    //determines the weight category of an animal
    public String determineWeightCategory() {

        //code adapted from iteration 1
		
        //multi way if else to determine weight category
		if (this.weight < 20) {
			
			return "Small";
			
		}else if (this.weight >= 20 && this.weight < 50 ) {
			
			return "medium";
			
		}else if (this.weight >= 50 && this.weight < 100) {
			
			return "large";

		}else return "Xlarge";
    }

    //displays all information for an animal
    public void displayAnimalAnalysis() {

        System.out.println("Name: " + this.name);
        System.out.println("Species: " + this.species);
        System.out.println("Weight: " + this.weight + " lbs");
        System.out.println("Weight Category: " + this.determineWeightCategory());
        System.out.println("Daily Food Amount: " + this.dailyFoodAmount + " cups");
        System.out.println("Weekly Food Amount: " + this.calculateWeeklyFood() + " cups");
    }

}//end Animal

//Rescue center class
//stores Animal objects in an array
//contains methods to get information from each animal, generate a summary, and write a summary to a file using a specific format
class RescueCenter {

    private String rescueName;
    private Animal[] animals;
    private int animalCount;

    //constructor
    public RescueCenter(String rescueName, int maxAnimals) {

        this.rescueName = rescueName;
        this.animalCount = 0;
        this.animals = new Animal[maxAnimals];  
    }

    //getters
    public String getRescueName(){

        return this.rescueName;
    }

    public int getAnimalCount() {

        return this.animalCount;
    }

    //add animals to the center's array
    public void addAnimal(Animal animal) {

        //only add an animal if the rescue center has space
        if (animalCount < this.animals.length)
        {
            this.animals[this.animalCount] = animal;
            this.animalCount++;

        //else print an error message
        }else System.out.println(this.rescueName +" is full. Can't add " + animal.getName());
    }

    //calculates weekly food requirements for a rescue
    public double calculateTotalWeeklyFood() {

        double totalWeekly = 0;

        //run through this.animals, get each animal's dalyFoodAmount, and total it
        for (int i = 0; i < this.animals.length; i++)
        {
            //only add if there is an animal at the index
            if (this.animals[i] != null)
            {
                totalWeekly += this.animals[i].getDailyFoodAmount();
            }
            
        }

        //multiply by 7 and return
        return totalWeekly * 7;
    }

    //calculates the average daily food intake for a rescue
    public double calculateAverageDailyFood() {

        double avgDaily = 0;

        //run through this.animals, get each animal's dalyFoodAmount, and total it
        for (int i = 0; i < this.animals.length; i++)
        {
            //only add if there is an animal at the index
            if (this.animals[i] != null)
            {
                avgDaily += this.animals[i].getDailyFoodAmount();
            }
            
        }

        //divide by the amount of animals and return
        avgDaily =  avgDaily / (this.animalCount);
        return avgDaily;
    }

    //displays animals that eat an above average amount to the console
    public void displayAnimalsAtOrAboveAverageDailyFood(double average) {

        //announce purpose
        System.out.println("Animals at or above the average daily food amount: ");

        //step through the array
        for (int i = 0; i < this.animals.length; i++)
        {
            //if an animal eats more than the avg, print
            if (this.animals[i].getDailyFoodAmount() >= average)
            {
               System.out.println(this.animals[i].getName() + ": " + this.animals[i].getDailyFoodAmount() + " cups");
            }
            
        }
    }

    public void displayAnimalResults() {

        //display rescue center information
        System.out.println("========== Animal " + this.rescueName + " Summary ==========");
        System.out.println("\nRescue name: " + this.rescueName);
        System.out.println("Maximum number of animals: " + this.animals.length);
        System.out.println("Current number of animals: " + this.animalCount + "\n");

        //display a summary for each animal
        for (int i = 0; i < this.animals.length; i++)
        {
            this.animals[i].displayAnimalAnalysis();
            System.out.println("\n----------------------------------------\n");
            
        }

    }

    public void writeAnimalsToFile(String fileName) throws FileNotFoundException {

        //create or overwrite file
		File outputFile = new File(fileName);
		
		//create a PrintWriter object
		PrintWriter fileWriter = new PrintWriter(outputFile);

		//write the information to the file

        //RescueCenter info
		fileWriter.println("========== Animal " + this.rescueName + " Summary ==========");
        fileWriter.println("Rescue name: " + this.rescueName);
        fileWriter.println("Maximum number of animals: " + this.animals.length);
        fileWriter.println("Current number of animals: " + this.animalCount + "\n");

        //animals info
        for (int i = 0; i < this.animals.length; i++)
        {
            fileWriter.println("Name: " + this.animals[i].getName());
            fileWriter.println("Species: " + this.animals[i].getSpecies());
            fileWriter.printf("Weight: %.2f " , this.animals[i].getWeight());
            fileWriter.print(" lbs");
            fileWriter.println("\nWeight Category: " + this.animals[i].determineWeightCategory());
            fileWriter.printf("Daily Food Amount: %.2f" , this.animals[i].getDailyFoodAmount()); 
            fileWriter.print(" cups\n");
            fileWriter.printf("Weekly Food Amount: %.2f" , this.animals[i].calculateWeeklyFood());
            fileWriter.print(" cups\n");

            //weird clunky formatting if else
            if (i < this.animals.length - 1)
            {
                fileWriter.println("\n----------------------------------------\n");
            } else fileWriter.println("\n========================================\n");
        }

        //food analysis 
        double average = this.calculateAverageDailyFood();

        fileWriter.println("========== " + this.getRescueName() + " Food Analysis ==========");
        fileWriter.println("Total number of animals: " + this.animalCount);
        fileWriter.printf("Total weekly food required: %.2f" , this.calculateTotalWeeklyFood());
        fileWriter.printf("\nAverage daily food amount: %.2f " , average, " cups");

        //at or above average
        fileWriter.println("\nAnimals at or above the average daily food amount: ");
        //step through the array
        for (int i = 0; i < this.animals.length; i++)
        {
            //if an animal eats more than the avg, print
            if (this.animals[i].getDailyFoodAmount() >= average)
            {
                fileWriter.print(this.animals[i].getName());
                fileWriter.printf(": %.2f", this.animals[i].getDailyFoodAmount());
                fileWriter.println(" cups");
            }
            
        }

        //final little line thing
        fileWriter.println("========================================");


		//close the PrintWriter
		fileWriter.close();

    }
    
    

}//end RescueCenter