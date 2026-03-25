import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class FileExceptionDemo {
	public static void readFile(String fileName)
	{
		try
		{
			File file = new File(fileName);
			FileReader fr = new FileReader(file);
			System.out.println("File opened successfully");
		}
		catch(FileNotFoundException e)
		{
			System.out.println("Error: File not Found!");
		}
	}
	public static void main(String[]args)
	{
		readFile("test.txt");
	}
}
