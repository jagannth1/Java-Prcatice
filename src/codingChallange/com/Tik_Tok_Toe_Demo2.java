package codingChallange.com;


import java.util.Scanner;

public class Tik_Tok_Toe_Demo2 {
	static  char[][] c= {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
    
	static char currentPlayer = 'X';
	static void displayBoard() {

	    System.out.println("-----------");

	    for (char[] c :c) {

	        System.out.print("|");

	        for (char c1 : c) {

	            System.out.print(c1+" |");

	        }

	        System.out.println();
	        System.out.println("-----------");
	    }
	}
		
	static boolean winning() {
		for(int i = 0; i<3;i++) {
			if(c[0][i] == currentPlayer && c[1][i]==currentPlayer && c[2][i] == currentPlayer ) {
				return true;
			}
			if(c[i][0] == currentPlayer && c[i][1]==currentPlayer && c[i][2] == currentPlayer ) {
				return true;
			}
			if(c[0][0] == currentPlayer && c[1][1]==currentPlayer && c[2][2] == currentPlayer ) {
				return true;
			}
			if(c[0][2] == currentPlayer && c[1][1]==currentPlayer && c[2][0] == currentPlayer ) {
				return true;
			}
		}
		
		return false;
		
	}
	static boolean draw() {
		
		for(char[] c: c) {
			for(char c1 : c) {
				if(c1==' ') {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("************welcome to tic tac teo******************");
		displayBoard();
		
	    
		while(true) {
			System.out.println("enter the row you want place : ");
			int row = sc.nextInt();
			System.out.println("enter the colunm you want place ");
			int col= sc.nextInt();
			if (row < 0 || row >= 3 ||col < 0 || col >= 3||c[row][col]=='X') {
				System.out.println("Invalid move");
				continue;
			}
			c[row][col]= currentPlayer;
			displayBoard();
			if(winning()) {
				System.out.println("you win ");
				break;
			}
			if(draw()) {
				System.out.println("Match is draw");
				break;
			}
			
		 	currentPlayer = (currentPlayer == 'X')? 'O':'X';
		 	
		}
	
	}

}