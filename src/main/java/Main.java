import java.io.File;
import java.io.IOException;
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
                String command = input.substring(5);
                if (builtins.contains(command)) {
                    System.out.println(command + " is a shell builtin");
                } else {
                    Path found = findInPath(command);
                    if (found != null) {
                        System.out.println(command + " is " + found.toAbsolutePath());
                    } else {
                        System.out.println(command + ": not found");
                    }
                }

            } else {
                String[] parts = input.split(" ", 2);
                Path exe = findInPath(parts[0]);

                if (exe != null){
                    List<String> myArgs = new ArrayList<>();
                    myArgs.add(exe.toString());
                    if (parts.length > 1){
                        myArgs.add(parts[1]);
                        try{
                            ProcessBuilder pb = new ProcessBuilder(myArgs);
                            pb.inheritIO();
                            Process process = pb.start();
                            process.waitFor();

                        } catch (IOException | InterruptedException e){
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println(input + ": command not found");
                    }
                }
            }
        }


    }

    private static Path findInPath(String command) {
        String path = System.getenv("PATH");
        if (path == null) return null;
        for (String dir : path.split(File.pathSeparator)) {
            Path file = Path.of(dir, command);
            if (Files.isExecutable(file)) {
                return file;
            }
        }
        return null;
    }

    private static void executeProgram(List<String> arg) throws Exception{

    }


}
