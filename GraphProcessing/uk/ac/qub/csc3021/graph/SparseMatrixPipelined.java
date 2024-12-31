package uk.ac.qub.csc3021.graph;

public class SparseMatrixPipelined extends SparseMatrix {
    int[] index;
    int[] source;

    int num_vertices;
    int num_edges;

    public SparseMatrixPipelined(String file) {

    }

    // Return number of vertices in the graph
    public int getNumVertices(){

        return 0;
    }

    // Return number of edges in the graph
    public int getNumEdges(){

        return 0;
    }

    // Auxiliary in preparation of PageRank iteration: pre-calculate the
    // out-degree (number of outgoing edges) for each vertex
    public void calculateOutDegree( int outdeg[] ){

    }

    // Perform one sweep over all edges in the graph, calling the functional
    // interface Relax once for each edge.
    public void edgemap( Relax relax ){

    }

    // Perform part of a sweep, visiting only a subset of the edges. This
    // method is used only in Assignment 2.
    public  void ranged_edgemap( Relax relax, int from, int to ){

    }
}

