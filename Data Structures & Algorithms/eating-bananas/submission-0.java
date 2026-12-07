class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int left = 1;
        int right = 0;

        for (int i : piles) {
            right = Math.max(right, i);
        }

        int ans = right;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(eat(mid, piles, h)){
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public boolean eat(int mid, int nums[], int h){
        long time = 0;

        for(int i : nums){
            time += (i + mid - 1L) / mid;
        }

        return time <= h;
    }
}
