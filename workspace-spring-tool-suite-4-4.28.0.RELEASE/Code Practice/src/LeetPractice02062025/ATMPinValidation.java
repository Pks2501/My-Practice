package LeetPractice02062025;
public class ATMPinValidation {

    public static int validatePin(String pin) {
        // Rule 1 & 2 & 6: Check if it's all digits and either 4 or 6 in length
        if (!pin.matches("\\d+")) {
            return 0; // Contains non-digit characters
        }

        if (!(pin.length() == 4 || pin.length() == 6)) {
            return 1; // Invalid length
        }

        // Rule 3: Check for all identical digits
        if (pin.chars().distinct().count() == 1) {
            return 1; // All characters are the same
        }

        // Rule 4: Check for ascending order
        if (isAscending(pin)) {
            return 3;
        }

        // Rule 5: Check for descending order
        if (isDescending(pin)) {
            return 4;
        }

        // Rule 6: Check for commonly used PINs
        if (isCommonPin(pin)) {
            return 1; // Considered invalid
        }

        return 2; // Passed all checks
    }

    private static boolean isAscending(String pin) {
        for (int i = 0; i < pin.length() - 1; i++) {
            if (pin.charAt(i + 1) - pin.charAt(i) != 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean isDescending(String pin) {
        for (int i = 0; i < pin.length() - 1; i++) {
            if (pin.charAt(i) - pin.charAt(i + 1) != 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean isCommonPin(String pin) {
        String[] commonPins = { "0000", "1234", "4321", "1111", "2222", "9999", "1212", "2580", "0852" };
        for (String common : commonPins) {
            if (common.equals(pin)) {
                return true;
            }
        }
        return false;
    }

    // Example usage
    public static void main(String[] args) {
        System.out.println(validatePin("1234")); // 3 - ascending
        System.out.println(validatePin("4321")); // 4 - descending
        System.out.println(validatePin("1111")); // 1 - invalid (all same)
        System.out.println(validatePin("12a4")); // 0 - non-digit
        System.out.println(validatePin("12345")); // 1 - invalid length
        System.out.println(validatePin("2468")); // 2 - valid
    }
}