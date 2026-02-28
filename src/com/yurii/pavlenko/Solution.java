package com.yurii.pavlenko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Digital diary reader demonstrating file retrieval with Java NIO.
 */
public class Solution {

    public static void main(String[] args) {
        // Define the path to the existing file
        Path notePath = Paths.get("note.txt");

        try {
            System.out.println("Reading from diary...");

            // Read all content from the file as a single String
            String content = Files.readString(notePath);

            // Output the content to the console
            System.out.println("Content: " + content);

        } catch (IOException e) {
            // Handle potential errors (e.g., file not found)
            System.out.println("Error: Could not read the file. " + e.getMessage());
        }
    }
}