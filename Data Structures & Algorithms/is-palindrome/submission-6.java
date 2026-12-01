class Solution {
    public boolean isPalindrome(String s) {

        StringBuffer sb = new StringBuffer();

        for(char c:s.toCharArray()){

            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }

        }
        int n = sb.length();
        int half = n/2;
        if( n%2 == 0){
            if( sb.substring(0,half).equals( sb.reverse().substring(0,half))) return true;
        }else {
            if( sb.substring(0,half).equals( sb.reverse().substring(0,half))) return true;
        }
        return false;
        
    }
}
