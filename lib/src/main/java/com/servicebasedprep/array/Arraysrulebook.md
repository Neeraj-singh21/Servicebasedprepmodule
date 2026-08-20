# ☕ Java Interview Sheet — Arrays (Master Rulebook & Notes)
**Experience Target:** 3–4 Years Experience | Service-Based MNCs (TCS Digital/Prime, Infosys DSE/SP, Cognizant GenC Next, Wipro Turbo, Accenture, HCL, LTI-Mindtree)  
**Author:** Neeraj Singh  
**Package:** `com.servicebasedprep.array`

---

## 📌 1. Array Core Architecture (Jo Interviewer 3-4 Yrs Exp Wale Se Expect Karta Hai)

### Array Kya Hai? (Deep Definition)
Array ek **linear, contiguous, homogeneous fixed-size data structure** hai.
- **Homogeneous:** Sabhi elements same data-type ke hote hain (e.g. `int[]` me sirf 4-byte integers).
- **Contiguous Memory:** Elements RAM me bilkul ek ke baad ek store hote hain, beech me koi gap nahi hota.

### 💡 "Array me arr[i] access O(1) kyu hota hai?" (Most Repeated Question)
Interviewer ye puchta hai taaki check kare ki tumhe internal memory calculation pata hai ya nahi:
```
Address of arr[i] = Base_Address + (i * size_of_data_type)
```
**Example:**
- `int[] arr = {10, 20, 30, 40, 50}` jiska Base Address (arr[0]) = `2000` hai.
- Java me `int` = 4 bytes.
- `arr[3]` ka address = `2000 + (3 * 4)` = `2012`.
- CPU ko kisi loop ki zaroorat nahi hai; direct arithmetic calculation karke us memory slot pe jump karta hai. Isliye access hamesha **O(1)** hota hai.

### ⚡ Cache Locality & CPU Prefetching (Senior Level Trick)
Array CPU Cache (L1/L2/L3) me ek saath contiguous blocks me load hota hai (**Spatial Locality of Reference**). Is wajah se Linked List ke comparison me Array traversal dramatically fast hoti hai kyunki cache misses bohot kam hote hain.

---

## 🧠 2. Pattern Recognition Cheat Sheet (Question Dekhte Hi Pattern Pehchano)

Interview me question milne par pehle 30 seconds me ye table dimag me run karo:

| Question Keywords / Clues | Recommended Pattern / Technique | Time / Space |
|---|---|---|
| "Sorted array" + "Find pair/triplet" | **Two-Pointer** (`left = 0, right = n-1`) | $O(n) \text{ or } O(n \log n) / O(1)$ |
| "Contiguous subarray" + "Max/Min sum" | **Kadane's Algorithm** | $O(n) / O(1)$ |
| "Contiguous subarray" + "Target sum K" | **Sliding Window** (if positive) / **Prefix Sum + Map** (all) | $O(n) / O(1) \text{ or } O(n)$ |
| "In-place" + "Without extra memory" | **Pointer Swapping / Reversal Algorithm** | $O(n) / O(1)$ |
| "Rotated sorted array" | **Modified Binary Search** (Find sorted half) | $O(\log n) / O(1)$ |
| "Missing number 1 to N" | **XOR Method** (No overflow) / **Gauss Math Formula** | $O(n) / O(1)$ |
| "0s, 1s, and 2s" / "3 Categories" | **Dutch National Flag (DNF - 3 Pointers)** | $O(n) / O(1)$ |
| "Product except self" + "No division" | **Prefix & Suffix Running Product** | $O(n) / O(1)$ |
| "2D Matrix spiral / boundary" | **4-Boundary Pointers** (`top, bottom, left, right`) | $O(m \times n) / O(1)$ |
| "Frequency of elements" / "Duplicates" | **HashMap / HashSet / Java 8 Streams `groupingBy`** | $O(n) / O(n)$ |

---

