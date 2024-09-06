package project1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class Writer
{
    // instance variables and attributes	
	private String filePath;
	private String filename;
	
	//constructor
	public Writer(String filePath, String filename)
	{
		this.filePath = filePath;
		this.filename = filename;
	}
	
	//getters and setters
	public String getFilePath()
	{
		return this.filePath;
	}
	public void setFilePath(String filename)
	{
		this.filePath = filePath;
	}
	public String getFileName()
	{
		return this.filename;
	}
	public void setFileName(String filename)
	{
		this.filename = filename;
	}
	
	//helper method
	private void performWrite(String str, boolean append)
	{
		try
		{
			String directory = this.filePath + File.separator + this.filename;
			File file = new File(directory);
			FileWriter fstream = new FileWriter(file, append);
			BufferedWriter in = new BufferedWriter(fstream);
			in.write(str);
			in.close();
		}
		catch(Exception error)
		{
			error.printStackTrace();
		}
	}
	
	public void writeToFile(String str)
	{
		this.performWrite(str, false);
	}
	
	public void appendToFile(String str)
	{
		this.performWrite(str, true);
	}
	
}
	