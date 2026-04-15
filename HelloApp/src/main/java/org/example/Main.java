package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();

        if (args.length == 0) {
            nameBuilder.append("World");
        } else {
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            nameBuilder.setLength(nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + nameBuilder + "!");
    }
}