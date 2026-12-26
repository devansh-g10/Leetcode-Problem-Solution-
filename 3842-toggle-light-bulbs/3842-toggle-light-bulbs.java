class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int val : bulbs) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        for (int val : map.keySet()) {
            if (map.get(val) % 2 != 0) {
                ans.add(val);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}