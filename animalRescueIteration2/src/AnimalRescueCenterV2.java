public class AnimalRescueCenterV2 {

    public static void main(String[] args) {

        //create an animal to test if the class works
        Animal testAnimal = new Animal("test", 1, 2);

        //print to verify data
        System.out.println("testAnimal data:" + "\nName: " + testAnimal.getName() + "\nWeight: " + testAnimal.getWeight() + "\nDaily food: " + testAnimal.getDailyFood());

    }//end of main

}//end of AnimalRescueCenterV2


class Animal {

    private String name;
    private String species;
    private double weight;
    private double dailyFood;

    public Animal(String name, double weight, double dailyFood) {

        this.name = name;
        this.weight = weight;
        this.dailyFood = dailyFood;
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

    public double getDailyFood() {

        return this.dailyFood;
    }

}//end animal
