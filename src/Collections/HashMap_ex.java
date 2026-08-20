package Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMap_ex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		hm.put(101, "nagaveni");
		hm.put(102, "veni");
		hm.put(103, "keshava");
		
		System.out.println(hm);
		
		Set<Map.Entry<Integer, String>> s=hm.entrySet();
		for(Entry<Integer, String> e:s) {
			System.out.println(e.getKey()+ "-" +e.getValue());
		}
		
	}

}
