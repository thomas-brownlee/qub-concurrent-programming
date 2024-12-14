package uk.ac.qub.csc3021.graph;

import java.io.File;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

// This class represents the adjacency matrix of a graph as a sparse matrix
// in compressed sparse columns format (CSC). The incoming edges for each
// vertex are listed.
public class SparseMatrixCSC extends SparseMatrix {
    // TO-DO: variable declarations
    int[] index;
    int[] source;
    long total_time = 0;

    int num_vertices; // Number of vertices in the graph
    int num_edges;    // Number of edges in the graph

    public SparseMatrixCSC(String file) {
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
    public int getNumVertices() {
        return num_vertices;
    }

    // Return number of edges in the graph
    public int getNumEdges() {
        return num_edges;
    }


    // Auxiliary function for PageRank calculation
    public void calculateOutDegree(int[] outdeg) {
        // TO-DO:
        //    Calculate the out-degree for every vertex, i.e., the
        //    number of edges where a vertex appears as a source vertex.
        for (int i : source) {
            outdeg[i] = outdeg[i] + 1;
        }
    }

    public void edgemap(Relax relax) {
        // TO-DO:
        //    Iterate over all edges in the sparse matrix and call "relax"
        //    on each edge.
        long startTime = System.nanoTime();
        for (int i = 0; i < num_vertices; i++) {
            for (int j = index[i]; j < index[i + 1]; j++) {
                relax.relax(source[j], i);
            }
        }
        long endTime = System.nanoTime();
        total_time += (endTime - startTime);
        long executionTime = (endTime - startTime) / 1000000;
        System.out.println("Counting edgemap() time taken "
                + executionTime + "ms" + ", total time taken "
                + (total_time/1000000) + "ms"
                );
    }

    public void ranged_edgemap(Relax relax, int from, int to) {
        // Only implement for parallel/concurrent processing
        // if you find it useful. Not relevant for the first assignment.
        // TODO:
        //    Iterate over partition indicated by from...to and calculate
        //    the contribution to the new PageRank value of a destination
        //    vertex made by the corresponding source vertex
    }
}

