class Matrix{

     public int findTarget(int[][] nums)
    {
        int ans=0;
      for(int i=0;i<nums[0].length;i++)
          {
              for(int j=0;j<nums.length;j++)
                  {
                      System.out.print(nums[j][i]+" ");
                  }
              System.out.println();
          }
        return ans;
    }

    public static void main(String args[])
    {
        Matrix m=new Matrix();
       int value= m.findTarget(new int[][]{{1,2,3},{4,5,6}});
       
    }
}
