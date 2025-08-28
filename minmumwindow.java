public class minmumwindow {
    public static void main(String[] args) {
        String s="ADOBECODEBANC", t = "ABC";
        int min=Integer.MAX_VALUE;
        int newmin=Integer.MAX_VALUE;
        int left=0;
        for(int right=0; right<s.length(); right++){
            
            while(left<right && s.substring(left,right).contains(t)){
                left++;
                System.out.println(left);
            }


            min=Math.min(min, right-left+1);
        }
        System.out.println(min);
    }
}
