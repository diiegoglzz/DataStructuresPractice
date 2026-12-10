package graph;

import java.util.Arrays;
import java.util.Locale;

import graph.exceptions.ElementNotPresentException;
import graph.exceptions.FullStructureException;

public class MatrixGraph<T> implements BasicGraph<T>, DijkstraGraph<T>, Graph<T>{
	
	static final int INDEX_NOT_FOUND = -1;
	static final double WEIGHT_NOT_FOUND = -1;
	final static double INFINITY = Double.POSITIVE_INFINITY;
	final static int EMPTY = -1;
	final static String NO_PATH = "_NO_PATH_FOUND_TO_";
	private static final double NO_NODES = -1;
	private static final boolean NO_GRAPH = false;

	
	private T[] nodes;
	private boolean[][] edges;
	private double[][] weights;
	private int size;
	private int maxCapacity;
	private double[][] floydCostsA;
	private int[][] floydPathsP;
	private boolean floydUpToDate = false;
	
	/**
	 * Creates an empty graph with a fixed maximum capacity.
	 * 
	 * @param maxCapacity the maximum number of nodes the graph can hold
	 * @throws IllegalArgumentException if maxCapacity is less than or equal to 0
	 */
	@SuppressWarnings("unchecked")
	public MatrixGraph(int maxCapacity) {
		if (maxCapacity <= 0) {
			throw new IllegalArgumentException("Must be bigger than zero.");
		}
		
		this.maxCapacity = maxCapacity;
		this.nodes = (T[]) new Object[maxCapacity];
		this.edges = new boolean[maxCapacity][maxCapacity];
		this.weights = new double[maxCapacity][maxCapacity];
		this.floydCostsA = new double[maxCapacity][maxCapacity];
		this.floydPathsP = new int[maxCapacity][maxCapacity];
	}
	
	/**
	 * This is a private method to be used by the other public methods.
	 * @param element: the element whose index we're looking for
	 * @return the index of the element
	 * @return -1 if the element is not in the nodes array
	 */
	public int getNodeIndex(T element) {
		for (int i = 0; i < size; i++) {
			if (nodes[i].equals(element)) {
				return i;
			}
		}
		
		return INDEX_NOT_FOUND;
	}
	
	/**
	 * Checks that the element is not null
	 * @param element to check if null
	 */
	private void checkNullElement(T element) {
		if (element == null) {
			throw new NullPointerException();
		}
	}
	
	/**
	 * Checks that the element is in the graph 
	 * @param element to check if exists
	 */
	private void checkNoPresentElement(T element) {
		if (getNodeIndex(element) == INDEX_NOT_FOUND) {
			throw new ElementNotPresentException();
		}
	}
	
	/**
	 * 
	 * @param element the element to check it's index
	 * @return the index if valid
	 */
	private int getValidNodeIndex(T element) {
		checkNullElement(element);
		checkNoPresentElement(element);
		
		return getNodeIndex(element);
	}
	
	/**
	 * Checks if the size of the array is in it's max
	 * If it is it throws a FullStructureException
	 */
	private void checkMaxCapacity() {
		if (getSize() == maxCapacity) {
			throw new FullStructureException();
		}
	}
	
	/**
	 * Returns the size
	 * @return the size
	 */
	public int getSize() {
		return size;
	}
	
	/**
	 * Returns the adjacency matrix of the graph.
	 * 
	 * @return the matrix of edges (row = origin, column = destination)
	 */
	public boolean[][] getEdges(){
		return edges;
	}
	
	/**
	 * Returns the matrix of weights of the graph.
	 * 
	 * @return the matrix of weights (row = origin, column = destination)
	 */
	public double[][] getWeights(){
		return weights;
	}
	

	/**
	 * Returns the maximum number of nodes the graph can hold.
	 * 
	 * @return the maximum capacity
	 */
	public int getCapacity() {
		return maxCapacity;
	}
	
