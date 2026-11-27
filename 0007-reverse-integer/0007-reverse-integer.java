class Solution {
public int reverse(int x) {
    int reverseNumber = 0;

    while (x != 0) {
        int digit = x % 10;

        if (reverseNumber > Integer.MAX_VALUE / 10 ||
        (reverseNumber == Integer.MAX_VALUE /10 && digit > 7)) {
            return 0;
        }
        if (reverseNumber < Integer.MIN_VALUE / 10 ||
        (reverseNumber == Integer.MIN_VALUE /10 && digit < -8)) {
            return 0;
        }
        
        reverseNumber = reverseNumber * 10 + digit;
        x /= 10;
    }

    return reverseNumber;
    }
}