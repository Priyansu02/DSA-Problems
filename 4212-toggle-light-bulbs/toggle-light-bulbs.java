class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al = new ArrayList<>();
        boolean vis[]=new boolean[101];
        for(int i:bulbs){
            vis[i] = !vis[i];
        }

        for (int i = 1; i <= 100; i++) {
            if(vis[i])al.add(i);
        }

       
        return al;
    }
}