	/**
	 * Returns true if the element exists, false otherwise
	 * @param element the element to check if exists
	 * @return true if the element exists
	 * @return false if it doesn't
	 */
	public boolean existsNode(T element) {
		checkNullElement(element);
		
		if (getNodeIndex(element) != -1) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 
	 * @param originElement the origin element
	 * @param destinationElement the destination element
	 * @return true if exists
	 * @return false if it doesn't
	 */
	public boolean existsEdge(T originElement, T destinationElement) {
		checkNullElement(originElement);
		checkNullElement(destinationElement);
		
		int originIndex = getNodeIndex(originElement);
		int destIndex = getNodeIndex(destinationElement);
		
		if (originIndex == -1 || destIndex == -1) {
			return false;
		}
		
		return edges[originIndex][destIndex];
	}
	
	/**
	 * 
	 * @param originElement the origin element
	 * @param destinationElement the destination element
	 * @return the weight if exists
	 * @return -1 if it doesn't
	 */
	public double getWeight(T originElement, T destinationElement) {
		/*checkNullElement(originElement);
		checkNullElement(destinationElement);
		
		checkNoPresentElement(originElement);
		checkNoPresentElement(destinationElement); */
		
		getValidNodeIndex(destinationElement);
		getValidNodeIndex(originElement);

		int originIndex = getNodeIndex(originElement);
		int destIndex = getNodeIndex(destinationElement);
		
		if (weights[originIndex][destIndex] != 0) {
			return weights[originIndex][destIndex];
		}
		
		return  WEIGHT_NOT_FOUND;
	}
	
	/**
	 * Adds a node to the graph.
	 * 
	 * @param element The element to add as a node
	 * @return {@code true} if the node was successfully added, {@code false} if the
	 *         node already exists
	 * @throws NullPointerException   if the element is null
	 * @throws FullStructureException if the graph has reached its maximum capacity
	 */
	public boolean addNode(T element) {
		checkNullElement(element);
		checkMaxCapacity();
		
		if (getNodeIndex(element) != INDEX_NOT_FOUND) {
			return false;
		}
		else {
			nodes[size] = element;
			for (int i = 0; i < size; i++) {
				edges[size][i] = false;
				edges[i][size] = false;
				weights[size][i] = 0.0;
				weights[i][size] = 0.0;
			}
			edges[size][size] = false;
			weights[size][size] = 0.0;
			
			size++;
			
			floydUpToDate = false;
			
			return true;
		}
		
	}
	
	/**
	 * Adds a directed edge with a specified weight between two nodes.
	 * 
	 * @param originElement      The origin node of the edge
	 * @param destinationElement The destination node of the edge
	 * @param weight             The weight of the edge
	 * @return {@code true} if the edge was successfully added, {@code false} if the
	 *         edge already exists
	 * @throws NullPointerException       if either element is null
	 * @throws IllegalArgumentException   if the weight is less than or equal to 0
	 * @throws ElementNotPresentException if either node doesn't exist in the graph
	 */
	public boolean addEdge(T originElement, T destinationElement, double weight) {
		if (weight <= 0) {
			throw new IllegalArgumentException();
		}
		
		int originIndex = getValidNodeIndex(originElement);
		int destIndex = getValidNodeIndex(destinationElement);
		
		
		if (edges[originIndex][destIndex] == true) {
			return false;
		}
		else {
			edges[originIndex][destIndex] = true;
			weights[originIndex][destIndex] = weight;
			floydUpToDate = false;
			return true;
		}
	}

	/**
	 * Removes a node from the graph. Removing a node also removes all edges
	 * connected to it.
	 * 
	 * @param element The element to remove
	 * @return {@code true} if the node was successfully removed, {@code false} if
	 *         the node doesn't exist
	 * @throws NullPointerException if the element is null
	 */
	@Override
	public boolean removeNode(T element) {
		checkNullElement(element);
		int ind = getNodeIndex(element);
		if (ind == -1) {
			return false;
		}
		
			size--;
			
			if (ind != size) {
				nodes[ind] = nodes[size]; // the last element to the position of the removed one
				for (int i = 0; i <size; i++) {
					edges[ind][i] = edges[size][i];
					edges[i][ind] = edges[i][size];
					weights[ind][i] = weights[size][i];
					weights[i][ind] = weights[i][size];
				}
				edges[ind][ind] = edges[size][size]; // self-edge value of the last element to the position of the removed one
				weights[ind][ind] = weights[size][size];
			}
			
			nodes[size] = null;
			floydUpToDate = false;
			return true;
	}

	/**
	 * * Removes a directed edge between two nodes.
	 * 
	 * @param originElement      The origin node of the edge
	 * @param destinationElement The destination node of the edge
	 * @return {@code true} if the edge was successfully removed, {@code false} if
	 *         the edge doesn't exist
	 * @throws NullPointerException       if either element is null
	 * @throws ElementNotPresentException if either node doesn't exist in the graph
	 */
	@Override
	public boolean removeEdge(T originElement, T destinationElement) {
		int originIndex = getValidNodeIndex(originElement);
		int destIndex = getValidNodeIndex(destinationElement);
				
		if (edges[originIndex][destIndex] == false) {
			return false;
		}
		else {
			edges[originIndex][destIndex] = false;
			weights[originIndex][destIndex] = 0.0;
			floydUpToDate = false;
			return true;
		}
	}

	/**
	 * Checks if a node is a source node: it has at least one outgoing edge
	 * and no ingoing edges.
	 * 
	 * @param element The element to check
	 * @return {@code true} if the node is a source node, {@code false} otherwise
	 * @throws NullPointerException       if the element is null
	 * @throws ElementNotPresentException if the node doesn't exist in the graph
	 */
	@Override
	public boolean isSourceNode(T element) {
		int ind = getValidNodeIndex(element);
		
		boolean hasOutgoing = false;
		
		for (int i = 0; i < size; i++) {
			if(edges[i][ind]) {
				return false;
			}
			
			if(edges[ind][i]) {
				hasOutgoing = true;
			}
		}
		return hasOutgoing;
	}
	
	/**
	 * Checks if a node is a grain (sink) node: it has at least one ingoing edge
	 * and no outgoing edges.
	 * 
	 * @param element The element to check
	 * @return {@code true} if the node is a grain node, {@code false} otherwise
	 * @throws NullPointerException       if the element is null
	 * @throws ElementNotPresentException if the node doesn't exist in the graph
	 */
	@Override
	public boolean isGrainNode(T element) {
		int ind = getValidNodeIndex(element);
		
		boolean hasIngoing = false;
		
		for (int i = 0; i < size; i++) {
			if(edges[ind][i]) {
				return false;
			}
			
			if(edges[i][ind]) {
				hasIngoing = true;
			}
		}
		return hasIngoing;
	}
	
	/**
	 * Checks if a node is isolated: it has neither ingoing nor outgoing edges.
	 * 
	 * @param element The element to check
	 * @return {@code true} if the node is isolated, {@code false} otherwise
	 * @throws NullPointerException       if the element is null
	 * @throws ElementNotPresentException if the node doesn't exist in the graph
	 */
	@Override
	public boolean isIsolated(T element) {
		int ind = getValidNodeIndex(element);
		
		for (int i = 0; i < size; i++) {
			if(edges[ind][i] || edges[i][ind]) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Returns a text representation of the graph: the nodes array, the edges
	 * matrix and the weights matrix.
	 * 
	 * @return the formatted representation of the graph
	 */
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();

	    // Nodes array
	    sb.append("Nodes: [");
	    for (int i = 0; i < size; i++) {
	        sb.append(nodes[i]);
	        if (i < size - 1) {
	            sb.append(", ");
	        }
	    }
	    sb.append("]\n\n");

	    // Edges matrix
	    sb.append("Edges (row = origin, column = destination):\n");
	    appendHeader(sb);
	    for (int i = 0; i < size; i++) {
	        sb.append(String.format("%5s |", nodes[i]));
	        for (int j = 0; j < size; j++) {
	            sb.append(String.format("%7s", edges[i][j] ? "true" : "false"));
	        }
	        sb.append("\n");
	    }

	    // Weights matrix
	    sb.append("\nWeights (row = origin, column = destination):\n");
	    appendHeader(sb);
	    for (int i = 0; i < size; i++) {
	        sb.append(String.format("%5s |", nodes[i]));
	        for (int j = 0; j < size; j++) {
	        	sb.append(String.format("%7s",
	        	        edges[i][j] ? String.format(Locale.ROOT, "%.1f", weights[i][j]) : "-"));
	        }
	        sb.append("\n");
	    }

	    return sb.toString();
	}

	/**
	 * Appends the header row (the node names as columns) used when printing
	 * the matrices in toString.
	 * 
	 * @param sb the StringBuilder where the header is appended
	 */
	private void appendHeader(StringBuilder sb) {
	    sb.append("      |");
	    for (int j = 0; j < size; j++) {
	        sb.append(String.format("%7s", nodes[j]));
	    }
	    sb.append("\n");
	}
	
	/**
	 * Runs Dijkstra's algorithm from the given node and returns the resulting
	 * costs (D) and paths (P) arrays.
	 * 
	 * @param element The starting node
	 * @return the object holding the Dijkstra costs and paths arrays
	 * @throws NullPointerException       if the element is null
	 * @throws ElementNotPresentException if the node doesn't exist in the graph
	 */
	public DijkstraDataClass dijkstra(T element) {
		int startingIndex = getValidNodeIndex(element); //aqui ya se hacen las comprobaciones
		
		DijkstraDataClass dijkstra = new DijkstraDataClass(size, weights, startingIndex);
		
		boolean[] visitedPivotsS = new boolean[size];
		visitedPivotsS[startingIndex] = true;
		
		double[] costsD = dijkstra.getDijkstraCostsD();
		int[] pathsP = dijkstra.getDijkstraPathsP();
		
		int pivot = dijkstra.getPivot(visitedPivotsS, costsD);
		
		while (pivot != DijkstraDataClass.NO_MORE_PIVOTS) {
			visitedPivotsS[pivot] = true;
			
			for (int target = 0; target < size; target++) {
				if (weights[pivot][target] > 0.0) {
					double costToPivot = dijkstra.getDijkstraCostsDValue(pivot);
					double pivotToTargetCost = weights[pivot][target];
					double newCost = costToPivot + pivotToTargetCost;
					
					if (newCost < costsD[target]) {
						costsD[target] = newCost;
						pathsP[target] = pivot;
					}
				}
			}
			pivot = dijkstra.getPivot(visitedPivotsS, costsD);
		}
		return dijkstra;
	}

	/**
	 * Returns the minimum cost of the path between two nodes using Dijkstra's
	 * algorithm.
	 * 
	 * @param origin      The origin node
	 * @param destination The destination node
	 * @return the minimum cost from origin to destination
	 * @throws NullPointerException       if either element is null
	 * @throws ElementNotPresentException if either node doesn't exist in the graph
	 */
	public double minimumCostPathDijkstra(T origin, T destination) {
		getValidNodeIndex(origin);
		int destinationIndex = getValidNodeIndex(destination);
		
		DijkstraDataClass dji = dijkstra(origin);

		return dji.getDijkstraCostsD()[destinationIndex];
	}
	
	
	/**
	 * Returns the depth-first traversal of the graph starting at the given node.
	 * Adjacent nodes are visited in increasing index order. Each visited node is
	 * followed by a "-".
	 * 
	 * @param origin The node where the traversal starts
	 * @return the traversal as a String, for example "A-B-C-"
	 * @throws NullPointerException       if the element is null
	 * @throws ElementNotPresentException if the node doesn't exist in the graph
	 */
	public String printDepthFirstTraversal(T origin) {
		int index = getValidNodeIndex(origin);
		
		boolean[] visitedNodes = new boolean[maxCapacity];
		
		return printDepthFirstTraversalRecursive(index, visitedNodes);
	}

	/**
	 * Recursive helper of the depth-first traversal. Marks the node as visited,
	 * adds it to the result and then visits every non-visited adjacent node.
	 * 
	 * @param index        the index of the node being visited
	 * @param visitedNodes the array that marks which nodes were already visited
	 * @return the traversal of this node and of everything reachable from it
	 */
	private String printDepthFirstTraversalRecursive(int index, boolean[] visitedNodes) {
		String sol = nodes[index] + "-";
		
		visitedNodes[index] = true;
		
		for (int i = 0; i < size; i++) {
			if (edges[index][i] && !visitedNodes[i]) {
				sol += printDepthFirstTraversalRecursive(i, visitedNodes);
			}
		}
		
		return sol;
	}
	
	/**
	 * Initializes the Floyd matrices. The costs matrix gets the weight of each
	 * edge, INFINITY where there is no edge and 0 in the diagonal. The paths
	 * matrix is filled with EMPTY.
	 */
	private void initializeFloydMatrices() {
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				floydPathsP[i][j] = EMPTY;
				if (edges[i][j]) {
					floydCostsA[i][j] = weights[i][j];
				}else {
					floydCostsA[i][j] = INFINITY;
				}
			}
			floydCostsA[i][i] = 0;
		}
	}

	
	/**
	 * Runs Floyd's algorithm, calculating the minimum cost between every pair of
	 * nodes (matrix A) and the pivot used for each of those paths (matrix P).
	 * 
	 * @return {@code true} if the algorithm was executed, {@code false} if the
	 *         graph is empty
	 */
	@Override
	public boolean floyd() {
		if (size == 0) {
			return false;
		}
		
		initializeFloydMatrices(); // init the matrices
		
		for (int pivot = 0; pivot < size; pivot++) {
			for (int origin = 0; origin < size; origin++) {
				for (int destination = 0; destination < size; destination++) {
					
					double currentCost = floydCostsA[origin][destination];
					double originToPivot = floydCostsA[origin][pivot];
					double pivotToDestination = floydCostsA[pivot][destination];
					
					double newCost = originToPivot + pivotToDestination;
					
					if (newCost < currentCost) {
						floydCostsA[origin][destination] = newCost;
						floydPathsP[origin][destination] = pivot;
					}
				}
			}
		}
		
		floydUpToDate = true;
		return true;
	}

	
	/**
	 * Returns the minimum cost path between two nodes as a String with the
	 * origin, the intermediate nodes and the destination, for example "ABCE".
	 * If Floyd hasn't been calculated yet (or the graph changed), it is
	 * calculated first.
	 * 
	 * @param originElement      The origin node
	 * @param destinationElement The destination node
	 * @return the path, or "origin_NO_PATH_FOUND_TO_destination" if there is no path
	 * @throws NullPointerException       if either element is null
	 * @throws ElementNotPresentException if either node doesn't exist in the graph
	 */
	@Override
	public String printFloydPath(T originElement, T destinationElement) {
		int origIndex = getValidNodeIndex(originElement);
		int destIndex = getValidNodeIndex(destinationElement);
		
		if (!floydUpToDate) {
			floyd();
		}
		
		double path = floydCostsA[origIndex][destIndex];
		
		if (path == INFINITY) {
			return nodes[origIndex] + NO_PATH + nodes[destIndex];
		}else {
			return nodes[origIndex] + floydIntermediates(origIndex, destIndex) + nodes[destIndex];
		}
		
	}