## 🛡️ 3. The 6 Mandatory Edge Cases Checklist
Coding round me code submit karne se pehle hamesha in 6 cases par dry run karo:
1. **Empty Array (`arr.length == 0`)** ya `null` input.
2. **Single Element Array (`arr.length == 1`)** (e.g. Kadane, Second Largest, Reversal).
3. **All Duplicate Elements** (e.g. `{5, 5, 5, 5}` — Second largest nahi hoga, DNF me safe rehna chahiye).
4. **All Negative Numbers** (e.g. `{-8, -3, -6, -2}` — Kadane sum should be `-2`, not `0`!).
5. **Already Sorted (Ascending or Descending)** (e.g. Bubble sort with flag should finish in $O(n)$).
6. **Integer Overflow Possibility** (e.g. `sum` calculation me `long` use karo, `mid = low + (high - low) / 2`).

---

# 📚 Detailed Deep-Dive: 20 Array Programs (Both Approaches & Interviewer Counter-Questions)

---

### Q01. Find Max and Min in Array Without Built-in Methods
- **File:** `Q01_MaxMinElement.java`
- **Core Loop Trick:**
  - `max = arr[0]`, `min = arr[0]`.
  - Loop `1` se `n-1` tak.
  - Optimization: `if (arr[i] > max) max = arr[i]; else if (arr[i] < min) min = arr[i];` (agar element max se bada hai toh wo min se chhota ho hi nahi sakta, `else if` se 1 comparison save hoti hai).
- **Built-in Stream Trick:**
  ```java
  IntSummaryStatistics stats = Arrays.stream(arr).summaryStatistics();
  int min = stats.getMin();
  int max = stats.getMax();
  ```
  *(Interviewer ko `summaryStatistics()` dikhaoge toh wo impress hoga kyunki ye 1 single pass me min, max, sum, count sab de deta hai!)*
- **Interviewer Counter-Question:**
  > *"Agar array me $10^9$ elements ho toh kya minimize kar sakte ho comparisons?"*
  > **Answer:** Yes, Tournament Method / Pair comparison (Compare elements in pairs: $3n/2$ comparisons lagte hain instead of $2n$).

---

### Q02. Reverse an Array In-Place Without Extra Space
- **File:** `Q02_ReverseArray.java`
- **Two-Pointer Loop Trick:**
  - `start = 0`, `end = arr.length - 1`.
  - `while (start < end)`: swap `arr[start]` and `arr[end]`, `start++`, `end--`.
  - Exactly $\lfloor n/2 \rfloor$ swaps, $O(1)$ space.
- **Built-in Method:**
  ```java
  Collections.reverse(Arrays.asList(boxedArray));
  // Or Java 8 IntStream:
  int[] reversed = IntStream.rangeClosed(1, n).map(i -> arr[n - i]).toArray();
  ```
- **Trap Alert:** String reversal me `String` immutable hota hai, par Array mutable hota hai, isliye in-place swap possible hai bina naya array banaye.

---

### Q03. Check if Array is Sorted (Asc/Desc) and Return First Unsorted Index
- **File:** `Q03_CheckSortedAndUnsortedIndex.java`
- **Loop Trick:**
  - Pehle unequal pair se direction detect karo (`arr[i] < arr[i+1]` -> Ascending, `arr[i] > arr[i+1]` -> Descending).
  - Next elements ko established direction ke sath verify karo. Jaha rule break hua, wahi index `(i + 1)` return kardo.
- **Built-in Stream Trick:**
  ```java
  int firstUnsorted = IntStream.range(0, arr.length - 1)
      .filter(i -> arr[i] > arr[i + 1])
      .map(i -> i + 1)
      .findFirst().orElse(-1);
  ```
- **Trap Alert:** Single element ya all-equal elements array always sorted maana jaata hai.

---

### Q04. Find Second Largest Element Without Sorting
- **File:** `Q04_SecondLargestElement.java`
- **Loop Trick (Single Pass $O(n)$):**
  - Initialize: `largest = Integer.MIN_VALUE`, `secondLargest = Integer.MIN_VALUE`.
  - For each `x` in `arr`:
    - If `x > largest`: `secondLargest = largest; largest = x;`
    - Else if `x > secondLargest && x < largest`: `secondLargest = x;`
- **Built-in Stream Trick:**
  ```java
  Optional<Integer> second = Arrays.stream(arr)
      .distinct().boxed()
      .sorted(Comparator.reverseOrder())
      .skip(1).findFirst();
  ```
- **Interviewer Counter-Question:**
  > *"Sorting kyu nahi use kiye?"*
  > **Answer:** Sorting $O(n \log n)$ time leti hai aur duplicate largest (e.g. `{10, 10, 5}`) me `arr[n-2]` galat answer de deta hai. Single-pass linear scan $O(n)$ time aur $O(1)$ space me strictly distinct second largest deta hai.

