package agent;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ArrayList;

public class RINGwars_9838970_Mehrtash_Hamid_Reza {
	public static void main(String[] args) {
		final String STEPNO = args[0];
		final String NAME = args[1];   //Folder

		/*  Variablen, die den aktuellen Spielzustand beschreiben  */
		final int NOOFKNOTS;
		int newFernies;
		final int MAXFERNIES;
		ArrayList<Integer> knots;
		ArrayList<String> owner;
		
		
		/************************* Lese step# Datei aus Verzeichnis: NAME	***********************************/
		ReadStep stepFiles = new ReadStep(NAME, STEPNO);			
		newFernies = stepFiles.getNewFernies();
		MAXFERNIES = stepFiles.getMaxFernies();
		knots = stepFiles.getKnots();
		System.out.println();
		for(Integer fer : knots) {			
			System.out.print(fer + " ");
		}
		System.out.println();
		owner = stepFiles.getOwner();
		for(String own : owner) {			
			System.out.print(own + " ");
		}
		System.out.println();
		System.out.println(newFernies);
		System.out.println(MAXFERNIES);
		System.out.println();
	
		/*************** Erzeuge Spielzug ************************/
			
			/* Variablen, die den Zug beschreiben  */
		//nutze hier (ggf. bei beiden)  Filter mit Lambda Ausdruck
		int noOfFernies = 0;
		for(int fernie : knots) {
			// if()
		}
		
		int visibility = -1;
			
		//Berechne Anzahl der eigenen Fernies im Sichtbarkeitsbereich und den Sichtbarkeitsbereich ==== 0 bedeutet ???

			
		/********************** Schreibe Spielzug in move.txt Datei in Verzeichnis: Name ***********************/
	
			/* Variablen, die die MoveDatei beschreiben */
		
		WriteMove move = new WriteMove(NAME);
		StringBuilder ops = new StringBuilder();
		int fernieNow = Integer.parseInt(STEPNO) % 19;
		ops.append(fernieNow + "," + newFernies + "\n");
		
			
		move.write(ops.toString());
	
		
	}
}
