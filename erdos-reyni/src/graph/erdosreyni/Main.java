package graph.erdosreyni;

import druck.graph.tgf.GraphTGF;
import graph.Graph;
import java.util.Random;

// graph.zufall.Main

public class Main {
    public static void main(String[] args) {
	Random r = new Random();
	Graph g = Erdosreyni.mache(r, 10, 0.1);

	// GraphCSV gcsv = new GraphCSV();
	// System.out.println(gcsv.macheGephiCSV(z.graph));

	System.out.println(GraphTGF.macheGephiTGF(g));	

	// int[][] verteilung = Kanteverteilung.kanteVerteilung(g);
	// String verteilungString = Liste.nehmeStringVonArrayArray(verteilung);
	// System.out.println(verteilungString);	
	
	// System.out.println(Graphdrucker.drucke(z.graph));
    }
}
