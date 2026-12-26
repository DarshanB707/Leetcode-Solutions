class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> a = new ArrayList<>();
        boolean arr[] = new boolean[101];
        for(int i = 0;i<bulbs.size();i++){
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
        }
        for(int i = 0;i<101;i++){
            if(arr[i]) a.add(i);
        }
        return a;
    }
}