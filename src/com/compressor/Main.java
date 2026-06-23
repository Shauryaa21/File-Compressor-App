package com.compressor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=============================");
        System.out.println("   Java File Compressor App  ");
        System.out.println("=============================");
        boolean running = true;
        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. GZIP Compress a file");
            System.out.println("2. GZIP Decompress a file");
            System.out.println("3. ZIP Compress a file");
            System.out.println("4. ZIP Decompress a file");
            System.out.println("5. Exit");
            System.out.print("\nEnter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1: {
                        System.out.print("Enter source file path: ");
                        String src = scanner.nextLine();
                        System.out.print("Enter output .gz file path: ");
                        String dest = scanner.nextLine();
                        if (FileUtils.fileExists(src)) { GzipCompressor.compress(src, dest); } else { System.out.println("ERROR: Source file not found!"); }
                        break;
                    }
                    case 2: {
                        System.out.print("Enter .gz file path: ");
                        String src = scanner.nextLine();
                        System.out.print("Enter output file path: ");
                        String dest = scanner.nextLine();
                        if (FileUtils.fileExists(src)) { GzipCompressor.decompress(src, dest); } else { System.out.println("ERROR: Source file not found!"); }
                        break;
                    }
                    case 3: {
                        System.out.print("Enter source file path: ");
                        String src = scanner.nextLine();
                        System.out.print("Enter output .zip file path: ");
                        String dest = scanner.nextLine();
                        if (FileUtils.fileExists(src)) { ZipCompressor.compress(src, dest); } else { System.out.println("ERROR: Source file not found!"); }
                        break;
                    }
                    case 4: {
                        System.out.print("Enter .zip file path: ");
                        String src = scanner.nextLine();
                        System.out.print("Enter output folder path: ");
                        String dest = scanner.nextLine();
                        if (FileUtils.fileExists(src)) { ZipCompressor.decompress(src, dest); } else { System.out.println("ERROR: ZIP file not found!"); }
                        break;
                    }
                    case 5: {
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                    }
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
