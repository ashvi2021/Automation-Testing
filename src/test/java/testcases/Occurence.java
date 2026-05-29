package testcases;
import java.util.HashMap;

public class Occurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "Hey this is ashvi gupta";
		str= str.toLowerCase();
		HashMap<Character, Integer> map= new HashMap<Character, Integer>();
		 for(int i = 0; i < str.length(); i++)
	        {
	            char ch = str.charAt(i);

	            if(ch != ' ')
	            {
	                if(map.containsKey(ch))
	                {
	                    map.put(ch, map.get(ch) + 1);
	                }
	                else
	                {
	                    map.put(ch, 1);
	                }
	            }
	        }

	        System.out.println(map);
	}

}
