class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n=spells.length;
        int m=potions.length;
      
        int ans[]=new int[n];

        for(int k=0;k<n;k++){
            int res=m;
              int low=0;
        int high=potions.length-1;
            
            while(low<=high){
                  
                int mid=low+(high-low)/2;

                if((long) spells[k]*potions[mid]>=success){
                    res=mid;
                    high=mid-1;
                }else{
                    low=mid+1;
                }
                
            }
            ans[k]=m-res;
        }
        return ans;
        
    }
}