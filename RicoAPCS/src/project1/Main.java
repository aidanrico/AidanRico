package project1;

import java.util.ArrayList;

@SuppressWarnings("unused")
public class Main 
{


	public static void main(String[] args) throws Exception
	{
		/*Writer writer = new Writer("src/project1/", "Test.txt");
		writer.writeToFile("This is awesome!*$"); //writeToFile erases everything on there and only writes that
		writer.appendToFile("This is awesome!*$"); //appendToFile adds onto it 
		writer.appendToFile("Ian is awesome!");
		
		Reader reader = new Reader("src/project1", "Test.txt");
		try 
		{
			ArrayList<String> list = reader.getList();
			System.out.print(list);
			String array[] = new String[10];
			for(int i = 0; i < list.size() - 1; i++)
			{
				String line = list.get(i);
				System.out.println(line);
				array = line.split("*$");
				break;
			}
			
			for (int i = 0; i < array.length; i++) 
			{
				System.out.println(array[i]);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}*/
	
		Cryptic c = new Cryptic();
		String encrypted = c.getCode("D", c.getKeycode().substring(0,1));
		System.out.println(encrypted);
		
		String original = c.getSource(encrypted, c.getKeycode().substring(0,1));
		System.out.println(original);
		
		//Testing Scrambler
		Scrambler scrambler = new Scrambler("HADLET");
		String scrambled = scrambler.scramble();
		String unscrambled = scrambler.unscramble(scrambled);
		
		System.out.println(scrambled); //HLAEDT
		System.out.println(unscrambled); //HADLET
		
	
	}


} 