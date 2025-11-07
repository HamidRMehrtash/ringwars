package agent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.ArrayList;

public class ReadStep {

	final String FOLDER;
	final String STEPNO;
	String knots, owner;
	int newFernies;
	int maxFernies;
	
	ArrayList<Integer> knotsWithFernies;
	ArrayList<String> knotsWithOwner;
	
	ReadStep(String agentName, String stepNo) {
		FOLDER = agentName;
		STEPNO = stepNo;
		try {
			FileInputStream stream = new FileInputStream(FOLDER + File.separator + STEPNO + ".txt");					
			InputStreamReader reader = new InputStreamReader(stream);
			BufferedReader buffer = new BufferedReader(reader);
			
			//throw Exception Nullzeile
			knots = buffer.readLine();
		//	System.out.println("Das sind die gelesenen Knoten " + knots);
			owner = buffer.readLine();
		//	System.out.println("Das sind die gelesenen Owner " + owner);
			newFernies = Integer.parseInt(buffer.readLine());
			maxFernies = Integer.parseInt(buffer.readLine());
			buffer.close();
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	//Kopiere die Anzahl der Knoten-Ferries in einen Array
	ArrayList<Integer> getKnots() {
		int pos1 = 0, pos2 = 0;
		knotsWithFernies = new ArrayList<>();
		while(pos2 < knots.length()) {			
			while(pos2 < knots.length() && knots.charAt(pos2) != ',') {
				pos2++;
			}
			knotsWithFernies.add(Integer.parseInt(knots.substring(pos1, pos2)));
			pos1 = ++pos2;
		}
		return knotsWithFernies;
	}
	
	
	//Kopiere die Besitzer der Knoten in einen Array
	ArrayList<String> getOwner(){
		int pos1 = 0, pos2 = 0;
		knotsWithOwner = new ArrayList<String>();
		while(pos2 < owner.length()) {			
			while(pos2 < owner.length() && owner.charAt(pos2) != ',') {
				pos2++;
			}
			knotsWithOwner.add(owner.substring(pos1, pos2));
			pos1 = ++pos2;
		}	
		return knotsWithOwner;
	}
	
	int getMaxFernies(){
		return maxFernies;
	}
	
	int getNewFernies() {
		return newFernies;
	}
}

