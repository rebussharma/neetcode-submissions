class Solution {
    /*
        1,2,2,3     t= 5
        hm [0:5, 1:2, 2:2, ]
        hm [5:0, 2:2, 3 ]

        for ( i in nums)
            for (j in nums[i:])
                if nums i + nums j == t
                    return [i, j]

        ===============
        i = 5
        seen = 5
        diff = 7-5 = 2
        if 2 in seen:
            return [indx of 2, indx of 5]
        hashMap with k, v where key being the index and value being the item

    */
    public int[] twoSum(int[] nums, int target) {
        var hm = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            if (hm.containsKey(diff)) {
                return new int[]{hm.get(diff), i};
            }

            hm.put(nums[i], i);
        }

        return new int[]{};
    }
}
