class Solution {
    public boolean isValid(String s) {
        int j=0,i=0,pop=0;
        
        for(i=0;i<s.length();i++){
            if(s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '('){
                j=i;
                pop++;
            }else{
                if(pop<=0){
                    return false;
                }
                if(s.charAt(i) == '}' && s.charAt(j) == '{')
                    {j--;
                    pop--;}
                else if(s.charAt(i) == ']' && s.charAt(j) == '[')
                    {j--;
                    pop--;}
                else if(s.charAt(i) == ')' && s.charAt(j) == '(')
                    {j--;
                    pop--;}
                else
                    return false;
            }
            
        }
        if(pop>0)
            return false;
        return true;
    }
}
