public class RecursivePatternLab {
    public static boolean matchesPattern(String str) {
// TODO: Implement recursively

        ///  Base case : check TRUE cases
        if (str.isEmpty()) {
            return true; // the string is empty
        }
        if (str.length() == 1) {
            return true; // if the length of string has only 1 letter remaining
        }

        /// Recursive step: check FALSE case
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
            return false; // First and last don’t match -> fail immediately
        }

        return matchesPattern(str.substring(1, str.length() - 1));
        // call back method
        // substring --> cut first and last element, and keep elements ínside
        ///  --> method will implement again its function

    }
    public static void main(String[] args) {
        System.out.println(matchesPattern("")); // true
        System.out.println(matchesPattern("a")); // true
        System.out.println(matchesPattern("aba")); // true
        System.out.println(matchesPattern("abba")); // true
        System.out.println(matchesPattern("abcba")); // true
        System.out.println(matchesPattern("abca")); // false
        System.out.println(matchesPattern("abcdcba"));// true
        System.out.println("3+ TEST CASES: ");
        ///  three more outputs (2 true - 1 false):
        System.out.println(matchesPattern("abcdef")); // false
        System.out.println(matchesPattern("ohho")); // true
        System.out.println(matchesPattern("mem")); // true
        System.out.println(matchesPattern("okloolko")); // true
    }
}

/// Why is recursion useful here?
/// Because it helps divide the problem into smaller checking steps until the base case is reached,
/// and it is easier to read