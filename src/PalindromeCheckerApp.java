public class PalindromeCheckerApp {
    static boolean stackMethod(String s) {
        s = s.toLowerCase().replaceAll("\\s+", "");
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) stack.push(c);
        for (char c : s.toCharArray())
            if (c != stack.pop()) return false;
        return true;
    }

    // Deque Approach
    static boolean dequeMethod(String s) {
        s = s.toLowerCase().replaceAll("\\s+", "");
        Deque<Character> d = new ArrayDeque<>();
        for (char c : s.toCharArray()) d.add(c);
        while (d.size() > 1)
            if (!d.pollFirst().equals(d.pollLast())) return false;
        return true;
    }

    // Two Pointer Approach (Optimized)
    static boolean twoPointerMethod(String s) {
        s = s.toLowerCase().replaceAll("\\s+", "");
        int left = 0, right = s.length() - 1;
        while (left < right)
            if (s.charAt(left++) != s.charAt(right--)) return false;
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();

        long start, end;

        // Stack Timing
        start = System.nanoTime();
        stackMethod(input);
        end = System.nanoTime();
        long stackTime = end - start;

        // Deque Timing
        start = System.nanoTime();
        dequeMethod(input);
        end = System.nanoTime();
        long dequeTime = end - start;

        // Two Pointer Timing
        start = System.nanoTime();
        twoPointerMethod(input);
        end = System.nanoTime();
        long pointerTime = end - start;

        System.out.println("\nExecution Time (nanoseconds):");
        System.out.println("Stack Method      : " + stackTime);
        System.out.println("Deque Method      : " + dequeTime);
        System.out.println("Two Pointer Method: " + pointerTime);

        sc.close();
    }

}
