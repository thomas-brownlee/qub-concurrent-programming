package uk.ac.qub.csc3021.graph;

import java.io.*;

public class SparseMatrixPipelined extends SparseMatrix {
    int[] index;
    int[] source;

    int num_vertices;
    int num_edges;

    public SparseMatrixPipelined(String file) {
        try {
            InputStreamReader is
                    = new InputStreamReader(new FileInputStream(file), "UTF-8");
            BufferedReader rd = new BufferedReader(is);
            readFile(rd);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e);
            return;
        } catch (UnsupportedEncodingException e) {
            System.err.println("Unsupported encoding exception: " + e);
            return;
        } catch (Exception e) {
            System.err.println("Exception: " + e);
            return;
        }
    }

    int getNext(BufferedReader rd) throws Exception {
        String line = rd.readLine();
        if (line == null)
            throw new Exception("premature end of file");
        return Integer.parseInt(line);
    }

    void readFile(BufferedReader rd) throws Exception {
        String line = rd.readLine();
        if (line == null)
            throw new Exception("premature end of file");
        if (!line.equalsIgnoreCase("CSC") && !line.equalsIgnoreCase("CSC-CSR"))
            throw new Exception("file format error -- header");

        num_vertices = getNext(rd);
        num_edges = getNext(rd);

        // TO-DO: allocate data structures
        index = new int[num_vertices + 1];
        source = new int[num_edges];

        int count = 0;
        for (int i = 0; i < num_vertices; i++) {
            line = rd.readLine();
            if (line == null)
                throw new Exception("premature end of file");
            String elm[] = line.split(" ");
            assert Integer.parseInt(elm[0]) == i : "Error in CSC file";
            for (int j = 1; j < elm.length; j++) {
                int src = Integer.parseInt(elm[j]);
                // TO-DO:
                //    Record an edge from source src to destination i
                source[count] = src;
                count++;
            }
            index[i+1] = count;
        }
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

