package project2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class Reader 
{
	private String filePath;
	private String filename;
	
	public Reader(String filename, String filePath)
	{
		this.filePath = filePath;
		this.filename = filename;
	}

	public String getFilePath() 
	{
		return filePath;
	}

	public void setFilePath(String filePath) 
	{
		this.filePath = filePath;
	}

	public String getFilename() 
	{
		return filename;
	}

	public void setFilename(String filename) 
	{
		this.filename = filename;
	}
	
	public static boolean fileExists(String directory)
	{
		try
		{
			FileReader fstream = new FileReader(directory);
			fstream.close();
			return true;
		}
		catch(Exception error)
		{
			return false;
		}
	}
	
	public ArrayList<String> getList() throws Exception
	{
		String directory = this.filePath + File.separator + this.filename;
		ArrayList<String> list = new ArrayList<String>();
		FileReader fstream = new FileReader(directory);
		BufferedReader out = new BufferedReader(fstream); 
		
		String value = "";
		while(value != null)
		{
			value = out.readLine();
			if(value != null)
			{
				list.add(value);
			}
			
		}
		
		out.close();
		
		return list;
	}	
}
