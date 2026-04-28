class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
    String[] vertices = {
    "Liberal Arts" , // 0
    "Student Services" , // 1
    "Health Careers & Sciences ", // 2
    "Health Technologies Center ", // 3
    "Recreation Center", // 4
    "Technology Learning Center", // 5   
    "Business & Technology" , // 6
    "Theatre" // 7
    };
    // 2-Define Edges
    int[][] edges = { // I considered only outdoor paths as edges, so I didn`t connect 1 and 5 for example, even though they are in the same building, because they are connected by indoor paths and I didn`t know if I should consider them.
      {0, 1}, {0, 7},
      {1, 0}, {1, 2}, 
      {2, 1}, {2, 3}, {2, 4},
      {3, 2}, {3, 4},
      {4, 2}, {4, 5}, {4, 3},
      {5, 4}, {5, 6},
      {6, 5}, {6, 7},
      {7, 6}, {7, 0}
      };
      
    // 3. Create the graph (name "graph") using the vertices and edges
    Graph<String> graph = new UnweightedGraph<>(vertices, edges);
    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    UnweightedGraph<String>.SearchTree dfs = graph.dfs(6); 
    // 5. Retrieve and print the search order of the DFS traversal
    java.util.List<Integer> searchOrders = dfs.getSearchOrder();  //as shown in LiveExample from book
   System.out.println(dfs.getNumberOfVerticesFound() +
    " vertices are searched in this DFS order:");
    for (int i = 0; i < searchOrders.size(); i++) {
      System.out.print(graph.getVertex(searchOrders.get(i)) + " ");
    }
    System.out.println();
  
    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    System.out.println("Parent-child relationships:");         
    for (int i = 0; i < searchOrders.size(); i++) {
    int v = searchOrders.get(i);      //set values
    int parent = dfs.getParent(v);    

    if (parent != -1) {
        System.out.println("parent of " + graph.getVertex(v) +
            " is " + graph.getVertex(parent));
    }
}
    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    
      dfs.printPath(3); 
      dfs.printPath(1);
      dfs.printPath(4);


     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
      dfs.printTree();
    
  }
}