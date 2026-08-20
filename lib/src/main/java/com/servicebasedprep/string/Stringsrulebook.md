# ☕ Java Interview Sheet — Strings (Master Rulebook & Notes)
**Experience Target:** 3–4 Years Experience | Service-Based MNCs (TCS Digital/Prime, Infosys DSE/SP, Cognizant GenC Next, Wipro Turbo, Accenture, HCL, LTI-Mindtree)  
**Author:** Neeraj Singh  
**Package:** `com.servicebasedprep.string`

---

## 📌 1. String Memory Architecture & Internals (Direct Interview Questions)

### String Java Me Kya Hai?
Java me `String` ek **immutable object** hai jo character sequence ko represent karta hai. Internally Java 8 tak `char[] value` use hota tha, lekin **Java 9+ me Compact Strings** introduce hua jisme `byte[] value` aur `byte coder` use hota hai:
- Agar string me sirf ASCII (Latin-1) characters hain -> **1 byte per char** memory leti hai (50% RAM memory bachti hai!).
- Agar non-Latin1 / Unicode characters hain -> **2 bytes per char** (UTF-16) use hota hai.

---

### 💡 4 Pillars of String Immutability (Har Interviewer Ka Favorite)
Jab interviewer pooche: *"Why is String immutable in Java?"*, ye 4 solid points bolo:

1. **String Constant Pool (SCP) Caching:**
   - SCP me hazaron references same String object (jaise `"ACTIVE"`, `"SUCCESS"`) ko point kar sakte hain.
   - Agar String mutable hoti, toh ek reference ka change baaki sabhi references ke data ko corrupt kar deta.
2. **Security & Class Loading:**
   - Database Connection URLs, Usernames, Passwords, File Paths, aur Network Socket parameters String hote hain.
   - Agar String mutable hoti, toh security validation ke baad koi doosra malicious thread us string ko modify kar deta (**TOCTOU attack - Time of Check to Time of Use**).
3. **Inherent Thread-Safety:**
   - Kyunki String ka state kabhi change nahi hota, multiple threads bina kisi `synchronized` lock ke safely read kar sakte hain. Zero synchronization overhead!
4. **HashCode Caching (Super Fast Map Key):**
   - String class me `private int hash;` field hoti hai.
   - HashCode pehli baar calculate hone par cache ho jaata hai. Is wajah se HashMap/HashSet me lookup speed dramatically fast hoti hai.

---

### 🧠 String Constant Pool (SCP) & Memory Locations

```
   ================== NORMAL HEAP MEMORY ==================
   |                                                      |
   |  [ Object: "Java" ] <-- s3 = new String("Java")      |
   |  [ Object: "Java" ] <-- s4 = new String("Java")      |
   |                                                      |
   |   ----------- STRING CONSTANT POOL (SCP) ----------- |
   |   |                                                | |
   |   |   [ Literal: "Java" ] <--- s1 = "Java"         | |
   |   |                       <--- s2 = "Java"         | |
   |   |                       <--- s3.intern()         | |
   |   |                                                | |
   |   -------------------------------------------------- |
   ========================================================
```

- **`s1 == s2` $\rightarrow$ `true`** (Both point to same object inside SCP).
- **`s1 == s3` $\rightarrow$ `false`** (`s1` is in SCP, `s3` is in Heap).
- **`s3 == s4` $\rightarrow$ `false`** (Two distinct objects in Heap).
- **`s1.equals(s3)` $\rightarrow$ `true`** (Content is identical).
- **`s3.intern() == s1` $\rightarrow$ `true`** (`intern()` forces JVM to return reference from SCP).

---

### ⚖️ String vs StringBuilder vs StringBuffer (Comparison Matrix)

| Feature | `String` | `StringBuffer` | `StringBuilder` |
|---|---|---|---|
| **Mutability** | **Immutable** (New object created on every change) | **Mutable** | **Mutable** |
| **Thread-Safety** | **Thread-Safe** (By immutability) | **Thread-Safe** (`synchronized` methods) | **NOT Thread-Safe** (No locks) |
| **Speed / Performance** | Slowest (High GC garbage overhead) | Moderate (Lock acquisition overhead) | **Fastest** (Zero locking overhead) |
| **Memory Storage** | SCP + Heap | Heap only | Heap only |
| **Introduced In** | JDK 1.0 | JDK 1.0 | JDK 1.5 |
| **When to Use?** | Constants, Map keys, entity fields | Shared buffer among multiple threads | Single-threaded string concatenation / loops |

---

## 🎯 2. String Pattern Recognition Table (Fast Interview Problem Solving)

