
import java.util.*;

class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {

        List<List<Integer>> result = new ArrayList<>();

        int i = 0;

        while (i < s.length()) {

            int start = i;

            while (i < s.length() && s.charAt(i) == s.charAt(start)) {
                i++;
            }

            if (i - start >= 3) {

                List<Integer> list = new ArrayList<>();

                list.add(start);
                list.add(i - 1);

                result.add(list);
            }
        }

        return result;
    }
}
