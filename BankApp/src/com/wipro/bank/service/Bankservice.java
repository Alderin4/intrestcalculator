package com.wipro.bank.service;

public class Bankservice {

    public void calculate(float principal, int tenure, int age, String gender) {
        // Input validation
        if ((tenure != 5 && tenure != 10) || principal <= 0 || age <= 0 ||
            (!gender.equalsIgnoreCase("male") && !gender.equalsIgnoreCase("female"))) {
            System.out.println("Validation failed: Invalid Data");
            return;
        }

        float rate;

        if (gender.equalsIgnoreCase("female")) {
            if (age >= 60) {
                rate = (tenure == 5) ? 8.5f : 9.0f;
            } else {
                rate = (tenure == 5) ? 7.5f : 8.0f;
            }
        } else {
            if (age >= 60) {
                rate = (tenure == 5) ? 8.0f : 8.5f;
            } else {
                rate = (tenure == 5) ? 7.0f : 7.5f;
            }
        }

        float interest = (principal * rate * tenure) / 100;
        float maturityAmount = principal + interest;

        System.out.println("\nDeposited Amount : " + principal);
        System.out.println("Interest          : " + interest);
        System.out.println("Maturity Amount   : " + maturityAmount);
    }
}
