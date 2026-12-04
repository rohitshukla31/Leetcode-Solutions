class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int first=0;
        int last=n-1;
        while(first<=last)
        {
            if(s.charAt(first)==s.charAt(last))
            {
                return first;
            }
            first++;
            last--;
        }
        return -1;
    }
}