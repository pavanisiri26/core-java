package svpcet;
import java.util.*;
public class Mapinterface {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Siri");
		s.put(102,"Valli");
		s.put(103,"Vandu");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Vandu"));
		System.out.println(s.size());
		s.remove("Siri");
		System.out.println(s);
	}
}