	/**
	 * Returns the minimum cost between two nodes using Floyd's algorithm. If
	 * Floyd hasn't been calculated yet (or the graph changed), it is calculated
	 * first.
	 * 
	 * @param originElement      The origin node
	 * @param destinationElement The destination node
	 * @return the minimum cost, or INFINITY if there is no path
	 * @throws NullPointerException       if either element is null
	 * @throws ElementNotPresentException if either node doesn't exist in the graph
	 */
	@Override
	public double minimumCostPathFloyd(T originElement, T destinationElement) {
		if (!floydUpToDate) {
			floyd();
		}
		int origIndex = getValidNodeIndex(originElement);
		int destIndex = getValidNodeIndex(destinationElement);
		
		return floydCostsA[origIndex][destIndex];
	}

	/**
	 * Returns the Floyd costs matrix (A).
	 * 
	 * @return the matrix with the minimum cost between every pair of nodes
	 */
	public double[][] getFloydCostsA() {
		return floydCostsA;
	}

	/**
	 * Returns the Floyd paths matrix (P).
	 * 
	 * @return the matrix with the pivot of each path, or EMPTY if there is none
	 */
	public int[][] getFloydPathsP() {
		return floydPathsP;
	}
	
	/**
	 * Recursive helper of printFloydPath. Returns only the nodes that are
	 * between the origin and the destination, not including them.
	 * 
	 * @param i the index of the origin node
	 * @param j the index of the destination node
	 * @return the intermediate nodes of the path, or an empty String if there are none
	 */
	private String floydIntermediates(int i, int j) {
		int k = floydPathsP[i][j];
		if (k == EMPTY) {
			return ""; // si no hay intermedios se devuelve cadena vacía
		}else {
			return floydIntermediates(i, k) + nodes[k] + floydIntermediates(k, j);
		}
	}
	
