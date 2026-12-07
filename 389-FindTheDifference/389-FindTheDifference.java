// Last updated: 07/12/2026, 11:29:10


class Solution {
    public char findTheDifference(String s, String t) {

        ArrayList<Character> list = new ArrayList<>();

        for (char ch : s.toCharArray()) {
            list.add(ch);
        }

        for (char ch : t.toCharArray()) {
            if (list.contains(ch)) {
                list.remove((Character) ch);
            } else {
                return ch;
            }
        }

        return ' ';
    }
}