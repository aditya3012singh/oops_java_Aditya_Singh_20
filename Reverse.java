import java.util.HashSet;

public class Reverse {
    public static void main(String[] args) {
        minWindow("ADOBECODEBANC", "ABC");
    }
    
    
    public static void Reverse(String a){
        String s="";
        for(int i=a.length()-1; i>=0; i--){
            s+=a.charAt(i);
        }
        System.out.println(s);
    }



    public static void minWindow(String s, String t) {
    int left=0, minLen=0;
    HashSet<Character> set1= new HashSet<>();
    HashSet<Character> set2= new HashSet<>();
    for(int i=0; i<t.length(); i++){
        set2.add(t.charAt(i));
    }
    for (int right=0; right<s.length(); right++){
        char c=s.charAt(right);
        while(set1.containsAll(set2)){
            minLen= Math.min(minLen, right-left+1);
            set1.remove(s.charAt(left));
            left++;
        }
        set1.add(c);
    }
    System.out.println(minLen);
}
}
