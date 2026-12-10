package graph;

/**
 * @author Nestor
 * @version 2022-23
 * @param <T>
 */
public class DijkstraDataClass {

	final static double INFINITY = Double.POSITIVE_INFINITY;
	final static int NO_PREDECESSOR = -1;
	final static int NO_MORE_PIVOTS = -1;

	int startingNodeIndex;
	double[] dijkstraCostsD;// Dijkstra's D Cost Vector
	int[] dijkstraPathsP; // Dijkstra's P Paths Vector

	public DijkstraDataClass(int nodeNumber, double[][] weights, int startingNodeIndex) {
		this.startingNodeIndex = startingNodeIndex;
		this.dijkstraCostsD = new double[nodeNumber]; // Dijkstra's D Cost Vector
		this.dijkstraPathsP = new int[nodeNumber]; // Dijkstra's P Paths Vector

		for (int i = 0; i < nodeNumber; i++) {
			if (i == startingNodeIndex) {
				this.dijkstraCostsD[i] = 0;
				this.dijkstraPathsP[i] = NO_PREDECESSOR;
			}else if (weights[startingNodeIndex][i] == 0.0) {
				this.dijkstraCostsD[i] = INFINITY;
				this.dijkstraPathsP[i] = NO_PREDECESSOR;
			}else {
				this.dijkstraCostsD[i] = weights[startingNodeIndex][i];
				this.dijkstraPathsP[i] = startingNodeIndex;
			}
			
		}
	}
	
	 int getPivot(boolean[] visitedNodesS, double[] dijkstraCostsD) {
		double lowestCost = INFINITY;
		int lowestIndex = NO_MORE_PIVOTS;
		
		for (int i = 0; i < dijkstraCostsD.length; i++) {
			if (visitedNodesS[i] == false && dijkstraCostsD[i] < lowestCost) {
				lowestCost = dijkstraCostsD[i];
				lowestIndex = i;
			}
		}
		
		return lowestIndex;
	}
	
	

	public int getStartingNodeIndex() {
		return startingNodeIndex;
	}

	public void setStartingNodeIndex(int nodeIndex) {
		this.startingNodeIndex = nodeIndex;
	}

	public double[] getDijkstraCostsD() {
		return dijkstraCostsD;
	}

	public void setDijkstraCostsD(double[] dijkstraCostsD) {
		this.dijkstraCostsD = dijkstraCostsD;
	}

	public int[] getDijkstraPathsP() {
		return dijkstraPathsP;
	}

	public void setDijkstraPathsP(int[] dijkstraPathsP) {
		this.dijkstraPathsP = dijkstraPathsP;
	}

	public void updateDijkstraCostsD(int index, double cost) {
		dijkstraCostsD[index] = cost;
	}

	public void updateDijkstraPathsP(int index, int predecessor) {
		dijkstraPathsP[index] = predecessor;
	}

	public double getDijkstraCostsDValue(int index) {
		return dijkstraCostsD[index];
	}

	public int getDijkstraPathsPValue(int index) {
		return dijkstraPathsP[index];
	}

	@Override
	public String toString() {

		String result = "From " + startingNodeIndex;

		result += "\nTarget node indexes:\t";
		for (int nodeIndex = 0; nodeIndex < dijkstraCostsD.length; nodeIndex++) {
			result += nodeIndex + "\t";
		}

		result += "\nDijkstra Costs D:\t";
		for (double cost : dijkstraCostsD) {
			if (cost == INFINITY) {
				result += "INF\t";
			} else {
				result += cost + "\t";
			}
		}

		result += "\nDijkstra Paths P:\t";
		for (int path : dijkstraPathsP) {
			if (path == NO_PREDECESSOR) {
				result += "-\t";
			} else {
				result += path + "\t";
			}

		}

		return result;
	}

}
