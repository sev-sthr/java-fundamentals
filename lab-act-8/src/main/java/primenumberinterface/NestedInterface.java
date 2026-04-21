/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primenumberinterface;

/**
 *
 * @author sen
 */

import primenumberinterface.MainInterface.InnerInterface;

public class NestedInterface implements InnerInterface {

    @Override
    public void innerMethod() {
        int divisorCount;
        int numberCount = 0;
        int candidate = 1;

        while (numberCount < 15) {
            divisorCount = 0;
            for (int divisor = 1; divisor <= candidate; divisor++) {
                if (candidate % divisor == 0) {
                    divisorCount++;
                }
            }

            if (divisorCount == 2) {
                System.out.printf("%d ", candidate);
                numberCount++;
            }

            candidate++;
        }
    }

    public static void main(String[] args) {
        NestedInterface primePrinter = new NestedInterface();
        primePrinter.innerMethod();
    }
}
