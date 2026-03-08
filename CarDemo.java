import  java.util.Scanner;

public class CarDemo {
    static Scanner scan = new Scanner(System.in);
    /**
     * @param input
     */
    public static void purchase(String input){

        if(input.equalsIgnoreCase("Yes")){
            System.out.println("What is your favourite color between Red, Blue and Yellow ? ");
            String value = scan.next();
            String ans;
            
            if(value.equalsIgnoreCase("Red")) {
            	System.out.println("Great we have it in stock, would you like to see it Yes or No ?");
            	ans = scan.next();
            	
            	if(ans.equals("Yes")) {
            		System.out.println("Great will visit.");
            	}
            	else {
            		System.out.println("No worries, will check something else.");
            	}
            	
            }
            else if(value.equalsIgnoreCase("Blue")) {
            	System.out.println("Sorry our stock completed, it will arrive in next week. Is that fine ? ");
            	ans = scan.next();
            	
            	if(ans.equals("Yes")) {
            		System.out.println("Ok will arrange it soon for you.");
            	}
            	else {
            		System.out.println("No worries, will check something else.");
            	}
            }
            else if (value.equalsIgnoreCase("Yellow")){
            	System.out.println("Great we have in near by show room, would you like to see it Yes or No ?");
            	ans = scan.next();
            	
            	if(ans.equals("Yes")) {
            		System.out.println("Great will visit to the near by showroom.");
            	}
            	else {
            		System.out.println("No worries, will check something else.");
            	}
            }
            else {
            	System.out.println("We dont have it in stock.");
            }
        }
        else{
            System.out.println("Great, Have a good day..");
        }
    }
    public static void main(String args[]){

        System.out.println("Do you want a car Yes or No ? ");
        String value = scan.next();
        purchase(value);

    }
}
