package com.servicebasedprep.string;

/**
 * Question 14: Explain String Pool, String.intern(), and why String is immutable in Java.
 * 
 * Company Tags: TCS Ninja/Digital, Infosys, Wipro, Cognizant, Accenture, Glassdoor
 * Frequency: 9+ times (Core Java Interview Theoretical & Practical Master Question)
 * 
 * @author Neeraj Singh
 */
public class Q14_StringPoolAndImmutability {

    public static void demonstrateStringPool() {
        System.out.println("--- 1. String Constant Pool (SCP) & Heap Allocation ---");

        // Literal creates 1 object in String Constant Pool (SCP)
        String s1 = "Java";
        String s2 = "Java";

        // 'new' keyword ALWAYS creates a new object in Normal Heap + ensures literal exists in SCP
        String s3 = new String("Java");
        String s4 = new String("Java");

        System.out.println("s1 = \"Java\" (Literal in SCP)");
        System.out.println("s2 = \"Java\" (Literal pointing to same SCP instance)");
        System.out.println("s3 = new String(\"Java\") (New object in Heap)");
        System.out.println("s4 = new String(\"Java\") (Another new object in Heap)");

        System.out.println("\n[Reference Comparisons using '==']:");
        System.out.println("  s1 == s2 : " + (s1 == s2) + " (Both point to SAME SCP object)");
        System.out.println("  s1 == s3 : " + (s1 == s3) + " (One in SCP, other in Heap)");
        System.out.println("  s3 == s4 : " + (s3 == s4) + " (Two distinct Heap objects)");

        System.out.println("\n[Content Comparisons using '.equals()']:");
        System.out.println("  s1.equals(s3) : " + s1.equals(s3) + " (Same character contents)");
        System.out.println("  s3.equals(s4) : " + s3.equals(s4) + " (Same character contents)");
    }

    public static void demonstrateIntern() {
        System.out.println("\n--- 2. How String.intern() Works ---");

        String heapStr = new String("Spring");
        // intern() checks if "Spring" is in SCP. If yes, returns SCP reference.
        String scpStr = heapStr.intern();
        String literalStr = "Spring";

        System.out.println("heapStr == literalStr       : " + (heapStr == literalStr) + " (Heap vs SCP)");
        System.out.println("heapStr.intern() == literal : " + (scpStr == literalStr) + " (Both point to SCP!)");
    }

    public static void demonstrateImmutabilityReasoning() {
        System.out.println("\n--- 3. Why String is Immutable in Java ---");
        System.out.println("1. STRING CONSTANT POOL (SCP): If String were mutable, changing one reference");
        System.out.println("   would corrupt all other references pointing to the same literal in SCP!");
        System.out.println("2. SECURITY: File paths, network URLs, DB usernames/passwords are Strings.");
        System.out.println("   If mutable, a malicious thread could alter parameters after validation.");
        System.out.println("3. THREAD-SAFETY: Immutable objects are inherently thread-safe without synchronization.");
        System.out.println("4. HASHCODE CACHING: String caches its hashCode on first compute (private int hash).");
        System.out.println("   This makes Strings the absolute fastest keys in HashMaps/HashSets!");

        // Demonstration of Immutability:
        String str = "Hello";
        str.concat(" World"); // Return value ignored
        System.out.println("\nCode: String str = \"Hello\"; str.concat(\" World\");");
        System.out.println("Actual str value: \"" + str + "\" (Original remains unmodified!)");
        str = str.concat(" World"); // Reassigned to a brand new String object
        System.out.println("After reassigning: \"" + str + "\"");
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q14: String Pool, Intern & Immutability Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateStringPool();
        demonstrateIntern();
        demonstrateImmutabilityReasoning();
    }
}
