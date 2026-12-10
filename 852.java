852.PEAK INDEX IN A MOUNTAIN ARRAY

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
          
         int l=0,r=arr.length-1,m=0;
         while(l<r)
          {
           m=(l+r)/2;
           if(arr[m]>arr[m+1])
           {
            r=m;
           }
           else
           {
            l=m+1;
           }

          }
          return r;

    }
}