| Clue in Interview Question | Optimal Pattern / Trick | Complexity |
|---|---|---|
| "Palindrome with spaces/case" | **Two-Pointer** (`left++`, `right--`, ASCII skip) | $O(n) / O(1)$ |
| "Anagram check" | **256-size ASCII Frequency Count Array** | $O(n) / O(1)$ |
| "Longest substring without repeating" | **Sliding Window + Last Seen Index Map** | $O(n) / O(1)$ |
| "First non-repeating character" | **2-Pass ASCII Frequency Array / LinkedHashMap** | $O(n) / O(1)$ |
| "Check string rotation" | **Concatenation Trick: `(s1 + s1).contains(s2)`** | $O(n) / O(n)$ |
| "Count words with multiple spaces" | **State Machine Scan (`inWord` boolean flag)** | $O(n) / O(1)$ |
| "String to Integer (Atoi)" | **Sign + Leading whitespace + 32-bit Clamping** | $O(n) / O(1)$ |
| "Longest common prefix" | **Horizontal Scan / First-vs-Last Sort Trick** | $O(S) / O(1)$ |
| "All Permutations" | **Recursive Backtracking with Swap + Seen Set** | $O(n \cdot n!) / O(n)$ |
| "Remove duplicate characters" | **Boolean `seen[256]` + `StringBuilder`** | $O(n) / O(1)$ |

---

# 📚 Detailed Deep-Dive: 20 String Programs (Both Approaches & Interviewer Counter-Questions)

---

### Q01. Reverse a String in Java (All 3 Ways)
- **File:** `Q01_ReverseStringAllWays.java`
- **Approach 1A (Two-Pointer Char Array):**
  - `char[] a = str.toCharArray(); left = 0, right = a.length - 1;`
  - Swap `a[left]` and `a[right]`, `left++`, `right--`.
- **Approach 1B (Pure Recursion):**
  - `reverse(str.substring(1)) + str.charAt(0)`.
  - Base case: `str.length() <= 1`.
- **Approach 2 (StringBuilder & Java 8 Streams):**
  - `new StringBuilder(str).reverse().toString()`.
  - `IntStream.range(0, n).map(i -> str.charAt(n - 1 - i)).mapToObj(...).collect(joining())`.
- **Interviewer Counter-Question:**
  > *"Recursion se reverse karna production me recommended kyu nahi hai?"*
  > **Answer:** Har recursive call me `substring()` naya string banata hai ($O(n^2)$ time) aur stack frame $O(n)$ space leta hai, jisse large string par `StackOverflowError` ho sakta hai. `StringBuilder.reverse()` ya char array two-pointer $O(n)$ time me kaam karta hai.

---

### Q02. Valid Palindrome (Case & Space Insensitive)
- **File:** `Q02_ValidPalindrome.java`
- **Two-Pointer Loop Trick ($O(n)$ Time, $O(1)$ Space):**
  - `left` 0 se start karo, `right` end se.
  - Non-alphanumeric character aane par `left++` ya `right--` karke aage badho bina naya string banaye.
  - ASCII lower convert karke compare karo.
- **Built-in Regex Trick:**
  - `s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase()`, phir `reverse().equals()`.
- **Interviewer Alert:** Regex approach $O(n)$ extra memory leti hai naya string banane ke liye, jabki two-pointer $O(1)$ auxiliary memory me kaam karta hai.

---

### Q03. Anagram Check (LeetCode #242)
- **File:** `Q03_AnagramCheck.java`
- **Frequency Count Array Trick ($O(n)$ Time, $O(1)$ Space):**
  - Agar `s1.length() != s2.length()` $\rightarrow$ direct `false`.
  - `int[] count = new int[256];`
  - Single loop: `count[s1.charAt(i)]++` aur `count[s2.charAt(i)]--`.
  - Sabhi buckets agar 0 hain $\rightarrow$ `true`.
- **Built-in Method:** `Arrays.sort(s1.toCharArray())` aur `Arrays.equals(c1, c2)`.
- **Trap Alert:** Sorting $O(n \log n)$ leti hai, Frequency count array $O(n)$ time me execute hota hai.

---

### Q04. First Non-Repeating Character (LeetCode #387)
- **File:** `Q04_FirstNonRepeatingChar.java`
- **2-Pass ASCII Frequency Array:**
  - Pass 1: Har character ki frequency count karo `freq[s.charAt(i)]++`.
  - Pass 2: Original string ko dubara start se scan karo. Pehla character jiska `freq[c] == 1` ho, wahi return kardo.
- **LinkedHashMap Approach:**
  - `LinkedHashMap` insertion order preserve karta hai. Pass 1 me counts dalo, Pass 2 me map ke pehle entry with value 1 ko return kardo.
- **Stream Trick:** `s.chars().mapToObj(c -> (char)c).collect(groupingBy(..., LinkedHashMap::new, counting()))`.

---

