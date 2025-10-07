package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean display = true;

        while (display) {
            System.out.printf("%nEnter the name of the story you would like to read %n " +
                    "Option - 1 Goldilocks %n " +
                    "Option - 2 Hansel and Gretel %n " +
                    "Option - 3 Mary had a little lamb %n" +
                    "Option 4 - ENTER EXIT TO CLOSE PROGRAM%n");
            String option = scanner.nextLine();


            switch (option.toLowerCase().trim().replaceAll("\\s", "")) {
                case "goldilocks":
                    try {
                        FileReader fileReader = new FileReader("src/main/resources/goldilocks.txt");
                        BufferedReader bufReader = new BufferedReader(fileReader);
                        String input;
                        int lineNumber = 1;
                        while ((input = bufReader.readLine()) != null) {
                            System.out.println(lineNumber + " " + input);
                            lineNumber++;


                        }
                        bufReader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    break;
                case "hanselandgretel":
                    try {
                        FileReader fileReader = new FileReader("src/main/resources/hansel_and_gretel.txt");
                        BufferedReader bufReader = new BufferedReader(fileReader);
                        String input;

                        int lineNumber = 1;
                        while ((input = bufReader.readLine()) != null) {
                            System.out.println(lineNumber + " " + input);
                            lineNumber++;
                        }
                        bufReader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                case "maryhadalittlelamb":

                    try {
                        FileReader fileReader = new FileReader("src/main/resources/mary_had_a_little_lamb.txt");
                        BufferedReader bufReader = new BufferedReader(fileReader);
                        String input;

                        int lineNumber = 1;
                        while ((input = bufReader.readLine()) != null) {
                            System.out.println(lineNumber + " " + input);
                            lineNumber++;

                        }
                        bufReader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                case "exit":
                    display = false;
                    break;
                default:
                    System.out.println("Please verify the spelling");

                    break;
            }


        }


    }
}
