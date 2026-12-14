class Solution {
    public boolean checkValidString(String s) {

        int min = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                min++;
                max++;
            }
            else if (ch == ')') {
                min--;
                max--;
            }
            else {
                // '*' can represent '(', ')' or empty
                min--;
                max++;
            }

            // No possible interpretation can balance the prefix
            if (max < 0) {
                return false;
            }

            // Minimum balance cannot be negative
            min = Math.max(min, 0);
        }

        return min == 0;
    }
}