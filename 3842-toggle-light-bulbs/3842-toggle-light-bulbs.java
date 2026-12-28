class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
    
        int[] arr = new int[101];
        Arrays.sort(arr);
        for(int i=0; i<bulbs.size(); i++){
            int num = bulbs.get(i);
            arr[num]++;
            
        }
        List<Integer> ans = new ArrayList<>();

        for(int i=1; i<=100; i++){
            if(arr[i]%2 != 0){
                ans.add(i);
            }
        }
        return ans;
    }
}