	public double getCostBalance(T element) {
		int index = getValidNodeIndex(element);
		
		double sumOut = 0.0;
		double sumIn = 0.0;
		
		for (int i = 0; i < size; i++) {
			if (edges[index][i]) { //not needed because if it's false weight = 0
				sumOut += weights[index][i];
			}
			if (edges[i][index]) { // same as before
				sumIn += weights[i][index];
			}
		}
		
		return (sumOut - sumIn);
	}
	
	public double getAverageCostBalance() {
		if (size == 0) {
			return NO_NODES;
		}
		
		double total = 0.0;
		for (int i = 0; i < size; i++) {
			total += getCostBalance(nodes[i]);
		}
		
		return total/size;
	}
	
	public boolean isStronglyConnected() {
		if (size == 0) {
			return NO_GRAPH;
		}
		
		if (!floydUpToDate) {
			floyd();
		}
		
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				if (floydCostsA[i][j] == INFINITY) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	public double getEccentricity(T element) {
		int index = getValidNodeIndex(element);
		
		if (!floydUpToDate) {
			floyd();
		}
		
		double max = floydCostsA[index][0];
		
		for (int i = 1; i < size; i++) {
			if (floydCostsA[index][i] > max) {
				max = floydCostsA[index][i];
			}
		}
		return max;
	}
	
	public T getCentroid() {
		double lowest = INFINITY;
		T lowestT = null;
		
		for (int i = 0; i < size; i++) {
			if (getEccentricity(nodes[i]) < lowest) {
				lowest = getEccentricity(nodes[i]);
				lowestT = nodes[i];
			}
		}
		
		return lowestT; 
	}
		
	
	
	public double[][] getUndirectedWeights(){
		double[][] copy = new double[maxCapacity][maxCapacity];
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				copy[i][j] = weights[i][j];
			}
		}
		
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				if (copy[i][j] == 0.0 && copy[j][i] != 0.0) {
					copy[i][j] = copy[j][i];
				}else if (copy[j][i] == 0.0 && copy[i][j] != 0.0) {
					copy[j][i] = copy[i][j];
				}
				
