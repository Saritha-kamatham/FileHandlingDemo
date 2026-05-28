package com.internship.task;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Demonstration of File Handling using FileWriter and FileReader

public class FileHandlingDemo {

    public static void main(String[] args) {

        // File name
        String fileName = "student.txt";

        // Writing data into file
        try {

            FileWriter writer = new FileWriter(fileName);

            writer.write("Student ID : 101\n");
            writer.write("Student Name : Saritha\n");
            writer.write("Course : Java Programming\n");

            writer.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {

            System.out.println("Error while writing file");
        }

        // Reading data from file
        try {

            FileReader reader = new FileReader(fileName);

            int character;

            System.out.println("\nReading File Data:\n");

            while ((character = reader.read()) != -1) {

                System.out.print((char) character);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error while reading file");
        }
    }
}