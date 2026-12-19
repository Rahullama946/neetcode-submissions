class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mapCount=new HashMap<>();
        
        for(int val:nums){
            mapCount.put(val,mapCount.getOrDefault(val,0)+1); 
        }

        List<List<Integer>> bucket =  new ArrayList<>();
        for(int i=0;i<=nums.length;i++){
            bucket.add(new ArrayList<>());
        }

        for(Map.Entry<Integer,Integer> entry : mapCount.entrySet()){
            int num = entry.getKey();
            int frequency = entry.getValue();
            bucket.get(frequency).add(num);
        }

        int[] result = new int[k];
        int count = 0;
        for(int i = bucket.size()-1;i>0;i--){
            for(int num:bucket.get(i)){
                result[count]=num;
                count++;
                if(count == k){
                    return result;
                }
            }
        }
        return result;




        // approch hashmap + sorting

        // List<Integer> list = new ArrayList<>(mapCount.keySet());
        // list.sort((a,b)->Integer.compare(mapCount.get(b),mapCount.get(a)));
        
        // int[] result=new int[k];
        // for(int i=0;i<k;i++){
        //     result[i]=list.get(i);
        // }
        // return result;


    }
}
