class Solution {
    public int firstMissingPositive(int[] nums) {
        int[] fn = Arrays.stream(nums).filter(n -> n > 0).toArray();
        Arrays.sort(fn);
        int t = 1;
        for (int n : fn) {
            if (n == t) {
                t++;
            } else if (n > t) {
                return t;
            }
        }
        
        return t;        
    }
}