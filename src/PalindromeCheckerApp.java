public class PalindromeCheckerApp {
    public static void main(string args[])
    public class UseCase8PalindromeCheckerApp {

        // =====================================================
        // INNER CLASS — Node
        // Represents a single element in the singly linked list.
        // Each node holds one character and a reference to the
        // next node. The last node's 'next' reference is null.
        // =====================================================
        static class Node {
            char data;   // Character stored in this node
            Node next;   // Reference (pointer) to the next node

            Node(char data) {
                this.data = data;
                this.next = null;  // New node points to nothing by default
            }
        }

        // =====================================================
        // INNER CLASS — SinglyLinkedList
        // Manages the chain of Node objects.
        // =====================================================
        static class SinglyLinkedList {
            Node head;  // Reference to the first node in the list

            SinglyLinkedList() {
                this.head = null;
            }

            /**
             * Appends a new node at the tail of the list.
             * Traverses to the end and links the new node.
             */
            void append(char data) {
                Node newNode = new Node(data);
                if (head == null) {
                    head = newNode;
                    return;
                }
                Node current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }

            /**
             * Returns a readable string representation of the list.
             * Format: head → n1 → n2 → ... → null
             */
            String display() {
                StringBuilder sb = new StringBuilder("head");
                Node current = head;
                while (current != null) {
                    sb.append(" → ").append(current.data);
                    current = current.next;
                }
                sb.append(" → null");
                return sb.toString();
            }
        }

        // =====================================================
        // PHASE 1 — Build the linked list from a String
        // =====================================================
        static SinglyLinkedList buildList(String word) {
            SinglyLinkedList list = new SinglyLinkedList();
            for (int i = 0; i < word.length(); i++) {
                list.append(word.charAt(i));
            }
            return list;
        }

        // =====================================================
        // PHASE 2 — Find the middle using Fast & Slow Pointers
        //
        // Slow pointer moves 1 step at a time.
        // Fast pointer moves 2 steps at a time.
        // When fast reaches the end, slow is at the middle.
        //
        // For even length "abba" (4 nodes):
        //   Start : slow=a, fast=a
        //   Step 1: slow=b, fast=b  (fast.next.next=null → stop)
        //   Result: slow points to 2nd node → second half starts at slow.next
        //
        // For odd length "civic" (5 nodes):
        //   Start : slow=c, fast=c
        //   Step 1: slow=i, fast=v
        //   Step 2: slow=v, fast=c  (fast.next=null → stop)
        //   Result: slow points to middle 'v' → second half starts at slow.next
        // =====================================================
        static Node findMiddle(Node head) {
            Node slow = head;
            Node fast = head;

            System.out.println("\n--- PHASE 2: Fast & Slow Pointer (Finding Middle) ---");

            while (fast.next != null && fast.next.next != null) {
                System.out.println("  slow → '" + slow.data + "'  |  fast → '" + fast.data + "'");
                slow = slow.next;        // 1 step
                fast = fast.next.next;   // 2 steps
            }
            System.out.println("  slow → '" + slow.data + "'  |  fast → '" + fast.data + "'  (fast reached end)");
            System.out.println("  Middle node : '" + slow.data + "'");

            return slow;  // slow is now at the midpoint
        }

        // =====================================================
        // PHASE 3 — Reverse the second half in-place
        //
        // Uses three pointers: prev, current, next
        // On each step, current.next is redirected to prev,
        // effectively reversing the chain link by link.
        //
        // Reversing  i → e → d → null
        //   Step 1: prev=null, cur=i  →  i → null   |  prev=i, cur=e
        //   Step 2: prev=i,    cur=e  →  e → i       |  prev=e, cur=d
        //   Step 3: prev=e,    cur=d  →  d → e → i   |  prev=d, cur=null
        //   Result: new head = d
        // =====================================================
        static Node reverseList(Node head) {
            Node prev    = null;
            Node current = head;
            Node next;

            System.out.println("\n--- PHASE 3: In-Place Reversal of Second Half ---");

            while (current != null) {
                next         = current.next;  // Save next before overwriting
                current.next = prev;          // Reverse the link
                prev         = current;       // Advance prev
                current      = next;          // Advance current
                System.out.println("  Reversed node '" + prev.data + "'  →  "
                        + "new chain head: '" + prev.data + "'");
            }

            return prev;  // prev is now the head of the reversed list
        }

        // =====================================================
        // PHASE 4 — Compare first half and reversed second half
        // =====================================================
        static boolean compareLists(Node firstHalf, Node secondHalfReversed) {
            Node p1 = firstHalf;
            Node p2 = secondHalfReversed;
            int  step = 1;

            System.out.println("\n--- PHASE 4: Comparing First Half vs Reversed Second Half ---");
            System.out.printf("%-6s %-20s %-20s %-10s%n",
                    "Step", "First Half", "Second Half (rev)", "Match?");
            System.out.println("----------------------------------------------------------");

            boolean isPalindrome = true;

            while (p1 != null && p2 != null) {
                boolean match = (p1.data == p2.data);
                System.out.printf("  %-4d  p1 → '%c'              p2 → '%c'              %s%n",
                        step++, p1.data, p2.data, match ? "✔" : "✘  MISMATCH");
                if (!match) {
                    isPalindrome = false;
                    break;
                }
                p1 = p1.next;
                p2 = p2.next;
            }

            return isPalindrome;
        }

        // =====================================================
        // MAIN METHOD
        // =====================================================
        public static void main(String[] args) {

            // Step 1: Hardcoded string to validate
            String word = "deified";

            System.out.println("Word : \"" + word + "\"");

            // Phase 1: Build the linked list
            System.out.println("\n--- PHASE 1: Building Singly Linked List ---");
            SinglyLinkedList list = buildList(word);
            System.out.println("  " + list.display());

            // Phase 2: Find the middle node using fast & slow pointers
            Node middle = findMiddle(list.head);

            // Phase 3: Reverse the second half in-place
            // Sever the list at the middle — first half ends at middle
            // Second half begins at middle.next
            Node secondHalfHead = middle.next;
            middle.next = null;  // Disconnect first half from second half

            System.out.println("  Second half before reversal : ");
            Node temp = secondHalfHead;
            StringBuilder sb = new StringBuilder("  head");
            while (temp != null) { sb.append(" → ").append(temp.data); temp = temp.next; }
            sb.append(" → null");
            System.out.println(sb);

            Node reversedSecondHalf = reverseList(secondHalfHead);

            System.out.println("  Second half after  reversal : ");
            Node temp2 = reversedSecondHalf;
            StringBuilder sb2 = new StringBuilder("  head");
            while (temp2 != null) { sb2.append(" → ").append(temp2.data); temp2 = temp2.next; }
            sb2.append(" → null");
            System.out.println(sb2);

            // Phase 4: Compare both halves
            boolean isPalindrome = compareLists(list.head, reversedSecondHalf);

            // Step 5: Display final result
            System.out.println("\n--- RESULT ---");
            System.out.println("Original : " + word);

            if (isPalindrome) {
                System.out.println("Result   : \"" + word + "\" IS a palindrome.");
                System.out.println("Reason   : First half and reversed second half matched completely.");
            } else {
                System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
                System.out.println("Reason   : A node mismatch was detected between the two halves.");
            }

            // Step 6: Program exits
        }
}
