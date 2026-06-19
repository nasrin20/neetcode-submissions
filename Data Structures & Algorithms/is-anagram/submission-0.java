class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        char []aChar = new char[26];
        for(int i=0;i<s.length();i++){
            aChar[s.charAt(i)-'a']++;
        }
        for(int i=0;i<t.length();i++){
            if(aChar[t.charAt(i) - 'a'] - 1 < 0){
                return false;
            }
            aChar[t.charAt(i) - 'a']--;
        }
        return true;
    }
}
