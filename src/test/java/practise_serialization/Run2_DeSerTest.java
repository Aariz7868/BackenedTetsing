package practise_serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class Run2_DeSerTest {
	public static void main(String[] args) throws Throwable {
		FileInputStream fileIn = new FileInputStream("./f.txt");
		ObjectInputStream objIn = new ObjectInputStream(fileIn);
		NFSGame userObj = (NFSGame) objIn.readObject();
		System.out.println(userObj.name);
		System.out.println(userObj.level);
		System.out.println(userObj.score);
		System.out.println(userObj.life);
		
	}

}
