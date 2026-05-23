import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        boolean isRunning = true;
        Scanner scanner = new Scanner(System.in);

        while (isRunning){
            System.out.print("$ ");
            String input = scanner.nextLine();
            if(input.equals("exit")){
                isRunning = false;
            }else {
                System.out.println(input + ": command not found");
            }

        }



    }
}
