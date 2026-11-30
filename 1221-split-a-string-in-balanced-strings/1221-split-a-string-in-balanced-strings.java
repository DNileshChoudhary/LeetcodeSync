class Solution {
    public int balancedStringSplit(String s) {
        int a = 0 , b = 0 , res = 0 ; 
        for(char c : s.toCharArray())
        {
            if(c=='L')  a++;
            else b++;
            if(a==b)
            {
                a = 0 ; b = 0 ; res++ ; 
            }
        }
        return res ; 
    }
}