				if (copy[i][j] < copy[j][i]) {
					copy[j][i] = copy[i][j];
				} else {
					copy[i][j] = copy[j][i];
				}
			}
		}
		
		return copy;
	}
	
	public double prim1(T element) {
		int index = getValidNodeIndex(element);
		double[][] treeWeights = getUndirectedWeights();
		double[] cost = new double[size];
		Arrays.fill(cost, INFINITY);
		int[] parent = new int[size];
		Arrays.fill(parent, EMPTY);
		boolean[] included = new boolean[size];
		
		cost[index] = 0.0;
		
		for (int count = 0; count < size; count++) {

		    int u = EMPTY;
		    double min = INFINITY;
		    for (int i = 0; i < size; i++) {
		        if (!included[i] && cost[i] < min) {
		            min = cost[i];
		            u = i;
		        }
		    }

		    if (u == EMPTY) {
		        break;   // no queda ningún nodo alcanzable: grafo no conexo
		    }

		    included[u] = true;

		    for (int v = 0; v < size; v++) {
		        if (!included[v] && (edges[u][v] || edges[v][u]) && treeWeights[u][v] < cost[v]) {

		            cost[v] = treeWeights[u][v];
		            parent[v] = u;
		        }
		    }
		}
		
		double finalCost = 0.0;
		for (double c : cost) {
			finalCost += c;
		}
		
		return finalCost;
	}
	
	public double prim2(T element) {
	    // 1. validar el nodo inicial y obtener su índice
		int index = getValidNodeIndex(element);
	    // 2. matriz no dirigida en una variable local
		double[][] treeWeights = getUndirectedWeights();
	    // 3. boolean[] included (tamaño size), y marcar el inicial como incluido
		boolean[] included = new boolean[size];
		included[index] = true;
	    // 4. double total = 0.0
		double total = 0.0;

		for (int count = 0; count < size - 1; count++) {   // repite los pasos

		    double minWeight = INFINITY;   // se reinicia en cada paso
		    int bestNode = EMPTY;

		    for (int i = 0; i < size; i++) {        // busca la arista
		        for (int j = 0; j < size; j++) {
		            if (included[i] && 
		            	!included[j] &&
		            	(edges[i][j] || edges[j][i]) &&
		            	treeWeights[i][j] < minWeight) {
		            	minWeight = treeWeights[i][j];
		            	bestNode = j;
		            }
		        }
		    }
		    if (bestNode == EMPTY) {
		    	break;
		    }
		    
		    included[bestNode] = true;
		    
		    total += minWeight;
		}

	    return total;
	}
}