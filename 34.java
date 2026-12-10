34.FIND LAST AND FIRST POSITION OF ELEMENT IN SORTED ARRAY


class Solution {
    public int[] searchRange(int[] nums, int target) {
         
     int findleft=findleft(nums,target);       
     int findright=findright(nums,target);  
     return new int[]{findleft,findright};     

    }

    public int findleft(int nums[],int target)
    {
        int l=0,r=nums.length-1,m=0,ans=-1;

        while(l<=r)
        {
            m=(l+r)/2;
            if(nums[m]<target)
            {
                l=m+1;
            }
            else if(nums[m]>target)
            {
                r=m-1;
            }
            else
            {
                ans=m;
                r=m-1;
            }
        }
        return ans;
    }

     public int findright(int nums[],int target)
    {
        int l=0,r=nums.length-1,m=0,ans=-1;

        while(l<=r)
        {
            m=(l+r)/2;
            if(nums[m]<target)
            {
                l=m+1;
            }
            else if(nums[m]>target)
            {
                r=m-1;
            }
            else
            {
                ans=m;
                l=m+1;
            }
        }
        return ans;
    }

}   


      