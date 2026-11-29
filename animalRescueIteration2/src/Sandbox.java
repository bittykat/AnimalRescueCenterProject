//for testing class methods outside of Project02 file
public class Sandbox {

    public static void main(String[] args) {

        //create an animal to test if the class works
        Animal testAnimal = new Animal("test", "dog", 100, 2);
        Animal testAnimal2 = new Animal("test2", "cat", 3, 1);
        Animal testAnimal3 = new Animal(null, null, 0, 0);

        testAnimal.displayAnimalAnalysis();
        testAnimal2.displayAnimalAnalysis();
    

        //create a RescueCenter to test if it works
        RescueCenter testCenter = new RescueCenter("testCenter", 2);

        //add the animals
        testCenter.addAnimal(testAnimal);
        testCenter.addAnimal(testAnimal2);
        
        //test if the error message works
        testCenter.addAnimal(testAnimal3);

        //test calculate total weekly
        System.out.println(testCenter.calculateTotalWeeklyFood());

        //test averageDailyFood
        System.out.println(testCenter.calculateAverageDailyFood());
        double avg = testCenter.calculateAverageDailyFood();

        //test display at or above average
        testCenter.displayAnimalsAtOrAboveAverageDailyFood(avg);




    }

}
