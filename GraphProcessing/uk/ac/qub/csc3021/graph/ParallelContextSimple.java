package uk.ac.qub.csc3021.graph;

import java.util.ArrayList;
import java.util.List;

public class ParallelContextSimple extends ParallelContext {
    private class ThreadSimple extends Thread {
        private final SparseMatrix matrix;
        private final Relax relax;
        private final int from;
        private final int to;

    public ThreadSimple( SparseMatrix matrix_, Relax relax_, int from_, int to_ ) {
        this.matrix = matrix_;
        this.relax = relax_;
        this.from = from_;
        this.to = to_;
    }
    @Override
	public void run() {
        matrix.ranged_edgemap( this.relax, this.from, this.to );
	}
    };

    public ParallelContextSimple( int num_threads_ ) {
	super( num_threads_ );
    }

    public void terminate() { }

    // The edgemap method for Q3 should create threads, which each process
    // one graph partition, then wait for them to complete.
    public void edgemap( SparseMatrix matrix, Relax relax ) {
	// use matrix.ranged_edgemap( relax, from, to ); in each thread
    }
}
