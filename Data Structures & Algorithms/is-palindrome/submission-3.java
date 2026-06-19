class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        if(str.isEmpty())
            return true;
        int n = str.length();
        for(int i=0;i<=n/2;i++){
            if(str.charAt(i) - 'a' != str.charAt(n-i-1) - 'a')
                return false;
        }
        return true;
    }
}
