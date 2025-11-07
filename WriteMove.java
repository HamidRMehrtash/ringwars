package agent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteMove {

	final String FOLDER;
	FileWriter writer;
	BufferedWriter buffer;
	
	WriteMove(String agentName){
		FOLDER = agentName;
		try {			
			writer = new FileWriter(FOLDER + File.separator + "move.txt");
			buffer = new BufferedWriter(writer);
		}catch(IOException e) {
			System.err.println("Folgender fehler beim Erstellen des WriteStreams: " + e.getMessage());
		}
	}
	
	void write(String op){
		try {
			buffer.write(op);
			buffer.close();
		}catch(IOException e) {
			System.err.println("Folgender fehler beim Schreiben der Datei: " + e.getMessage());
		}
	}
}
