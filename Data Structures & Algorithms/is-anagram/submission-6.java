class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> sFreqMap = new HashMap<>();
        Map<Character, Integer> tFreqMap = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);

            sFreqMap.put(sChar, sFreqMap.getOrDefault(sChar, 0) + 1);
            tFreqMap.put(tChar, tFreqMap.getOrDefault(tChar, 0) + 1);
        }


        for(char key : sFreqMap.keySet()) {
            if(!sFreqMap.get(key).equals(tFreqMap.getOrDefault(key, 0))) {
                return false;
            }
        }   

        return true;
    }
}
