
class Solution {
    public boolean isAlienSorted(String[] words, String order) {

        int[] position = new int[26];

        for (int i = 0; i < order.length(); i++) {
            position[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < words.length - 1; i++) {

            String w1 = words[i];
            String w2 = words[i + 1];

            int j = 0;

            while (j < w1.length() && j < w2.length()) {

                if (w1.charAt(j) != w2.charAt(j)) {

                    if (position[w1.charAt(j) - 'a'] >
                        position[w2.charAt(j) - 'a']) {
                        return false;
                    }

                    break;
                }

                j++;
            }

            if (j == w2.length() && j < w1.length()) {
                return false;
            }
        }

        return true;
    }
}
