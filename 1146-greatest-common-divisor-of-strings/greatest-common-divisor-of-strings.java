class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();

        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        while (m != n) {
            if (m > n) {
                m = m - n;
            } else {
                n = n - m;
            }
        }

        String res = "";

        for (int i = 0; i < m; i++) {
            res = res + str1.charAt(i);
        }

        return res;
    }
}