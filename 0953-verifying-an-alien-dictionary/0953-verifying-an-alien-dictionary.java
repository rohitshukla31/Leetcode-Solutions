class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];

        for(int i=0; i<26; i++){
            rank[order.charAt(i)-'a'] = i;
        }

        for(int i=0; i<words.length - 1; i++){
            String s1 = words[i];
            String s2 = words[i+1];

            int j=0; 
            while(j<s1.length() && j<s2.length()){
                char c1 = s1.charAt(j);
                char c2 = s2.charAt(j);

                if(c1 != c2){
                    if(rank[c1 - 'a'] > rank[c2 - 'a']){
                        return false;
                    }
                    break;
                }
                j++;
            }

            if(j == s2.length() && s1.length() > s2.length()){
                return false;
            }
        }

        return true;
    }
}