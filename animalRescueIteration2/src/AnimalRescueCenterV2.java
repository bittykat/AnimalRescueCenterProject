public class AnimalRescueCenterV2 {

    public static void main(String[] args) {

    }//end of main

}//end of AnimalRescueCenterV2


class Animal {

    private String name;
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

    public double getWeight() {

        return this.weight;
    }

    public double getDailyFood() {

        return this.dailyFood;

    }
    
}
