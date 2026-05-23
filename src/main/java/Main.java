import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        boolean isRunning = true;
        Scanner scanner = new Scanner(System.in);
        HashSet<String> builtins = new HashSet<>();
        builtins.add("echo");
        builtins.add("exit");
        builtins.add("type");


        while (isRunning){
            System.out.print("$ ");
            String input = scanner.nextLine();

            if (input.equals("exit")) {
                isRunning = false;
            } else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));

            } else if (input.startsWith("type ")) {
                boolean validBuiltin = builtins.contains(input.substring(5));

                if(validBuiltin){
                    System.out.println(input.substring(5) + " is a shell builtin");
                }else {
                    System.out.println(input.substring(5) + ": not found");
                }

            } else {
                System.out.println(input + ": command not found");
            }
        }






    }
}