---

### Q05. Rotate Array by K Positions (Left & Right)
- **File:** `Q05_RotateArrayLeftRight.java`
- **In-Place Reversal Algorithm (Block Reversal Trick):**
  - Normalize: `k = k % n; if (k < 0) k += n;`
  - **Rotate Right by K:**
    1. Reverse `[0, n - 1]` (entire array)
    2. Reverse `[0, k - 1]`
    3. Reverse `[k, n - 1]`
  - **Rotate Left by K:**
    1. Reverse `[0, k - 1]`
    2. Reverse `[k, n - 1]`
    3. Reverse `[0, n - 1]`
- **Built-in:** `Collections.rotate(list, distance)` (positive for right, negative for left) ya `System.arraycopy()`.
- **Complexity:** Time $O(n)$, Auxiliary Space $O(1)$.

---

### Q06. Remove Duplicates from Sorted Array In-Place (LeetCode #26)
- **File:** `Q06_RemoveDuplicatesSorted.java`
- **Slow/Fast Pointer Trick:**
  - `i = 0` (unique boundary).
  - Loop `j` from `1` to `n-1`:
    - `if (nums[j] != nums[i]) { i++; nums[i] = nums[j]; }`
  - Return `i + 1`.
- **Built-in Stream Trick:**
  ```java
  int[] unique = Arrays.stream(nums).distinct().toArray();
  ```
- **Interviewer Counter-Question:**
  > *"Ye unsorted array me kaam karega?"*
  > **Answer:** Nahi, unsorted ke liye `HashSet` ($O(n)$ space) lagana padega. Sorted array me contiguous duplicates hote hain, isliye $O(1)$ space me ho jaata hai.

---

### Q07. Merge Two Sorted Arrays Without Extra Space (LeetCode #88 & Gap Method)
- **File:** `Q07_MergeSortedArrays.java`
- **Case 1: LeetCode #88 (nums1 has space at end):**
  - 3 Pointers: `p1 = m-1`, `p2 = n-1`, `p = m+n-1`.
  - Piche se compare karke largest element `nums1[p]` pe daalte jao. Zero extra space!
- **Case 2: Gap Method / Shell Concept (Two separate arrays arr1 and arr2):**
  - `gap = ceil((m + n) / 2)`.
  - Virtual 1D array consider karke `arr1` aur `arr2` ke elements compare & swap karte jao.
  - Har iteration me `gap = ceil(gap / 2)` jab tak `gap > 0`.
- **Built-in:** `IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray()`.

---

### Q08. Two-Sum Problem (Find All Pairs with Target Sum)
- **File:** `Q08_TwoSumAllPairs.java`
- **Approach 1 (HashMap Complement $O(n)$ time):**
  - Har element `x` ke liye, `complement = target - x`.
  - Agar `seen.contains(complement)` hai, toh pair mil gaya!
  - `seen.add(x)`.
- **Approach 2 (Two-Pointer on Sorted Array):**
  - `left = 0, right = n-1`.
  - `sum == target` -> record pair, `left++`, `right--`, aur duplicate values ko skip karo.
- **Trap Alert:** Duplicate pairs jaise `(2, 5)` multiple times na aaye, iske liye Set of canonical sorted pairs `min(a,b) + ":" + max(a,b)` maintain karo.

---

### Q09. Maximum Subarray Sum (Kadane's Algorithm - LeetCode #53)
- **File:** `Q09_KadaneMaxSubarraySum.java`
- **Kadane's Golden Rule:**
  - `currentSum = max(arr[i], currentSum + arr[i])`
  - `maxSum = max(maxSum, currentSum)`
  - Intuition: Agar pichhla running sum negative ban chuka hai, toh wo aage aane wale kisi bhi element ka sum sirf ghatayega, isliye naya subarray `arr[i]` se start karo.
- **All-Negative Case:** `maxSum` ko `0` se initialize **mat** karo! `arr[0]` se initialize karo, warna `{-3, -2, -5}` ka answer `0` de dega jabki sahi answer `-2` hona chahiye.

---

