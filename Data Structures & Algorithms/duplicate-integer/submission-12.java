class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int num : nums) {
            seen.add(num);
            if( seen.contains(num) ) {
                return true;
            }
        }
        return false; 
    }
}