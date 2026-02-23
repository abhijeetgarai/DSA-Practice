import java.util.HashMap;
public class HashMap_Intro {

	public static void main(String[] args) {
		HashMap<String,Integer> hm=new HashMap<>();
		hm.put("Abhijeet",90);
		hm.put("Rahul",85);
		hm.put("Piyush",95);
		System.out.println(hm);         //Unordered printing\
		System.out.println(hm.containsKey("Bittu"));
		System.out.println(hm.get("Bittu"));
	}
}
