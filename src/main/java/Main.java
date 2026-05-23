import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        boolean isRunning = true;
        Scanner scanner = new Scanner(System.in);

        while (isRunning){
            System.out.print("$ ");
            String input = scanner.nextLine();

            if (input.equals("exit")) {
                isRunning = false;
            } else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            } else {
                System.out.println(input + ": command not found");
            }
        }






    }
}
