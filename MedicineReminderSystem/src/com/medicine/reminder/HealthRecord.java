package com.medicine.reminder;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.File;

public class HealthRecord {

    // Patient details
    private String patientName;
    private int age;
    private String bloodGroup;
    private String medicalHistory;
    private String allergies;

    // Constructor
    public HealthRecord(String patientName, int age,
            String bloodGroup, String medicalHistory,
            String allergies) {

        this.patientName = patientName;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
    }

    // Display health record
    public void displayRecord() {

        System.out.println("\n===== HEALTH RECORD =====");

        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("Allergies: " + allergies);
    }

    // Save health record
    public void saveRecord() {

        try {

            FileWriter writer =
                    new FileWriter("health_records.txt", true);

            writer.write("Patient Name: " + patientName + "\n");
            writer.write("Age: " + age + "\n");
            writer.write("Blood Group: " + bloodGroup + "\n");
            writer.write("Medical History: " + medicalHistory + "\n");
            writer.write("Allergies: " + allergies + "\n");
            writer.write("-----------------------------\n");

            writer.close();
            
            System.out.println("File location: " +new File("health_records.txt").getAbsolutePath());
            System.out.println(
                    "Health record saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving health record.");
        }
    }

    // View saved health records
    public static void viewSavedRecords() {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("health_records.txt"));

            String line;

            System.out.println(
                    "\n===== SAVED HEALTH RECORDS =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("No health records found.");
        }
    }

    // Delete all saved health records
    public static void deleteAllRecords() {

        File file = new File("health_records.txt");

        if (file.exists()) {

            if (file.delete()) {

                System.out.println(
                        "Health records deleted successfully!");

            } else {

                System.out.println(
                        "Unable to delete health records.");
            }

        } else {

            System.out.println("No health records found.");
        }
    }
}