### Q10. Move All Zeroes to the End (LeetCode #283)
- **File:** `Q10_MoveZeroesToEnd.java`
- **Two-Pointer Partition Trick:**
  - `insertPos = 0`.
  - Loop `i` from `0` to `n-1`:
    - `if (nums[i] != 0)`:
      - Swap `nums[insertPos]` with `nums[i]`.
      - `insertPos++`.
- **Stream Trick:**
  ```java
  int[] res = IntStream.concat(
      Arrays.stream(nums).filter(x -> x != 0),
      Arrays.stream(nums).filter(x -> x == 0)
  ).toArray();
  ```
- **Complexity:** In-place $O(n)$ time, $O(1)$ space. Relative order of non-zero elements guaranteed preserved.

---

### Q11. Find Missing Number from 1 to N
- **File:** `Q11_MissingNumber1ToN.java`
- **XOR Trick ($O(n)$ Time, $O(1)$ Space, Zero Overflow Risk):**
  - $XOR_{1..N} = 1 \oplus 2 \oplus \dots \oplus N$.
  - $XOR_{arr} = arr[0] \oplus arr[1] \oplus \dots$.
  - $Missing = XOR_{1..N} \oplus XOR_{arr}$.
  - Same elements cancel out ho kar 0 ban jaate hain ($a \oplus a = 0$).
- **Math Formula:** $Sum = \frac{N(N+1)}{2} - \sum arr$. *(Warning: $N > 65536$ hone par `int` overflow ho sakta hai, isliye `long` use karo!)*

---

### Q12. Count Element Frequency & Find Most Frequent Element
- **File:** `Q12_ElementFrequencyAndMostFrequent.java`
- **HashMap Technique:**
  - `map.put(num, map.getOrDefault(num, 0) + 1);`
  - Running maximum frequency track karte jao.
- **Java 8 Streams groupingBy Trick:**
  ```java
  Map<Integer, Long> freq = Arrays.stream(arr).boxed()
      .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
  ```

---

### Q13. Intersection and Union of Two Arrays
- **File:** `Q13_IntersectionAndUnion.java`
- **Two-Pointer on Sorted Arrays:**
  - **Intersection:** `if (a[i] == b[j])` add to result, `i++`, `j++`. Else increment smaller pointer.
  - **Union:** Chhote element ko result me dalo aur aage badho. Jo pointer bacha reh jaye, uske elements ko append karo.
- **Built-in Set:** `setA.retainAll(setB)` (Intersection) & `setA.addAll(setB)` (Union).

---

### Q14. Search in Rotated Sorted Array (LeetCode #33)
- **File:** `Q14_SearchRotatedSortedArray.java`
- **Modified Binary Search Trick ($O(\log n)$ Time):**
  - Har iteration me `mid` choose karo. Array ke 2 halves me se **kam se kam ek half hamesha normally sorted hoga**!
  - 1. Agar `arr[low] <= arr[mid]` (Left half sorted hai):
     - Agar target `arr[low] <= target < arr[mid]` me fall karta hai, toh `high = mid - 1`, warna `low = mid + 1`.
  - 2. Warna (Right half sorted hai):
     - Agar target `arr[mid] < target <= arr[high]` me fall karta hai, toh `low = mid + 1`, warna `high = mid - 1`.

---

### Q15. Sort 0s, 1s, and 2s — Dutch National Flag (LeetCode #75)
- **File:** `Q15_Sort012DutchNationalFlag.java`
- **3-Way Partitioning (Single Pass $O(n)$, $O(1)$ Space):**
  - 3 Pointers: `low = 0`, `mid = 0`, `high = n - 1`.
  - Invariants:
    - `0` to `low - 1` $\rightarrow$ All 0s
    - `low` to `mid - 1` $\rightarrow$ All 1s
    - `mid` to `high` $\rightarrow$ Unknown
    - `high + 1` to `n - 1` $\rightarrow$ All 2s
  - **Why `mid` is NOT incremented when swapping with `high`?**
    > Jab `arr[mid] == 2` hota hai, toh hum `arr[mid]` aur `arr[high]` ko swap karte hain aur `high--` karte hain. Par `arr[high]` se aane wala element `0`, `1`, ya `2` kuch bhi ho sakta hai (uninspected)! Isliye usko inspect karne ke liye `mid` wahi rehta hai.

---

