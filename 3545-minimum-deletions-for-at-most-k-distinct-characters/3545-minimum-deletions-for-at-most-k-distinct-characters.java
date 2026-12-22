class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }

        Arrays.sort(freq);
        ArrayList<Integer> list=new ArrayList<>();
        int size = 0;
        for(int i=0; i<26; i++){
            if(freq[i]!= 0){
                size++;
                list.add(freq[i]);
            }
        }

        //int i=0;
        int cnt = 0;

        while(size>k){
            cnt += list.remove(0);
            size--;
        
        }
        return cnt;
    }
}