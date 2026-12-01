class Solution {
    public int search(int[] arr, int target) {
        int l = 0 , r = arr.length-1 ; 
        while(l<=r)
        {
            int mid = ((r-l)/2)+l;
            if(arr[mid]==target)    return mid ; 
            else if(arr[mid]<target)    l=mid+1 ; 
            else r=mid-1 ; 
        }
        return -1;
    }
}