### Q16. Product of Array Except Self Without Division (LeetCode #238)
- **File:** `Q16_ProductExceptSelf.java`
- **Prefix & Suffix Product Trick ($O(n)$ Time, $O(1)$ Auxiliary Space):**
  - Pass 1 (Left to Right): `res[i]` me index `i` ke left side ke sabhi elements ka product store karo.
  - Pass 2 (Right to Left): Ek `rightSuffix` variable maintain karo aur `res[i] *= rightSuffix` karke `rightSuffix *= arr[i]` update karo.
  - Division by zero ki koi problem hi nahi aati!

---

### Q17. Longest Subarray with Given Sum K
- **File:** `Q17_LongestSubarrayWithGivenSum.java`
- **Prefix Sum + HashMap (Positives, Negatives, Zeros Sabke Liye):**
  - Running sum maintain karo.
  - Agar `currentSum - K` map me pehle dekha gaya hai at index `prevIdx`, toh subarray `(prevIdx + 1)` se `i` ka sum $K$ hai! Length = `i - prevIdx`.
  - Map me `currentSum` tabhi dalo jab wo pehle se present **na** ho (taaki earliest index preserve rahe aur maximum length mile).
- **Two-Pointer Sliding Window:** Strictly positive numbers ke liye sliding window $O(1)$ auxiliary space me kaam karta hai.

---

### Q18. Classic Sorting Algorithms (Bubble, Selection, Insertion)
- **File:** `Q18_ClassicSortingAlgorithms.java`
- **Quick Comparison Matrix (Interviews me table form me pucha jaata hai):**

| Algorithm | Best Time | Avg Time | Worst Time | Space | Stable? | Key Mechanism |
|---|---|---|---|---|---|---|
| **Bubble Sort** | $O(n)$ (with flag) | $O(n^2)$ | $O(n^2)$ | $O(1)$ | **Yes** | Adjacent elements compare & swap |
| **Selection Sort**| $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | **No** | Smallest element dhund ke aage swap karo |
| **Insertion Sort**| $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | **Yes** | Card deck style: shifting larger elements |
| **Arrays.sort()** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(\log n)$ | Dual-Pivot QuickSort (primitives) / TimSort (objects) |

---

### Q19. Contains Duplicate Check (LeetCode #217)
- **File:** `Q19_ContainsDuplicate.java`
- **Approach 1 (HashSet Early Exit):**
  - `for (int x : nums) { if (!set.add(x)) return true; }`
  - $O(n)$ average time, jaise hi duplicate milta hai wahi loop break ho jaata hai.
- **Approach 2 (In-Place Sort):** `Arrays.sort(nums)` then compare `nums[i] == nums[i+1]`. $O(n \log n)$ time, $O(1)$ space.
- **Stream:** `Arrays.stream(nums).distinct().count() != nums.length`.

---

### Q20. Spiral Matrix 2D Traversal (LeetCode #54)
- **File:** `Q20_SpiralMatrixTraversal.java`
- **4-Boundary Traversal Trick:**
  - 4 Pointers: `top = 0, bottom = rows - 1, left = 0, right = cols - 1`.
  - Loop `while (top <= bottom && left <= right)`:
    1. **Left to Right:** along row `top`, then `top++`.
    2. **Top to Bottom:** along col `right`, then `right--`.
    3. **Right to Left:** along row `bottom` (*only if `top <= bottom`*), then `bottom--`.
    4. **Bottom to Top:** along col `left` (*only if `left <= right`*), then `left++`.
- **Trap Alert:** Boundary check `if (top <= bottom)` aur `if (left <= right)` Step 3 aur 4 me lagana mandatory hai taaki non-square matrices (e.g. 3x4 ya 1x5) me duplicate rows/columns print na ho.

---

## 🎯 Final Interviewer Tips by Neeraj Singh
1. **Always Clarify First:** Input me duplicates hain? Negative numbers ho sakte hain? Array mutable hai ya immutable?
2. **State Complexity Proactively:** Function likhne ke turant baad time complexity aur space complexity interviewer ke puchne se pehle bolo.
3. **Show Dual Mastery:** Service-based company ke interviewer ko dikhao ki tumhe core logic (two-pointer, bitwise, math) bhi aata hai aur modern Java 8 Streams / Collections API bhi aati hai.
