class Solution {

    void swap(int[] nums,int i,int j){
        int t=nums[i];
        nums[i]=nums[j];
        nums[j]=t;
    }

    void dfs(int ind,int[] nums,List<List<Integer>> res){
        if(ind==nums.length){
            List<Integer> ds=new ArrayList<>();
            for(int i:nums){
                ds.add(i);
            }

            res.add(ds);
            return;
        }

        for(int i=ind;i<nums.length;i++){
            swap(nums,ind,i);
            dfs(ind+1,nums,res);
            swap(nums,ind,i);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
      
        List<List<Integer>> res=new ArrayList<>();
        dfs(0,nums,res);
        return res;
    }
}
