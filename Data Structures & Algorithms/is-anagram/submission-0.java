
class Solution {
    public boolean isAnagram(String s, String t) {

        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);

        char[] chart = t.toCharArray();
        Arrays.sort(chart);
        String sortet = new String(chart);

        if (sorted.equals(sortet)) {
            return true;
        }

        return false;
    }
}