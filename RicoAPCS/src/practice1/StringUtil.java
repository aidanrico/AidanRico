package practice1;

import java.util.ArrayList;

public class StringUtil {
	
	//a
	public static String apcsReplaceAll(String str, String oldString, String newString) {
		//String search
		String result = new String(str);
		
		for(int i = 0; i < result.length(); i++) {
			String currentString = result.substring(i, i + oldString.length());
			if(currentString.equals(oldString)) {
				result = result.substring(0, i) + newString 
						+ result.substring(i + oldString.length());
			}
		}
		return result;
	}
	
	//b
	public static String replaceNameNickname(String str, ArrayList<Person> people) {
		String result = "";
		
		for(Person person : people) {
			if(result.contains(person.getFirstName())) {
				result = StringUtil.apcsReplaceAll(result, 
						person.getFirstName(), person.getNickName());
			}
		}
		
		return result;
	}
}
