package patterns;

class Majority_Element {
    public int majorityElement(int[] nums) {
        /*
        The intuition behind the Moore's Voting Algorithm is based on the fact that if there is a majority element in an array, it will always remain in the lead, even after encountering other elements.
        */
        int majority = 0;
        int candidate = 0;
        int count = 0;

        for(int num : nums){
            if(count == 0)
                candidate = num;
            if(candidate == num)
                count++;
            else
                count--;
        }
        return candidate;
    }
}