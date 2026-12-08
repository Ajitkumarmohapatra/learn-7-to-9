package  readdatafromdiffile;

import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.annotations.Test;

public class readdatafromtextfile 
{
	@Test
	public void readfile() throws Exception
	{
		String path="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\sample1.txt";
//		String data=FileUtils.readFileToString(new File(path));
		String data=Files.readString(Path.of(path));
		System.out.println(data);
	}
}