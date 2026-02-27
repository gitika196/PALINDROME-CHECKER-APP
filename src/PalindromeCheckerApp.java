public class PalindromeCheckerApp {
    interface PalindromeStrategy {
        boolean check(String s);
    }

    // Stack Strategy
    static class StackStrategy implements PalindromeStrategy {
        public boolean check(String s) {
            s = s.toLowerCase().replaceAll("\\s+", "");
            Stack<Character> stack = new Stack<>();
            for (char c : s.toCharArray()) stack.push(c);
            for (char c : s.toCharArray())
                if (c != stack.pop()) return false;
            return true;
        }
    }

    // Deque Strategy
    static class DequeStrategy implements PalindromeStrategy {
        public boolean check(String s) {
            s = s.toLowerCase().replaceAll("\\s+", "");
            Deque<Character> d = new ArrayDeque<>();
            for (char c : s.toCharArray()) d.add(c);
            while (d.size() > 1)
                if (!d.pollFirst().equals(d.pollLast())) return false;
            return true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.nextLine();

        System.out.print("Choose (1-Stack, 2-Deque): ");
        int choice = sc.nextInt();

        PalindromeStrategy strategy =
                (choice == 1) ? new StackStrategy()
                        : new DequeStrategy();

        System.out.println(strategy.check(input)
                ? "Palindrome"
                : "Not Palindrome");

        sc.close();
    }

}
