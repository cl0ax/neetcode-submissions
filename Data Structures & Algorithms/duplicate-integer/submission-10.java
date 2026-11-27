class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new SetArray<>();
        for(int num : nums) {
            seen.add(num);
            if( seen.contains(num) ) {
                return true;
            }
        }
        return false; 
    }
}