### Q05. Count Character Frequencies
- **File:** `Q05_CharFrequencyCount.java`
- **HashMap Technique:**
  - `map.put(c, map.getOrDefault(c, 0) + 1);`
- **Java 8 Streams Trick:**
  ```java
  Map<Character, Long> freq = str.chars()
      .mapToObj(c -> (char) c)
      .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
  ```

---

### Q06. Remove Duplicate Characters While Preserving Order
- **File:** `Q06_RemoveDuplicateChars.java`
- **Boolean Visited Array ($O(n)$ Time, $O(1)$ Aux Space):**
  - `boolean[] seen = new boolean[256];`
  - `if (!seen[c]) { seen[c] = true; sb.append(c); }`
- **Built-in Collection:** `LinkedHashSet<Character>` insertion order preserve karta hai.
- **Java 8 Stream:** `str.chars().distinct().mapToObj(c -> String.valueOf((char)c)).collect(joining())`.

---

### Q07. Reverse Words in a Sentence (LeetCode #151)
- **File:** `Q07_ReverseWordsInSentence.java`
- **In-Place Word Reversal Trick:**
  - 1. Extra leading, trailing aur in-between multiple spaces ko single space me compact karo.
  - 2. Poori cleaned sentence ko reverse karo.
  - 3. Har individual word ko dubara reverse karo taaki word ke characters sidhe ho jaye par word order reversed rahe!
- **Regex Split & Collections:**
  - `String[] words = s.trim().split("\\s+"); Collections.reverse(Arrays.asList(words)); return String.join(" ", words);`

---

### Q08. Check Only Digits / Alphabets / Alphanumeric
- **File:** `Q08_CheckDigitsAlphabetsAlphanumeric.java`
- **Manual ASCII Checks:**
  - Digits: `c >= '0' && c <= '9'`
  - Alphabets: `(c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')`
  - Alphanumeric: strictly contains at least 1 digit and at least 1 letter and no special characters.
- **Regex:** `s.matches("\\d+")`, `s.matches("[a-zA-Z]+")`, `s.matches("^[a-zA-Z0-9]+$")`.

---

### Q09. Longest Common Prefix (LeetCode #14)
- **File:** `Q09_LongestCommonPrefix.java`
- **Approach 1 (Horizontal / Vertical Scan):**
  - Assume `prefix = strs[0]`.
  - While `strs[i].indexOf(prefix) != 0`, `prefix = prefix.substring(0, prefix.length() - 1)`.
- **Approach 2 (Sorting Trick):**
  - `Arrays.sort(strs);`
  - Compare first string `strs[0]` and last string `strs[n-1]`.
  - Lexicographically, un dono me jo common hoga wo sabhi strings me guaranteed common hoga!

---

### Q10. Count Vowels and Consonants
- **File:** `Q10_CountVowelsAndConsonants.java`
- **Manual ASCII Check:**
  - Check `c >= 'a' && c <= 'z'`.
  - If `c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'` $\rightarrow$ Vowel++, Else Consonant++.
- **Stream API:** `lower.chars().filter(c -> "aeiou".indexOf(c) != -1).count()`.

---

### Q11. Longest Substring Without Repeating Characters (LeetCode #3)
- **File:** `Q11_LongestSubstringWithoutRepeating.java`
- **Sliding Window with Last-Seen Index Array ($O(n)$ Single Pass):**
  - `int[] lastSeen = new int[256]; Arrays.fill(lastSeen, -1);`
  - `left = 0, right = 0;`
  - When character `c` is seen at `right`:
    - If `lastSeen[c] >= left`: jump `left = lastSeen[c] + 1`.
    - `lastSeen[c] = right;`
    - `maxLen = Math.max(maxLen, right - left + 1);`
- **HashSet Window:** While `set.contains(c)`, `set.remove(s.charAt(left++))`.

---

### Q12. String to Integer (Custom Atoi - LeetCode #8)
- **File:** `Q12_StringToIntegerAtoi.java`
- **Custom Conversion Steps:**
  1. Skip leading whitespaces (`' '`).
  2. Check sign (`'+'` or `'-'`).
  3. Loop digits: `total = total * 10 + (c - '0')`.
  4. 32-bit Integer Clamping: Check against `Integer.MAX_VALUE` (2147483647) aur `Integer.MIN_VALUE` (-2147483648).
- **Built-in:** `Integer.parseInt(s.trim())`.

---

### Q13. All Permutations of a String
- **File:** `Q13_StringPermutations.java`
- **Recursive Backtracking:**
  - `backtrack(char[] chars, int idx, List<String> result)`.
  - For `i = idx` to `n-1`:
    - Skip duplicate characters using local `Set` at current level.
    - `swap(chars, idx, i)`.
    - `backtrack(chars, idx + 1, result)`.
    - `swap(chars, idx, i)` (backtrack).
