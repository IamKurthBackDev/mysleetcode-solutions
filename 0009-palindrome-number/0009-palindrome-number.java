class Solution {
    public boolean isPalindrome(int x) {

    int temp = x;
    int revrs = 0;
    while (x > 0) {
        int i = x % 10;
        revrs = revrs * 10 + i;
        x /= 10;
    }
    return temp == revrs;
  }
}
