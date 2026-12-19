class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        // optimize approach
        Map<Character,Integer> sMap = new HashMap<>();
        Map<Character,Integer> tMap = new HashMap<>();

        for(int i=0;i<s.length();i++){
            sMap.put(s.charAt(i),sMap.getOrDefault(s.charAt(i),0)+1);
            tMap.put(t.charAt(i),tMap.getOrDefault(t.charAt(i),0)+1);
        }
        return sMap.equals(tMap);

        // bruteforce approach

        // char[] sArr=new char[s.length()];
        // char[] tArr=new char[t.length()];
        
        // for(int i=0;i<s.length();i++){
        //    sArr[i] = s.charAt(i);
        //    tArr[i] = t.charAt(i);
        // }
        // Arrays.sort(sArr);
        // Arrays.sort(tArr);
        // return Arrays.equals(sArr,tArr);


    }
}
