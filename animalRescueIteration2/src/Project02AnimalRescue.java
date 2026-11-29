public class Project02AnimalRescue {

    public static void main(String[] args) {

        //create an animal to test if the class works
        Animal testAnimal = new Animal("test", "dog", 100, 2);
        Animal testAnimal2 = new Animal("test2", "cat", 3, 1);

        testAnimal.displayAnimalAnalysis();
        testAnimal2.displayAnimalAnalysis();

        //create a RescueCenter to test if it works
        RescueCenter testCenter = new RescueCenter("testCenter", 2);

        //add the animals
        testCenter.addAnimal(testAnimal);
        testCenter.addAnimal(testAnimal2);

    }//end of main

}//end of Project02AnimalRescue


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
        System.out.println("Weight: " + this.weight);
        System.out.println("Weight Category: " + this.determineWeightCategory());
        System.out.println("Daily Food Amount: " + this.dailyFoodAmount);
        System.out.println("Weekly Food Amount: " + this.calculateWeeklyFood());
    }

}//end Animal


class RescueCenter {

    private String rescueName;
    private Animal[] animals;
    private int animalCount;

    public RescueCenter(String rescueName, int maxAnimals) {

        this.rescueName = rescueName;
        this.animalCount = 0;
        this.animals = new Animal[maxAnimals];  
    }

    public String getRescueName(){

        return this.rescueName;
    }

    public int getAnimalCount() {

        return this.animalCount;
    }

    public void addAnimal(Animal animal) {

        this.animals[this.animalCount] = animal;
        this.animalCount++;
    }

}//end RescueCenter