public class PalindromeCheckerApp {
    public static void main(String[] args) {

        // Step 1: Store the hardcoded string to be checked
        String word = "civic";

        // Step 2: Declare a Queue and a Stack — both holding Character objects
        //
        // Queue (FIFO):
        //   LinkedList implements the Queue interface in Java.
        //   offer() adds to the TAIL; poll() removes from the HEAD.
        //   → Elements come out in the SAME order they went in.
        //
        // Stack (LIFO):
        //   Java's Stack class (extends Vector).
        //   push() adds to the TOP; pop() removes from the TOP.
        //   → Elements come out in the REVERSE order they went in.
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        // Step 3: Enqueue AND push every character in a single pass
        // Both structures receive the exact same characters
        // in the exact same left-to-right order.
        //
        // Loading "civic":
        //   Queue (front→back): [ c, i, v, i, c ]
        //   Stack (bottom→top): [ c, i, v, i, c ]  ← 'c' on top
        System.out.println("Word : \"" + word + "\"");
        System.out.println("\n--- LOAD phase (Enqueue + Push) ---");

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            queue.offer(c);   // Enqueue  → added to tail of Queue
            stack.push(c);    // Push     → added to top of Stack
            System.out.println("Char '" + c + "'  →  Queue: " + queue + "  |  Stack: " + stack);
        }

        // Step 4: Dequeue vs Pop — side-by-side comparison
        //
        // Queue.poll()  removes from the FRONT  → FIFO → original order
        // Stack.pop()   removes from the TOP    → LIFO → reversed order
        //
        // For a palindrome, every (dequeued, popped) pair must match.
        System.out.println("\n--- COMPARE phase (Dequeue vs Pop) ---");
        System.out.printf("%-6s %-15s %-15s %-10s%n",
                "Step", "Queue(FIFO)", "Stack(LIFO)", "Match?");
        System.out.println("----------------------------------------------");

        boolean isPalindrome = true;
        int step = 1;

        while (!queue.isEmpty()) {
            char fromQueue = queue.poll();  // FIFO  — comes out in original order
            char fromStack = stack.pop();   // LIFO  — comes out in reversed order

            boolean match = (fromQueue == fromStack);
            if (!match) isPalindrome = false;

            System.out.printf("  %-4d  Dequeue → '%c'     Pop → '%c'        %s%n",
                    step++, fromQueue, fromStack, match ? "✔" : "✘  MISMATCH");
        }

        // Step 5: Display the final result
        System.out.println("\n--- RESULT ---");
        System.out.println("Original : " + word);

        if (isPalindrome) {
            System.out.println("Result   : \"" + word + "\" IS a palindrome.");
            System.out.println("Reason   : Every Queue(FIFO) character matched its Stack(LIFO) counterpart.");
        } else {
            System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
            System.out.println("Reason   : At least one Queue(FIFO) character did not match its Stack(LIFO) counterpart.");
        }

        // Step 6: Program exits
    }
}
