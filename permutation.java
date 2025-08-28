import java.util.HashMap;

public class permutation {
    public static void main(String[] args) {
        String s1="eidbaoo";
        String s2="ba";
        HashMap<Character, Integer> map1=new HashMap<>();
        for(char c: s1.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }
        HashMap<Character, Integer> map2=new HashMap<>();
        for(char d: s2.toCharArray()){
            map2.put(d, map2.getOrDefault(d, 0) + 1);
        }
        boolean isSubset = true; 
        for (char key : map2.keySet()) {
            int freqInS2 = map2.get(key);
            int freqInS1 = map1.getOrDefault(key, 0);

            if (freqInS1 < freqInS2) {
                isSubset = false;
                break;
            }
        }

        System.out.println("map1: " + map1);
        System.out.println("map2: " + map2);
        System.out.println("Is s2 covered by s1? " + isSubset);

    }
}
