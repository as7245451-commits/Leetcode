class Solution {
    public int searchInsert(int[] nums, int target) {
        int start=0,last=nums.length-1,mid=-1,index=-1;
        while(start<=last)
        {mid= start+(last-start)/2;
            if(nums[mid]<target)
        {start=mid+1;
        index=mid+1;}
        if(nums[mid]>target)
        {last=mid-1;
        index=mid;}
if(nums[mid]==target)
return mid;
        }
        return index;
        }

        
    
}