- **Iterative Lexicographical:** Find next permutation using pivot swap and suffix reversal.

---

### Q14. String Pool, Intern & Immutability Deep Dive
- **File:** `Q14_StringPoolAndImmutability.java`
- **Core Insights:**
  - Literals $\rightarrow$ SCP.
  - `new String("abc")` $\rightarrow$ Creates 2 objects (1 in Heap, 1 in SCP if not present).
  - `s.intern()` returns the canonical representation from SCP.
  - Demonstrates why `str.concat(" World")` does not modify `str`.

---

### Q15. String vs StringBuilder vs StringBuffer (Thread-Safety Demo)
- **File:** `Q15_StringVsBuilderVsBuffer.java`
- **Live Multi-Threaded Demo:**
  - 10 threads appending 1,000 characters concurrently.
  - `StringBuilder` loses data / corrupts array length due to unsynchronized race condition.
  - `StringBuffer` finishes with exactly 10,000 characters because its methods are `synchronized`.
- **Benchmark:** `StringBuilder` is ~2-3x faster than `StringBuffer` in single-threaded environments.

---

### Q16. Check String Rotation
- **File:** `Q16_StringRotationCheck.java`
- **The (s1 + s1) Concatenation Trick:**
  - `s1.length() == s2.length() && (s1 + s1).contains(s2)`.
  - Example: `s1 = "ABCD"` $\rightarrow$ `s1 + s1 = "ABCDABCD"`. Substrings: `"BCDA"`, `"CDAB"`, `"DABC"`.
- **Queue Simulation:** Rotate queue elements one by one and check `.equals()`.

---

### Q17. Remove All Whitespaces Without replaceAll()
- **File:** `Q17_RemoveAllWhitespaces.java`
- **In-Place Char Array Filter:**
  - Loop `i` from `0` to `n-1`. If `chars[i] != ' ' && chars[i] != '\t' && chars[i] != '\n' && chars[i] != '\r'`, copy `chars[writeIdx++] = chars[i]`.
  - Return `new String(chars, 0, writeIdx)`.
- **Stream:** `str.chars().filter(c -> !Character.isWhitespace(c)).mapToObj(...).collect(joining())`.

---

### Q18. Find & Replace Word Without replaceAll()
- **File:** `Q18_FindAndReplaceWord.java`
- **Custom StringBuilder Index Matching:**
  - Use `str.indexOf(target, i)`.
  - Match milne par `sb.append(str, i, matchIdx)`, `sb.append(replacement)`, aur `i = matchIdx + target.length()`.
  - End me bacha hua substring append kardo.

---

### Q19. Sort Characters Alphabetically
- **File:** `Q19_SortStringCharacters.java`
- **Counting Sort ($O(n)$ Linear Time, $O(1)$ Space):**
  - 256 ASCII frequency buckets me count karo.
  - Increasing ASCII order me `StringBuilder` me append karte jao.
- **Built-in Sort:** `char[] a = s.toCharArray(); Arrays.sort(a); return new String(a);` ($O(n \log n)$).

---

### Q20. Count Number of Words in String (Handling Multiple Spaces)
- **File:** `Q20_CountWordsInString.java`
- **State Machine Scan ($O(n)$ Time, $O(1)$ Space):**
  - Boolean flag `inWord = false`.
  - Jab non-whitespace character mile aur `inWord == false` $\rightarrow$ `wordCount++`, `inWord = true`.
  - Jab whitespace mile $\rightarrow$ `inWord = false`.
- **Built-in Split:** `s.trim().split("\\s+").length` (handling empty string check).

---

## 🎯 Top Interview Counter-Questions by Neeraj Singh

1. **"Can we make a mutable class that looks like String?"**  
   $\rightarrow$ `StringBuilder` or custom class wrapping `char[]` with setters.
2. **"Can reflection break String immutability in Java?"**  
   $\rightarrow$ Prior to Java 9, `Field f = String.class.getDeclaredField("value"); f.setAccessible(true);` could alter `char[] value`. Java 9+ Modules (JPMS) strongly encapsulate internal fields, throwing `InaccessibleObjectException`.
3. **"Where is the String Constant Pool stored?"**  
   $\rightarrow$ In Java 6 and earlier, SCP was in **PermGen** (Permanent Generation). In Java 7+, SCP was moved to the **Main Heap** to avoid `java.lang.OutOfMemoryError: PermGen space` and allow Garbage Collection of unreferenced interned strings.
4. **"Does String.intern() cause Memory Leaks?"**  
   $\rightarrow$ In older Java 6 versions, yes (PermGen was rarely GCed). In modern Java, interned strings are stored in Heap and GCed when no strong references remain, though excessive interning can increase GC pause times.
