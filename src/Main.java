import java.util.InputMismatchException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        String name = getUserInputUntilValidString("Input your name: ");
        System.out.println("Hello world, " + name);
        int age = getUserInputUntilValidInteger("Input your age: ");
        System.out.println(age);
    }

    private static String getUserInputUntilValidString(String prompt){
        Scanner scanner = new Scanner(System.in);
        String userInput = "";
        while (userInput.isEmpty()) {
            System.out.println(prompt);
            userInput = scanner.nextLine();
        }
        return userInput;
    }

    private static Integer getUserInputUntilValidInteger(String prompt){
        Scanner scanner = new Scanner(System.in);
        int userInput = -1;
        while (userInput == -1) {
            System.out.println(prompt);
            try{
                userInput = scanner.nextInt();
            } catch (InputMismatchException e) {

            }

        }
        return userInput;
    }

}