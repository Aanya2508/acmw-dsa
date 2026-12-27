// Problem: reverse-string
// Approach:
/* I used two pointers, one starting at the beginning and the other at the end of the character array.
I swapped the characters at these positions using a temporary  variable, then moved left forward and right backward.
I repeated this until the pointers met or crossed.
*/
// Time: O(n)
// Space: O(1)
import java.util.*;
class Solution 
{
    public boolean isPalindrome(String s) 
  {
        s = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        while (left < right) 
        {
            if (!Character.isLetterOrDigit(s.charAt(left)))
                left++;
            else if (!Character.isLetterOrDigit(s.charAt(right)))
                right--;
            else 
            {
                if (s.charAt(left) != s.charAt(right)) 
                    return false;
                left++;
                right--;
            }
        }
        return true;
    }
}
