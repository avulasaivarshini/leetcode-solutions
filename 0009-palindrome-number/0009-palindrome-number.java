class Solution {
    public boolean isPalindrome(int x) {
       int temp=x;
       int a=0;
       while(temp>0)
       {
        a=a*10+temp%10;
        temp/=10;
       } 
        return (a==x);
    }
}