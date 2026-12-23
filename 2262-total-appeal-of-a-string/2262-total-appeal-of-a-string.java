class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long appeal = 0;
        for(int i=0; i<s.length(); i++){
            int idx = s.charAt(i) - 'a';
            int lastidx = last[idx];

            appeal += (1L)*(i-lastidx)*(s.length()-i);
            last[idx] = i; 
        }
        return appeal;
    }
}