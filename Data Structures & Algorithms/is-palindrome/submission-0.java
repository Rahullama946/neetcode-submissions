class Solution {
    public boolean isPalindrome(String s) {
        // String newStr =  s.replaceAll("[^a-zA-Z0-9]","");
        // String reverseStr="";
        // for(int i=newStr.length()-1;i>=0;i--){
        //     reverseStr += newStr.charAt(i);
        // }
        // return reverseStr.equalsIgnoreCase(newStr);

        // alternative solution using stringbuilder
        String newStr= s.replaceAll("[^a-zA-Z0-9]","");
        String reverseStr =  new StringBuilder(newStr).reverse().toString();

        return reverseStr.equalsIgnoreCase(newStr);
       
    }
}
