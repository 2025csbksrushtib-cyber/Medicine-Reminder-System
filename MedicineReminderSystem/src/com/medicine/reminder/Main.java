package com.medicine.reminder;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.awt.Toolkit;

public class Main {

    static class Reminder {
        String medicineName;
        LocalTime time;
        boolean triggered;

        Reminder(String medicineName, LocalTime time) {
            this.medicineName = medicineName;
            this.time = time;
            this.triggered = false;
        }
    }

    static volatile boolean alarmActive = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> medicines = new ArrayList<>();
        ArrayList<String> dosages = new ArrayList<>();
        ArrayList<Reminder> reminders = new ArrayList<>();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "[h:mm a][hh:mm a]", Locale.US);

        ScheduledExecutorService scheduler =
                Executors.newSingleThreadScheduledExecutor();

        // Automatic reminder checking
        scheduler.scheduleAtFixedRate(() -> {

            LocalTime currentTime =
                    LocalTime.now().withSecond(0).withNano(0);

            synchronized (reminders) {

                for (Reminder r : reminders) {

                    if (!r.triggered &&
                            currentTime.equals(r.time)) {

                        r.triggered = true;
                        alarmActive = true;

                        System.out.println(
                                "\n*** MEDICINE REMINDER! ***");
                        System.out.println(
                                "Time to take: " + r.medicineName);
                        System.out.println(
                                "Enter 6 to stop the alarm.");
                    }
                }
            }

            if (alarmActive) {
                Toolkit.getDefaultToolkit().beep();
            }

        }, 0, 1, TimeUnit.SECONDS);

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("    MEDICINE REMINDER SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Set Medicine Reminder");
            System.out.println("4. View Reminders");
            System.out.println("5. Delete Reminder");
            System.out.println("6. Acknowledge Alarm");
            System.out.println("7. Health Record Management");
            System.out.println("8. View Saved Health Records");
            System.out.println("9. Delete Health Record");
            System.out.println("10. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter medicine name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter dosage: ");
                    String dosage = sc.nextLine();

                    medicines.add(name);
                    dosages.add(dosage);

                    System.out.println(
                            "Medicine added successfully!");
                    break;

                case 2:

                    if (medicines.isEmpty()) {

                        System.out.println(
                                "No medicines added yet.");

                    } else {

                        System.out.println("\nYour Medicines:");

                        for (int i = 0;
                                i < medicines.size(); i++) {

                            System.out.println(
                                    (i + 1) + ". "
                                    + medicines.get(i)
                                    + " - " + dosages.get(i));
                        }
                    }
                    break;

                case 3:

                    if (medicines.isEmpty()) {

                        System.out.println(
                                "Please add a medicine first.");
                        break;
                    }

                    System.out.print("Enter medicine name: ");
                    String medicineName = sc.nextLine();

                    if (medicines.contains(medicineName)) {

                        System.out.print(
                                "Enter reminder time (example 5:30 PM): ");

                        String timeInput = sc.nextLine();

                        try {

                            LocalTime time = LocalTime.parse(
                                    timeInput.toUpperCase(),
                                    formatter);

                            synchronized (reminders) {
                                reminders.add(
                                        new Reminder(
                                                medicineName, time));
                            }

                            System.out.println(
                                    "Reminder saved successfully!");

                        } catch (Exception e) {

                            System.out.println(
                                    "Invalid time! Use 5:30 PM format.");
                        }

                    } else {

                        System.out.println("Medicine not found!");
                    }
                    break;

                case 4:

                    synchronized (reminders) {

                        if (reminders.isEmpty()) {

                            System.out.println(
                                    "No reminders saved yet.");

                        } else {

                            System.out.println("\nYour Reminders:");

                            for (int i = 0;
                                    i < reminders.size(); i++) {

                                Reminder r = reminders.get(i);

                                String status = r.triggered
                                        ? "Triggered" : "Scheduled";

                                System.out.println(
                                        (i + 1) + ". "
                                        + r.medicineName
                                        + " - "
                                        + r.time.format(formatter)
                                        + " - " + status);
                            }
                        }
                    }
                    break;

                case 5:

                    synchronized (reminders) {

                        if (reminders.isEmpty()) {

                            System.out.println(
                                    "No reminders to delete.");

                        } else {

                            System.out.println(
                                    "Select reminder number to delete:");

                            for (int i = 0;
                                    i < reminders.size(); i++) {

                                Reminder r = reminders.get(i);

                                System.out.println(
                                        (i + 1) + ". "
                                        + r.medicineName
                                        + " - "
                                        + r.time.format(formatter));
                            }

                            int number = sc.nextInt();

                            if (number >= 1 &&
                                    number <= reminders.size()) {

                                reminders.remove(number - 1);

                                System.out.println(
                                        "Reminder deleted successfully!");

                            } else {

                                System.out.println(
                                        "Invalid reminder number!");
                            }
                        }
                    }
                    break;

                case 6:

                    if (alarmActive) {

                        alarmActive = false;

                        System.out.println(
                                "Alarm acknowledged. Beeping stopped.");

                    } else {

                        System.out.println("No active alarm.");
                    }
                    break;

                case 7:

                    System.out.println(
                            "\n===== HEALTH RECORD MANAGEMENT =====");

                    System.out.print("Enter patient name: ");
                    String patientName = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter blood group: ");
                    String bloodGroup = sc.nextLine();

                    System.out.print("Enter medical history: ");
                    String medicalHistory = sc.nextLine();

                    System.out.print("Enter allergies: ");
                    String allergies = sc.nextLine();

                    HealthRecord record = new HealthRecord(
                            patientName, age, bloodGroup,
                            medicalHistory, allergies);

                    record.displayRecord();
                    record.saveRecord();

                    break;
                    
                case 8:
                	HealthRecord.viewSavedRecords();
                	break;
                	
                case 9:
                	HealthRecord.deleteAllRecords();
                	break;
                	
                case 10:

                    System.out.println(
                            "Thank you for using Medicine Reminder System!");

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Try again.");
            }

        } while (choice != 10);

        scheduler.shutdownNow();
        sc.close();
    }
}