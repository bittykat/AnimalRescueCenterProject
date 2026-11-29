public class AnimalRescueCenterV2 {

    public static void main(String[] args) {

        //create an animal to test if the class works
        Animal testAnimal = new Animal("test", "dog", 100, 2);

        //test that constructor works
        System.out.println("\ntestAnimal data:" + "\n\nName: " + testAnimal.getName() + "\nSpecies: " + testAnimal.getSpecies() + "\nWeight: " + testAnimal.getWeight() + "\nDaily food: " + testAnimal.getDailyFoodAmount());

        //test getWeeklyFood
        System.out.println("Weekly food: " + testAnimal.calculateWeeklyFood());

        //test determineWeightCategory
        System.out.println("Weight Category: " + testAnimal.determineWeightCategory());

        //line break for readability
        System.out.println();
        
    }//end of main

}//end of AnimalRescueCenterV2


class Animal {

    private String name;
    private String species;
    private double weight;
    private double dailyFoodAmount;

    public Animal(String name, String species, double weight, double dailyFoodAmount) {

        this.name = name;
        this.species = species;
        this.weight = weight;
        this.dailyFoodAmount = dailyFoodAmount;
    }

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

    public double calculateWeeklyFood() {

        return dailyFoodAmount * 7;
    }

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

}//end animal
