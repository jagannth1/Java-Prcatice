package codingChallange.com;


import java.util.Scanner;

class Tik_tok_Toe_Demo {

    static char[][] arr = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static char currentPlayer = 'X';

    static Scanner sc = new Scanner(System.in);

    
    static void display() {
        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + arr[i][0] + " | " 
                    + arr[i][1] + " | " + arr[i][2]);

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    
    static boolean win() {

        
        for (int i = 0; i < 3; i++) {
            if (arr[i][0] == currentPlayer &&
                arr[i][1] == currentPlayer &&
                arr[i][2] == currentPlayer) {
                return true;
            }
        }

        
        for (int i = 0; i < 3; i++) {
            if (arr[0][i] == currentPlayer &&
                arr[1][i] == currentPlayer &&
                arr[2][i] == currentPlayer) {
                return true;
            }
        }

        
        if (arr[0][0] == currentPlayer &&
            arr[1][1] == currentPlayer &&
            arr[2][2] == currentPlayer) {
            return true;
        }

        if (arr[0][2] == currentPlayer &&
            arr[1][1] == currentPlayer &&
            arr[2][0] == currentPlayer) {
            return true;
        }

        return false;
    }

    
    static boolean draw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    
    public static void main(String[] args) {

        System.out.println("Welcome to Tic Tac Toe!");

        while (true) {

            display();

            System.out.println("Player " + currentPlayer + " turn");

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            
            if (arr[row][col] != ' ') {
                System.out.println("Position already occupied! Try again.");
                continue;
            }

            
            arr[row][col] = currentPlayer;

            
            if (win()) {
                display();
                System.out.println("Player " + currentPlayer + " Wins!");
                break;
            }

            
            if (draw()) {
                display();
                System.out.println("Game Draw!");
                break;
            }

           
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        sc.close();
    }
}
