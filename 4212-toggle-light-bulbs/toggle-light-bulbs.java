class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al = new ArrayList<>();
        HashSet<Integer> vis = new HashSet<>();

        for (int i = 0; i < bulbs.size(); i++) {
            int x = bulbs.get(i);

            if (!vis.contains(x)) {
                vis.add(x);
                al.add(x);
            } else {
                vis.remove(x);
                al.remove(Integer.valueOf(x));
            }
        }

        al.sort(null);
        return al;
    }
}