public class PalindromeCheckerApp {

        String word = "noon";

        Stack<Character> stack = new Stack<>();

        System.out.println("--- PUSH phase ---");
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            stack.push(c);
            System.out.println("Pushed  '" + c + "'  →  Stack: " + stack);
        }

        System.out.println("\n--- POP phase ---");
        String reversed = "";
        while (!stack.isEmpty()) {
            char popped = stack.pop();
            reversed = reversed + popped;
            System.out.println("Popped  '" + popped + "'  →  Reversed so far: \"" + reversed + "\"");
        }

        boolean isPalindrome = word.equals(reversed);

        // Step 6: Display the final result
        System.out.println("\n--- RESULT ---");
        System.out.println("Original : " + word);
        System.out.println("Reversed : " + reversed);

        if (isPalindrome) {
            System.out.println("Result   : \"" + word + "\" IS a palindrome.");
        } else {
            System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
        }

    }
}
