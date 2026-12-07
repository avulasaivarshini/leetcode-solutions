class Solution {
    public boolean isPowerOfTwo(int n) {
        int i=n;
        int count=0;
        while(i>1)
        {
            i=i/2;
            count++;
        }
        int ans=(int)Math.pow(2,count);
        if(ans==n)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}