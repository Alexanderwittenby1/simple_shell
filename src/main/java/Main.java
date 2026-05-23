import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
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
                String path = System.getenv("PATH");
                String[] splitPath = path.split(File.pathSeparator);


                if(validBuiltin){
                    System.out.println(input.substring(5) + " is a shell builtin");
                }else {
                    String command = input.substring(5);
                    boolean found = false;
                    for (String dir : splitPath) {
                        Path filePath = Path.of(dir, command);
                        if (Files.isExecutable(filePath)) {
                            System.out.println(command + " is " + filePath.toAbsolutePath());
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(command + ": not found");
                    }
                }

            } else {
                System.out.println(input + ": command not found");
            }
        }






    }
}
