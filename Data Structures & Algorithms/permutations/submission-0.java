class Solution {
     List<List<Integer>> res=new ArrayList<>();
    public void dfs(int[] nums,List<Integer> ds,Map<Integer,Integer> map){
        if(ds.size()>=nums.length){
            res.add(new ArrayList<>(ds));
            return ;
        }
       
            for(int j=0;j<nums.length;j++){
                if(map.get(nums[j])==0){
                    map.put(nums[j],1);
                    ds.add(nums[j]);
                    dfs(nums,ds,map);
                    ds.remove(ds.size()-1);
                    map.put(nums[j],0);
                }
            }
        
    }
    public List<List<Integer>> permute(int[] nums) {
        
        
        List<Integer> ds=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>(nums.length);
        for(int i:nums){
            map.put(i,0);
        }
          dfs(nums,ds,map);
          return  res;
        
    }
}
