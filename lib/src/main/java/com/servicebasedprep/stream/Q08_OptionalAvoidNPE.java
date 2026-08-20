package com.servicebasedprep.stream;

import java.util.Optional;

/**
 * Question 8: What is Optional in Java 8? How does it help avoid NullPointerException? Code example.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, PapersAdda, Medium, Reddit r/java
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q08_OptionalAvoidNPE {

    static class Address {
        private String city;

        public Address(String city) {
            this.city = city;
        }

        public String getCity() {
            return city;
        }
    }

    static class UserProfile {
        private String username;
        private Address address;

        public UserProfile(String username, Address address) {
            this.username = username;
            this.address = address;
        }

        public String getUsername() {
            return username;
        }

        public Address getAddress() {
            return address;
        }
    }

    /**
     * Legacy null-check style (Prone to NullPointerExceptions if any link is null)
     */
    public static String getCityTraditional(UserProfile user) {
        if (user != null) {
            Address address = user.getAddress();
            if (address != null) {
                String city = address.getCity();
                if (city != null) {
                    return city.toUpperCase();
                }
            }
        }
        return "UNKNOWN CITY";
    }

    /**
     * Modern Java 8 Optional pipeline (Zero Risk of NPE!)
     */
    public static String getCityWithOptional(UserProfile user) {
        return Optional.ofNullable(user)
                .map(UserProfile::getAddress)
                .map(Address::getCity)
                .map(String::toUpperCase)
                .orElse("UNKNOWN CITY");
    }

    public static void demonstrateOptionalMethods() {
        System.out.println("--- Core Optional Creation & Extraction Methods ---");

        // 1. Optional.ofNullable() vs Optional.of()
        String nullableValue = null;
        Optional<String> opt = Optional.ofNullable(nullableValue); // safe
        System.out.println("1. Optional.ofNullable(null): " + opt);

        // 2. orElse() vs orElseGet()
        // orElse() is eager (always evaluates expression)
        // orElseGet() is lazy (evaluates Supplier ONLY when value is empty)
        String fallback1 = opt.orElse("Default Value");
        String fallback2 = opt.orElseGet(() -> "Computed Default via Supplier");
        System.out.println("2. orElse: " + fallback1 + " | orElseGet: " + fallback2);

        // 3. ifPresent(Consumer)
        Optional<String> presentOpt = Optional.of("Neeraj");
        presentOpt.ifPresent(val -> System.out.println("3. ifPresent consumer executed for: " + val));

        // 4. orElseThrow()
        try {
            opt.orElseThrow(() -> new IllegalArgumentException("Custom Resource Not Found Exception"));
        } catch (IllegalArgumentException e) {
            System.out.println("4. orElseThrow caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q08: Optional in Java 8 & NPE Prevention | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateOptionalMethods();

        System.out.println("\n--- Real-World Nested Object Navigation ---");
        UserProfile u1 = new UserProfile("neeraj_singh", new Address("Bangalore"));
        UserProfile u2 = new UserProfile("john_doe", null); // null address
        UserProfile u3 = null; // null user

        System.out.println("User 1: " + getCityWithOptional(u1));
        System.out.println("User 2 (null address): " + getCityWithOptional(u2));
        System.out.println("User 3 (null user): " + getCityWithOptional(u3));
    }
}
