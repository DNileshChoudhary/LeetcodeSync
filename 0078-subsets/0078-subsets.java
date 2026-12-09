class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> tem = new ArrayList<>();
        backtrack(arr,0,tem,res);
        return res; 
    }
    private static void backtrack(int []arr,int idx,List<Integer> tem,List<List<Integer>> res)
    {
        if(idx==arr.length)
        {
            res.add(new ArrayList<>(tem));
            return ; 
        }
        tem.add(arr[idx]);
        backtrack(arr,idx+1,tem,res);
        tem.remove(tem.size()-1);
        backtrack(arr,idx+1,tem,res);
    }
}