import java.util.HashMap;

public class OPtimal_Anagram{
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagarame";
        System.out.println(anagram_method(s,t));
    }
    public static char anagram_method(String s, String t){
        HashMap <Character,Integer> x=new HashMap<>();


        for(int i=0;i<s.length();i++){
            x.put(s.charAt(i),x.getOrDefault(s.charAt(i),0)+1);
            
        }
        for(int i=0;i<t.length();i++){
            if(!x.containsKey(t.charAt(i))){
                return t.charAt(i);
            }
        }
        return ' ';
        
    }
}