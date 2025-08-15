package com.debopam.nd4j.example;

import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;

public class HelloND4J {
    public static void main(String[] args) {
        // Create a 2x2 matrix
        INDArray matrix = Nd4j.create(new double[][]{
                {1.0, 2.0},
                {3.0, 4.0}
        });

        System.out.println("Matrix:");
        System.out.println(matrix);

        // Matrix multiplication
        INDArray result = matrix.mmul(matrix);
        System.out.println("\nMatrix x Matrix:");
        System.out.println(result);

        // Show shape
        System.out.println("\nShape: " + java.util.Arrays.toString(result.shape()));
    }
}
