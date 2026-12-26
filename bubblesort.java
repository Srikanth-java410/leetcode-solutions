package dsa;

import java.util.*;
class BubbleSort {

  public int[] arr(int[] nums)
  {
    for(int i=0;i<nums.length-1;i++)
      {
        for(int j=i+1;j<nums.length;j++)
          {
            if(nums[j]<nums[i])
            {
              int temp=nums[i];
              nums[i]=nums[j];
              nums[j]=temp;
            }
          }
      }
    return nums;
  }
  
  
}

public class BubbleSortNotLeetcodeProblem{
  public static void main(String[] args) {
    int Sorted[] =new BubbleSort().arr(new int[]{2,43,1,0,354,56,45,23,34,34,534,4,34,2,43,1,0,354,56,45,23});
    System.out.println(Arrays.toString(Sorted));
  }
}