class Solution {
    public int threeSumClosest(int[] nums, int target)
    {
        int len = nums.length;
        Arrays.sort(nums);
        int res = nums[0]+nums[1]+nums[2];
        for(int i=0;i<len-2;i++)
        {
           int l = i+1;
           int r = nums.length-1;
           while(l<r)
           {
                int sum = nums[i]+nums[l]+nums[r];
                if(Math.abs(target-sum) < Math.abs(target-res))
                {
                    res = sum;
                }
                if(sum==target)
                {
                    return target;
                }
                else if(sum<target)
                {
                    l++;
                }
                else
                {
                    r--;
                }
           }
        }
        return res;
    }
}