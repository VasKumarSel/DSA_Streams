package Graph.Representation;

public class Graph_AdjacentMatrix {
    private boolean[][] matrices;
    private int numOfVertices;

    public Graph_AdjacentMatrix(int numOfVertices) {
        matrices = new boolean[numOfVertices][numOfVertices];
        this.numOfVertices = numOfVertices;
    }

    private void addEdge(int l, int r){
        matrices[l][r] = true;
        matrices[r][l] = true; //undirected
    }

    private void removeEdge(int l, int r){
        matrices[l][r] = false;
        matrices[r][l] = false; //undirected
    }

    private void printGraph(){
        System.out.println("Adjacent Matrix::");
        for(int i=0;i<numOfVertices;i++){
            System.out.print(i+" :");
            for(int j=0;j<numOfVertices;j++){
                System.out.print(matrices[i][j] ? "1 " : "0 ");
            }
            System.out.println(" ");
        }
    }

    public static void main(String[] args) {
        Graph_AdjacentMatrix graph = new Graph_AdjacentMatrix(4);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.printGraph();
    }
}


