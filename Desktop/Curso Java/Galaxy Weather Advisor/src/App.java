import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello, Welcome to the Galaxy Weather Advisor");
        System.out.println("Please enter the planet you are on (Earth, Mars, Venus, Jupiter): ");
        
        //TRIM - Tira os espaços entre caracteres;
        String planet = scanner.nextLine().trim().toLowerCase();

        System.out.println("What's the current temperature in this Planet?");
        double temparature = scanner.nextDouble();
        System.out.println(temparature);
        
        String advice = "";

        if (planet.equals("earth")) {
            if (temparature < 0) advice = "It's freezing on Earth! Wear a heavy coat.";    
            else if (temparature < 15) advice =  "It's quite chilly on Earth. Wear a jacket.";
            else if (temparature < 25) advice =  "The weather on Earth is pleasant. A light sweater should be enough.";
            else advice =  "It's warm on Earth. Wear something light!";    

        } else if (planet.equals("mars")) {
            if (temparature < -60) advice = "It's extremely cold on Mars! Wear a space suit with thermal insulation.";    
            else if (temparature < 0) advice =  "It's very cold on Mars. Wear a thermal suit.";
            else advice =  "It's unusually warm on Mars. Enjoy the rare warmth!";
        
        } else if (planet.equals("venus")) {
            if (temparature < 400) advice = "It's incredibly hot on Venus! Stay indoors with air conditioning.";    
            else advice =  "It's scorching hot on Venus. Avoid going outside!";

        } else if (planet.equals("jupiter")) {
            if (temparature < -100) advice = "It's freezing on Jupiter! Stay in your heated space module."; 
            else if (temparature < -50) advice =  "It's very cold on Jupiter. Wear a thermal space suit.";  
            else advice =  "It's surprisingly warm on Jupiter. Enjoy the pleasant temperature!";
        } else {
            advice = "Unknown planet! Please enter a valid planet name.";
        } 

        System.out.println("You are in " + planet + "and the temperature is: " + temparature + " degrees, " + advice);
        
        scanner.close();

    }
}
