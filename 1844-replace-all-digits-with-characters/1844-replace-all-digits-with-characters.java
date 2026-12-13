class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length()-1; i += 2){
            sb.append(s.charAt(i));
            char ch = (char)((s.charAt(i) - 'a')+(s.charAt(i+1)-'0')+'a');
            sb.append(ch);
        }
        if(s.length()%2 != 0){
            sb.append(s.charAt(s.length()-1));
        }
        return sb.toString();

    }
}