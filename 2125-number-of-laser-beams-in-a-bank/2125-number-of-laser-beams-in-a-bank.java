class Solution {
    public int numberOfBeams(String[] bank) {
        int prevone = 0;
        int ans = 0;

        for(int i=0; i<bank.length; i++){
            String s = bank[i];
            int cnt = 0;
            for(int j=0; j<s.length(); j++){
                if(s.charAt(j) == '1'){
                    cnt++;
                }
            }
            ans += prevone*cnt;
            if(cnt > 0){
                prevone = cnt;
            }
        }

        return ans;
    }
}