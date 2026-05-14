package expert;

import java.util.*;

public class A5 {

    static Scanner sc = new Scanner(System.in);

    // Disease knowledge base
    static class Disease {

        String name;
        String[] symptoms;
        String advice;
        String doctor;

        Disease(String name,
                String[] symptoms,
                String advice,
                String doctor) {

            this.name = name;
            this.symptoms = symptoms;
            this.advice = advice;
            this.doctor = doctor;
        }
    }

    // Disease Database
    static Disease diseases[] = {

            new Disease(
                    "Common Cold",

                    new String[]{
                            "runny nose",
                            "sneezing",
                            "sore throat",
                            "mild cough"
                    },

                    "Take rest and drink warm fluids.",

                    "General Physician"
            ),

            new Disease(
                    "Influenza",

                    new String[]{
                            "high fever",
                            "body pain",
                            "fatigue",
                            "dry cough"
                    },

                    "Take paracetamol and proper bed rest.",

                    "General Physician"
            ),

            new Disease(
                    "Migraine",

                    new String[]{
                            "severe headache",
                            "sensitivity to light",
                            "nausea"
                    },

                    "Rest in a dark quiet room.",

                    "Neurologist"
            ),

            new Disease(
                    "Diabetes",

                    new String[]{
                            "frequent urination",
                            "excessive thirst",
                            "fatigue"
                    },

                    "Check blood sugar regularly.",

                    "Endocrinologist"
            ),

            new Disease(
                    "Dengue",

                    new String[]{
                            "high fever",
                            "joint pain",
                            "skin rash"
                    },

                    "Drink plenty of fluids and consult doctor immediately.",

                    "Infectious Disease Specialist"
            )
    };

    public static void main(String[] args) {

        System.out.println("===== SIMPLE MEDICAL EXPERT SYSTEM =====");

        System.out.print("\nEnter Patient Name: ");
        String patient = sc.nextLine();

        ArrayList<String> confirmedSymptoms =
                new ArrayList<>();

        // Ask symptoms
        askSymptom("Do you have runny nose?");
        askSymptom("Do you have sneezing?");
        askSymptom("Do you have sore throat?");
        askSymptom("Do you have mild cough?");
        askSymptom("Do you have high fever?");
        askSymptom("Do you have body pain?");
        askSymptom("Do you have fatigue?");
        askSymptom("Do you have dry cough?");
        askSymptom("Do you have severe headache?");
        askSymptom("Do you have sensitivity to light?");
        askSymptom("Do you have nausea?");
        askSymptom("Do you have frequent urination?");
        askSymptom("Do you have excessive thirst?");
        askSymptom("Do you have joint pain?");
        askSymptom("Do you have skin rash?");

        // Store yes symptoms
        for (String symptom : allSymptoms) {

            if (symptomAnswers.get(symptom)) {

                confirmedSymptoms.add(symptom);
            }
        }

        // Disease Matching
        int maxMatch = 0;
        Disease bestDisease = null;

        for (Disease d : diseases) {

            int matchCount = 0;

            for (String symptom : d.symptoms) {

                if (confirmedSymptoms.contains(symptom)) {

                    matchCount++;
                }
            }

            if (matchCount > maxMatch) {

                maxMatch = matchCount;
                bestDisease = d;
            }
        }

        // Final Report
        System.out.println("\n===== DIAGNOSIS REPORT =====");

        System.out.println("Patient Name : " + patient);

        System.out.println("\nSymptoms Confirmed:");

        for (String s : confirmedSymptoms) {

            System.out.println("- " + s);
        }

        if (bestDisease != null) {

            System.out.println("\nPossible Disease : "
                    + bestDisease.name);

            System.out.println("Recommended Doctor : "
                    + bestDisease.doctor);

            System.out.println("Advice : "
                    + bestDisease.advice);
        }

        else {

            System.out.println(
                    "\nNo disease matched.");
        }

        sc.close();
    }

    // ---------------- STORAGE ----------------

    static ArrayList<String> allSymptoms =
            new ArrayList<>();

    static HashMap<String, Boolean> symptomAnswers =
            new HashMap<>();

    // ---------------- ASK QUESTION ----------------

    static void askSymptom(String question) {

        String symptom =
                question.replace("Do you have ", "")
                        .replace("?", "")
                        .toLowerCase();

        allSymptoms.add(symptom);

        System.out.print(question + " (yes/no): ");

        String ans =
                sc.nextLine().toLowerCase();

        symptomAnswers.put(symptom,
                ans.equals("yes"));
    }
}