package org.example;
import java.util.Scanner;
public class MatrisTranspozu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Matrisin satır sayısı: ");
        int rows = sc.nextInt();
        System.out.print("Matrisin sütun sayısı: ");
        int cols = sc.nextInt();

        int[][] matris = new int[rows][cols];

        // Matris elemanlarını al
        System.out.println("Matris elemanlarını giriniz:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matris[i][j] = sc.nextInt();
            }
        }

        // Transpoze matris oluştur
        int[][] transpoze = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpoze[j][i] = matris[i][j];
            }
        }

        // Transpoze matrisi ekrana yazdır
        System.out.println("Transpoze Matris:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(transpoze[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();

    }
}