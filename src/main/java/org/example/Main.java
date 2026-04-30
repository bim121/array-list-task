package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ArrayList<Integer> arr = new ArrayList<>();
        for ( int i = 0; i < 10; i++) {
            arr.add(i);
        }
        System.out.println(arr.remove(4));

    }
}
