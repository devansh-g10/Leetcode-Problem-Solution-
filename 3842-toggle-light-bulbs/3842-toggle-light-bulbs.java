class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for (int x : bulbs) {
            if (set.contains(x)) {
                set.remove(x);
            } else {
                set.add(x);
            }
        }

        return new ArrayList<>(set);
    }
}