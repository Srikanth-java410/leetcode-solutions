
import java.util.Arrays;
class SelectionSort
  {
  public static int[] selection(int[] nums)
    {
    for(int i=0;i<nums.length-1;i++)
      {
        int val=i;
      int temp=Integer.MAX_VALUE;
        for(int j=i+1;j<nums.length;j++)
          {
            if(nums[j]<nums[val])
            {
              val=j;
            }
            
          }
        temp=nums[i];
        nums[i]=nums[val];
        nums[val]=temp;
      }
      return nums;
    }
  }

class SelectionSortClassNotLeetcodeProblem {
  public static void main(String[] args) {
   int[] sorted= SelectionSort.selection(new int[]{2,5,3,1,22,33,2,3,45,6});
System.out.println(Arrays.toString(sorted));  }
}
