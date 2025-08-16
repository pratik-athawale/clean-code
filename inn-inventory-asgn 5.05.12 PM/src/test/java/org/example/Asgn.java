package org.example;

/******************************************************************************

 Welcome to GDB Online.
 GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
 C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
 Code, Compile, Run and Debug online from anywhere in world.

 *******************************************************************************/
import java.util.*;

public class Asgn
{

    public static void helper() {
        List<Integer> maxIndex = Arrays.asList(3, 3, 3);
        // List<Integer> indexes = List.of(0, 0, 0);
        List<Integer> indexes = new ArrayList<>();
        indexes.add(0);
        indexes.add(0);
        indexes.add(0);

        int n = maxIndex.size();

        for (int i=n-1; i>=0;) {
            for (int j=i; j<n; j++) {
                if (j == n-1) {
                    while (indexes.get(j) < maxIndex.get(j)) {
                        System.out.println(indexes);
                        indexes.set(j, indexes.get(j)+1);
                        // System.out.println(indexes);
                    }
                }
                else if (indexes.get(j) < maxIndex.get(j)) {
                    indexes.set(j, indexes.get(j)+1);
                }
            }

            i = n-1;
            while(indexes.get(i) == maxIndex.get(i)) {
                indexes.set(i, 0);
                i--;
            }
        }
    }


    public static void main(String[] args) {
        System.out.println("Hello World");
        helper();
    }
}
