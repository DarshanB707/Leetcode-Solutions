class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> a = new ArrayList<>();
        for(int i = 0;i<s.length();i++){
            int c = s.charAt(i)-'0';
            if(c>=0 && c<=9){
                if(!a.contains(c)) a.add(c);
            }
        }
        Collections.sort(a);
        if(a.size()<2) return -1;
        return a.get(a.size()-2);
    }
}