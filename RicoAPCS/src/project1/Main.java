package project1;

public class Main 
{

	public static void main(String[] args)
	{
		Writer writer = new Writer("src/project1/","Test.txt");
		writer.writeToFile("This is awesome!\n");
		writer.appendToFile("This is awesome!");
		
	}
}

