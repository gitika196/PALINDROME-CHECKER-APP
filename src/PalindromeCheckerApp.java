public class PalindromeCheckerApp {
    public static void main(String[] args) {

        // Step 1: Store the hardcoded string to be checked
        String word = "deified";

        // Step 2: Declare a Deque of Character objects
        // ArrayDeque is the recommended implementation — faster than LinkedList
        // for stack/queue operations and has no capacity restrictions.
        //
        // Deque supports:
        //   addFirst()    / addLast()     — insert at front or rear
        //   removeFirst() / removeLast()  — remove from front or rear
        //   peekFirst()   / peekLast()    — inspect without removing
        Deque<Character> deque = new ArrayDeque<>();

        // Step 3: Insert every character at the REAR of the Deque
        // Inserting left-to-right via addLast() preserves original order:
        //   FRONT [ d, e, i, f, i, e, d ] REAR
        System.out.println("Word : \"" + word + "\"");
        System.out.println("\n--- INSERT phase (addLast) ---");

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            deque.addLast(c);
            System.out.println("addLast('" + c + "')  →  Deque: " + deque);
        }

        // Step 4: Remove from FRONT and REAR simultaneously and compare
        //
        // removeFirst() → takes from the FRONT (original first characters)
        // removeLast()  → takes from the REAR  (original last characters)
        //
        // For a palindrome, every (front, rear) pair must match.
        // When an odd-length string is checked, the final single
        // middle character does not need comparison — loop ends
        // when deque.size() <= 1.
        System.out.println("\n--- COMPARE phase (removeFirst vs removeLast) ---");
        System.out.printf("%-6s %-20s %-20s %-10s%n",
                "Step", "Front (removeFirst)", "Rear (removeLast)", "Match?");
        System.out.println("----------------------------------------------------------");

        boolean isPalindrome = true;
        int step = 1;

        while (deque.size() > 1) {
            char front = deque.removeFirst();  // FRONT — leftmost remaining
            char rear  = deque.removeLast();   // REAR  — rightmost remaining

            boolean match = (front == rear);
            if (!match) {
                isPalindrome = false;
            }

            System.out.printf("  %-4d  removeFirst → '%c'       removeLast → '%c'      %s%n",
                    step++, front, rear, match ? "✔" : "✘  MISMATCH");

            if (!isPalindrome) break;  // Early exit on first mismatch
        }

        // Handle the middle character for odd-length strings
        if (!deque.isEmpty() && deque.size() == 1) {
            System.out.printf("  %-4d  Middle char '%c' — no comparison needed (odd length)%n",
                    step, deque.removeFirst());
        }

        // Step 5: Display the final result
        System.out.println("\n--- RESULT ---");
        System.out.println("Original : " + word);

        if (isPalindrome) {
            System.out.println("Result   : \"" + word + "\" IS a palindrome.");
            System.out.println("Reason   : Every front/rear pair matched until the Deque was empty.");
        } else {
            System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
            System.out.println("Reason   : A front/rear mismatch was detected — early exit triggered.");
        }

        // Step 6: Program exits
    }
}
