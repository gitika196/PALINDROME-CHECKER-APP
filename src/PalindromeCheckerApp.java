public class PalindromeCheckerApp {

    public class UseCase9PalindromeCheckerApp {

        // =====================================================
        // RECURSIVE METHOD — isPalindrome
        //
        // Parameters:
        //   word  — the string being checked
        //   start — current left  index (moves rightward each call)
        //   end   — current right index (moves leftward  each call)
        //   depth — call depth, used purely for trace indentation
        //
        // Returns:
        //   true  if all compared character pairs match
        //   false as soon as any mismatch is found
        // =====================================================
        static boolean isPalindrome(String word, int start, int end, int depth) {

            String indent = "  ".repeat(depth);  // Visual indentation per depth level

            System.out.println(indent + "┌─ CALL  depth=" + depth
                    + "  start=" + start + "('" + word.charAt(start) + "')"
                    + "  end=" + end + "('" + word.charAt(end) + "')");

            // ── BASE CONDITION ────────────────────────────────────────────
            // When start >= end, all outer character pairs have matched.
            // An even-length string : start == end + 1 (pointers crossed)
            // An odd-length string  : start == end     (only middle remains)
            // In both cases, no further comparison is needed → return true.
            // ──────────────────────────────────────────────────────────────
            if (start >= end) {
                System.out.println(indent + "│  BASE CONDITION reached (start >= end) → return true");
                System.out.println(indent + "└─ RETURN true  ↑ unwinding");
                return true;
            }

            // ── MISMATCH CHECK ────────────────────────────────────────────
            // If the characters at the current start and end positions differ,
            // the string cannot be a palindrome — stop immediately.
            // ──────────────────────────────────────────────────────────────
            if (word.charAt(start) != word.charAt(end)) {
                System.out.println(indent + "│  MISMATCH: '"
                        + word.charAt(start) + "' ≠ '" + word.charAt(end)
                        + "' → return false");
                System.out.println(indent + "└─ RETURN false  ↑ unwinding");
                return false;
            }

            // ── MATCH — RECURSE ───────────────────────────────────────────
            // Current pair matches. Delegate the rest to a recursive call
            // with a smaller window: start+1 and end-1 move inward.
            // This call is SUSPENDED on the call stack until the inner
            // recursive call returns.
            // ──────────────────────────────────────────────────────────────
            System.out.println(indent + "│  MATCH: '"
                    + word.charAt(start) + "' == '" + word.charAt(end)
                    + "' → recurse inward");

            boolean result = isPalindrome(word, start + 1, end - 1, depth + 1);

            // ── UNWIND ────────────────────────────────────────────────────
            // Execution resumes here after the inner call returns.
            // We simply propagate whatever the inner call decided.
            // ──────────────────────────────────────────────────────────────
            System.out.println(indent + "└─ RETURN " + result + "  ↑ unwinding");
            return result;
        }

        // =====================================================
        // MAIN METHOD
        // =====================================================
        public static void main(String[] args) {

            // Step 1: Hardcoded string to validate
            String word = "rotator";

            System.out.println("Word : \"" + word + "\"");
            System.out.println("Length : " + word.length());
            System.out.println("\n--- CALL STACK TRACE (build-up → base → unwind) ---\n");

            // Step 2: Initiate recursion from the outermost indices
            // start = 0           (first character)
            // end   = length - 1  (last  character)
            // depth = 0           (top-level call — no indent)
            boolean isPalindrome = isPalindrome(word, 0, word.length() - 1, 0);

            // Step 3: Display the final result
            System.out.println("\n--- CALL STACK SUMMARY ---");
            System.out.printf("%-12s %-10s %-10s %-15s%n",
                    "Depth", "start", "end", "Pair compared");
            System.out.println("-------------------------------------------");

            // Reconstruct the summary table for clarity
            int maxDepth = word.length() / 2;
            for (int d = 0; d <= maxDepth; d++) {
                int s = d;
                int e = word.length() - 1 - d;
                if (s > e) {
                    System.out.printf("  %-10d %-10s %-10s %-15s%n",
                            d, s, e, "BASE (s >= e)");
                } else if (s == e) {
                    System.out.printf("  %-10d %-10d %-10d %-15s%n",
                            d, s, e, "BASE (middle '" + word.charAt(s) + "')");
                } else {
                    System.out.printf("  %-10d %-10d %-10d '%c' == '%c'  %s%n",
                            d, s, e, word.charAt(s), word.charAt(e),
                            word.charAt(s) == word.charAt(e) ? "✔" : "✘");
                }
            }

            System.out.println("\n--- RESULT ---");
            System.out.println("Original : " + word);

            if (isPalindrome) {
                System.out.println("Result   : \"" + word + "\" IS a palindrome.");
                System.out.println("Reason   : All recursive calls returned true — call stack unwound cleanly.");
            } else {
                System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
                System.out.println("Reason   : A mismatch caused early termination during stack build-up.");
            }

            // Step 4: Program exits
        }
}}
