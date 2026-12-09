class Solution {
    private static final String[] digitToLetters = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        dfs(digits,0,new StringBuilder(),res);
        return res ; 
    }
    private static void dfs(String digits, int i , StringBuilder sb , List<String> res)
    {
        if(i==digits.length())
        {
            res.add(sb.toString());
            return ; 
        }
        for(char c : digitToLetters[digits.charAt(i)-'0'].toCharArray())
        {
            sb.append(c);
            dfs(digits,i+1,sb,res);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}