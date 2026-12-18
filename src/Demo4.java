import java.util.*;
public class Demo4 {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"sai");
		s.put(102,"sri");
		s.put(103,"sweety");
		System.out.println(s);
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("sai"));
		System.out.println(s.size());
		s.remove(103);
		System.out.println(s);
	}
	}

