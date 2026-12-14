33.SEARCH IN ROTATED SORTED ARRAY 


class Solution {
    public int search(int[] nums, int target) {
       int l=0,r=nums.length-1,m=0,ans=-1;

       while(l<r)
       {
        m=(l+r)/2;
        if(nums[m]>nums[r])
        {
            l=m+1;
        }
        else
        {
            r=m;
        }
        
       }
       ans=l;


       l=0;
       r=nums.length-1;
       m=0;
      if(target>=nums[ans] && target<=nums[r])
      {
        l=ans;
      }
      else
      {
        r=ans-1;
      }

       while (l <= r) {

            m = l + (r - l) / 2;

            if (nums[m] == target) {
                return m;
            }
            else if (nums[m] < target) {
                l = m + 1;
            }
            else {
                r = m - 1;
            }
        }
        return -1;
      }
}