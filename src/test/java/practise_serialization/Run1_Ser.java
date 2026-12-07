package practise_serialization;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int life;
	
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
	
	
}

public class Run1_Ser {
	public static void main(String[] args) throws Throwable {
		NFSGame user1 = new NFSGame("Aariz", 5, 50000, 3);
		NFSGame user2 = new NFSGame("Anmol", 4, 40000, 2);
		NFSGame user3 = new NFSGame("Ayush", 3, 30000, 1);
		
		FileOutputStream fileOut = new FileOutputStream("./f.txt");
		ObjectOutputStream objOut = new ObjectOutputStream(fileOut);
		objOut.writeObject(user1);
		objOut.writeObject(user2);
		objOut.writeObject(user3);
		System.out.println("===END===");
	}

}
