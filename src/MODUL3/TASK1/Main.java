package MODUL3.TASK1;

import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {

    //presedensi operator
    private static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return -1;
    }

    //shunting yard algorithm
    public static String infixToPostfix(String exp) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        // Tokenisasi sederhana untuk menangani angka lebih dari 1 digit
        StringTokenizer st = new StringTokenizer(exp, "+-*/() ", true);

        while (st.hasMoreTokens()) {
            String token = st.nextToken().trim();
            if (token.isEmpty()) continue;

            char c = token.charAt(0);

            if (Character.isDigit(c)) {
                result.append(token).append(" ");
            }
            else if (c == '(') {
                stack.push(c);
            }
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop()).append(" ");
                }
                stack.pop();
            }
            else {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
                    result.append(stack.pop()).append(" ");
                }
                stack.push(c);
            }
        }

        // Pop semua sisa operator di stack
        while (!stack.isEmpty()) {
            result.append(stack.pop()).append(" ");
        }

        return result.toString().trim();
    }

    // Fungsi evaluasi Postfix menggunakan Stack
    public static double evaluatePostfix(String exp) {
        Stack<Double> stack = new Stack<>();
        Scanner sc = new Scanner(exp);

        while (sc.hasNext()) {
            if (sc.hasNextDouble()) {
                stack.push(sc.nextDouble());
            } else {
                double val2 = stack.pop();
                double val1 = stack.pop();
                String op = sc.next();

                switch (op) {
                    case "+": stack.push(val1 + val2); break;
                    case "-": stack.push(val1 - val2); break;
                    case "*": stack.push(val1 * val2); break;
                    case "/": stack.push(val1 / val2); break;
                }
            }
        }
        sc.close();
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan ekspresi infix: ");
        String infix = input.nextLine();

        String postfix = infixToPostfix(infix);
        double result = evaluatePostfix(postfix);

        System.out.println("Infix   : " + infix);
        System.out.println("Postfix : " + postfix);

        //tanpa desimal
        if (result == (long) result) {
            System.out.println("Result  : " + (long) result);
        } else {
            System.out.println("Result  : " + result);
        }

        input.close();
    }
}