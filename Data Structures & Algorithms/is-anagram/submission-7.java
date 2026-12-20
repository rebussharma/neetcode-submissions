class Solution {
    /*
        racecar:
            r:2, a:2, c:2, e:1
        carrace:

        jar/jam

        hm1 == hm2
    */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        var hm = new HashMap<Character, Integer>();
        for (char c: s.toCharArray()){ // r
            int v = hm.getOrDefault(c, 0); //0
            hm.put(c, ++v); // r: 1, a:1, c:1, e: 1
        }

        for (char c: t.toCharArray()){
            int v = hm.getOrDefault(c, 0);
            if (v == 0) return false;
            hm.put(c, --v);
        }

        for (int v: hm.values()){
            if (v != 0) return false;
        }

        return true;
    }
}
