class Solution {
    public boolean isPalindrome(String s) {
        // String newStr =  s.replaceAll("[^a-zA-Z0-9]","");
        // String reverseStr="";
        // for(int i=newStr.length()-1;i>=0;i--){
        //     reverseStr += newStr.charAt(i);
        // }
        // return reverseStr.equalsIgnoreCase(newStr);

        // alternative solution using stringbuilder
        String newStr= s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        // String reverseStr =  new StringBuilder(newStr).reverse().toString();
        int l=0;int r=newStr.length()-1;
        
        while(l<r){
            if(newStr.charAt(l) != newStr.charAt(r)){
                return false;
            }
            l++;
            r--;
        }

        return true;
       
    }
}
