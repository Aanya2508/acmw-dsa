class Solution 
{
    public void reverseString(char[] s) 
    {
        int l1 = 0;
        int l2 = s.length - 1;
        while (l1 < l2) 
        {
            char temp = s[l1];
            s[l1] = s[l2];
            s[l2] = temp;
            l1++;
            l2--;
        }
    }
}
