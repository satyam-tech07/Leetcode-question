class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<>
    //        HashMap<Integer, Integer> map = new HashMap<>();

    // for (int num : nums) {
    //     map.put(num, map.getOrDefault(num, 0) + 1);
    // }

    // for (int num : nums) {
    //     if (map.get(num) > nums.length / 2) {
    //         return num;
    //     }
    // }

    //    return -1; 
    //   int candidate = nums[0];
    // int count = 0;

    // for (int num : nums) {

    //     if (count == 0) {
    //         candidate = num;
    //     }

    //     if (num == candidate) {
    //         count++;
    //     } else {
    //         count--;
    //     }
    // }

    // return candidate;
    int candidate=nums[0];
    int count=0;
    for(int i=0;i<nums.length;i++){
         if(count==0){
            candidate=nums[i];
        }
        if(nums[i]==candidate){
            count++;
        }
        else{
            count--;
        }
        // if(count==0){
        //     candidate=nums[i];
        // }
    }
    return candidate;
    }
    }