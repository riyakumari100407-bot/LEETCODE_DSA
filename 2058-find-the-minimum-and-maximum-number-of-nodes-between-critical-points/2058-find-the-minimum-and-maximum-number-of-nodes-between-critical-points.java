class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int first = -1;
        int prev = -1;
        int minDist = Integer.MAX_VALUE;

        int index = 1;
        ListNode curr = head.next;
        ListNode before = head;

        while (curr != null && curr.next != null) {
            if ((curr.val > before.val && curr.val > curr.next.val) ||
                (curr.val < before.val && curr.val < curr.next.val)) {

                if (first == -1) {
                    first = index;
                }

                if (prev != -1) {
                    minDist = Math.min(minDist, index - prev);
                }

                prev = index;
            }

            before = curr;
            curr = curr.next;
            index++;
        }

        if (first == -1 || first == prev) {
            return new int[]{-1, -1};
        }

        return new int[]{minDist, prev - first};
    }
}