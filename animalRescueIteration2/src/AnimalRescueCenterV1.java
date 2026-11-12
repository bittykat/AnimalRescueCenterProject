import java.util.Scanner;

public class AnimalRescueCenterV1 {

    public static void main(String[] args) {

		//example change

		//create a scanner object
		Scanner input = new Scanner(System.in);

        //introduce the program
        programInfo();

		//user enters number of animals and verify that it is a valid entry
		final int ANIMAL_TOTAL = (int) checkValidEntry("number of animals", input);

		//create the appropriately sized arrays to store animal information
		String[] animalNames = new String[ANIMAL_TOTAL];
		double[] animalWeights = new double[ANIMAL_TOTAL];
		double[] dailyFood = new double[ANIMAL_TOTAL];

		//user enters information for each animal
		setAnimalInfo(animalNames, animalWeights, dailyFood, input);

		//program calculates weekly food need and prints it to the console
		final double TOTAL_WEEKLY_FOOD = getTotalWeekly(dailyFood);
		//specify to 2 decimal places
		System.out.printf("Total weekly food: %.2f", TOTAL_WEEKLY_FOOD, "\n");

		//program calculates average daily food
		final double AVERAGE_DAILY = getFoodAverage(dailyFood);

		//print print animals above average
		aboveAverage(animalNames, dailyFood, AVERAGE_DAILY);

		//close the scanner
		input.close();

    }//end main



	//US-1, static void method that prints the program summary when called
	public static void programInfo ()
	{
		System.out.print("**************************************\n" + //
						"Animal Rescue Center Analysis\n" + //
						"**************************************\n" + //
						"The rescue employee enters the number of animals currently in the rescue.\n" + //
						"For each animal, the employee enters:\n" + //
						"name\n" + //
						"weight in pounds\n" + //
						"daily food amount in cups\n" + //
						"The program analyzes the animal information to:\n" + //
						"calculate each animal's weekly food amount\n" + //
						"categorize each animal by weight:\n" + //
						"Small: less than 20 lbs\n" + //
						"Medium: 20 to less than 50 lbs\n" + //
						"Large: 50 to less than 100 lbs\n" + //
						"Extra Large: 100 lbs or greater\n" + //
						"\n" + //
						"");

	}//end programInfo



	//US-2, static method that prompts a user to enter a number followed by a description 
	//verifies if the user entry is a number in double greater than 0
	//promts user to enter information until the entererd number is >0, then returns the number
	public static double checkValidEntry (String description, Scanner scannerObject)
	{
		boolean valid = false;
		double validOutput = 0;

		while (!valid)
		{
			//user makes an entry
			System.out.print("Enter " + description + ": ");
			validOutput = scannerObject.nextDouble();

			//check if it is valid
			//end the loop if it is, try again if not
			if (validOutput > 0)
			{
			valid = true;
			}else System.out.println("Error, " + description + " must be > 0");

		}
		
		return validOutput;

	}//end getValidEntry



	//US-3, static method to fill the arrays with the required information
	public static void setAnimalInfo (String[] names, double[] weights, double[] food, Scanner currentScanner)
	{
		//check how long the arrays are
		int total = names.length;

		//fill the arrays
		for (int i = 0; i < total; i++)
		{
			//specify animal number
			System.out.println("Enter data for animal " + (i + 1) + "\n");

			//user enters name
			System.out.print("Enter animal name: ");
			names[i] = currentScanner.next();

			//use getValidEntry to verify user inputs valid information for weight and food
			weights[i]= checkValidEntry("animal weight in lbs", currentScanner);
			food[i]= checkValidEntry("cups of food per day", currentScanner);

			//generate a summary for the animal's data
			animalSummary(names[i], weights[i], food[i]);
		}

	}//end getAnimalInfo



	//US-4, method that calculates the weekly food given the daily amount 
	public static double getWeeklyFood (double foodPerDay)
	{
		double foodPerWeek = foodPerDay * 7;
		return foodPerWeek;

	}//end getWeeklyFood



	//US-5, weight class method that sorts animals into a category based on weight. 
	public static String weightClass (double weight) 
	{
		String weightCategory;
		
		if (weight < 20) {
			
			weightCategory = "Small";
			
		}else if (weight >= 20 && weight < 50 ) {
			
			weightCategory = "medium";
			
		}else if (weight >= 50 && weight < 100) {
			
			weightCategory = "large";

		}else weightCategory = "Xlarge";
		
		return weightCategory;
		
	}//end weight class



	//US-6, animal summary method
	public static void animalSummary (String animalName, double animalWeight, double animalFood )
	{
		System.out.println("\nName: " + animalName);
		System.out.println("Weight: " + animalWeight);
		System.out.println("Weight category: " + weightClass(animalWeight));
		System.out.println("Food per day: " + animalFood);
		System.out.println("Food per week: " + (getWeeklyFood(animalFood)) + "\n");
		
	}//end animalSummary



	//US-7, method that calculates the total weekly food needed for all the animals
	public static double getTotalWeekly (double[] food)
	{
		double totalFood = 0;

		//add each value to totalFood to get the total daily food
		for (int i = 0; i < food.length; i++)
		{
			totalFood += getWeeklyFood(food[i]);
		}
		
		return totalFood;

	}//end getTotalWeekly



	//US-8, method that takes the average of the daily food amounts for all animals
	public static double getFoodAverage (double[] food)
	{
		double foodAverage = 0;

		for (int i = 0; i < food.length; i++)
		{
			foodAverage += food[i];
		}

		foodAverage = foodAverage / food.length;

		return foodAverage;

	}//end getFoodAverage



	//US-9, method that finds and prints animals above average
	public static void aboveAverage (String[] names, double[] food, double dailyAverage)
	{
		System.out.printf("\nAverage daily food amount: %.2f" , dailyAverage);
		System.out.println("\n\nAnimals at or above average daily food amount:\n");
		for (int i = 0; i < names.length; i++)
		{
			if (food[i] >= dailyAverage)
			{
				System.out.print(names[i] + ": ");
				System.out.printf("%.2f", (food[i]));
				System.out.print( " cups\n");
			}
		}

	}//end aboveAverage



}//end class
