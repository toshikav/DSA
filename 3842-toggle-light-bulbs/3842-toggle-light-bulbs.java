class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean light[] = new boolean[101];
        List<Integer> ans = new ArrayList<>();

        for (int i=0; i<bulbs.size(); i++){
            light[bulbs.get(i)] = !light[bulbs.get(i)];
        }

        for (int i=0; i<=100; i++){
            if (light[i]){
                ans.add(i);
            }
        }
        return ans;
 
    }
}