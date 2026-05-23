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

        String currentDir = System.getProperty("user.dir");
        String homeDir = System.getenv("HOME");
        boolean isRunning = true;
        Scanner scanner = new Scanner(System.in);
        HashSet<String> builtins = new HashSet<>();
        builtins.add("echo");
        builtins.add("exit");
        builtins.add("type");
        builtins.add("pwd");
        builtins.add("cd");
        System.out.println("test");

        while (isRunning){
            System.out.print("$ ");
            String input = scanner.nextLine();

            if (input.equals("exit")) {
                isRunning = false;
            } else if (input.startsWith("echo ")) {
                String[] echoArgs = parseArguments(input.substring(5));
                System.out.println(String.join(" ", echoArgs));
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

            } else if (input.equals("pwd")) {
                System.out.println(currentDir);
            } else if (input.equals("cd") || input.equals("cd ~")) {
                currentDir = homeDir;
            } else if (input.startsWith("cd ")) {
                String dir = input.substring(3);
                if (dir.startsWith("~")) {

                    dir = homeDir + dir.substring(1);
                }

                Path target = Path.of(currentDir).resolve(dir).normalize();
                if (Files.isDirectory(target)) {
                    currentDir = target.toString();
                } else {
                    System.out.println("cd: " + dir + ": No such file or directory");
                }

            } else {
                String[] parts = parseArguments(input);
                Path exe = findInPath(parts[0]);

                if (exe != null){
                    List<String> myArgs = new ArrayList<>();
                    myArgs.add(parts[0]);
                    for (int i = 1; i < parts.length; i++){
                        myArgs.add(parts[i]);
                    }
                    try {
                        ProcessBuilder pb = new ProcessBuilder(myArgs);
                        pb.inheritIO();
                        Process process = pb.start();
                        process.waitFor();
                    } catch (IOException | InterruptedException e) {
                        System.out.println(e.getMessage());
                    }

                } else {
                    System.out.println(parts[0] + ": command not found");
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

    private static String[] parseArguments(String input){
        List<String> args = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inSingleQuote = false;
        boolean inDoubleQuote = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);


            if (c == '\'' && !inDoubleQuote) {
                inSingleQuote = !inSingleQuote;
            } else if (c == '"' && !inSingleQuote) {
                inDoubleQuote = !inDoubleQuote;
            } else if (c == ' ' && !inSingleQuote && !inDoubleQuote) {
                if (current.length() > 0) {
                    args.add(current.toString());
                    current = new StringBuilder();
                }
            } else {
                current.append(c);
            }
        }

        if (current.length() > 0) {
            args.add(current.toString());
        }

        return args.toArray(new String[0]);
    }
}
