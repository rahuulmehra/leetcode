class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0;i<bulbs.size();i++){
            int curr = bulbs.get(i);
            if(arr.contains(curr)){
                
                arr.remove(arr.indexOf(curr));
            }
            else{
             arr.add(curr);
            }
            
        }
        Collections.sort(arr);

        return arr;
    }
}