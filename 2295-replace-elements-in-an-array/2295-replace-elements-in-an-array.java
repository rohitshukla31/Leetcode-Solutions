class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int[] op: operations){
            int oldOp = op[0];
            int newOp = op[1];

            int idx = map.get(oldOp);

            nums[idx] = newOp;

            map.remove(oldOp);
            map.put(newOp, idx);
        }

        return nums;


        //=======brute force============
        // for(int i=0; i<operations.length; i++){
            
        //     for(int j=0; j<nums.length; j++){
        //         if(operations[i][0] == nums[j]){
        //             nums[j] = operations[i][1];
        //             break;
        //         }
        //     }
        // }
        // return nums;
    }
}