public class Buffer {
    public static void main(String[] args) {
        StringBuffer s=new StringBuffer();
        s.append("hello");
        s.insert(2, "hello");
        System.out.println(s);
    }
}
