class Solution {
    public int strStr(String haystack, String needle) {
        int i = -1;
        int nLen = needle.length();

        for (int j = 0; j <= haystack.length() - nLen; j++) {
            if (haystack.substring(j, j + nLen).equals(needle)) {
                i = j;
                break;
            }
        }
        return i; // Outside the for-loop so all indices get checked
    }
}
