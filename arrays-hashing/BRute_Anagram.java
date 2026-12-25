import java.util.Arrays;
public class BRute_Anagram{

    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(anagram_method(s,t));
    }
    public static boolean anagram_method(String s,String t){
        if(s.length()!=t.length()){
            return false;
        }
        char[] a=s.toCharArray();
        char[] b=t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i=0;i<a.length;i++){
            if(a[i]!=b[i]){
                return false;
        }

            }
        
        return true;


    }
}