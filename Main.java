import java.util.*;
class Main{
    static char[][] game = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };
           
    public static void main(String[] arg)
    {
       Scanner sc = new Scanner(System.in);
       char currentplayer = 'X';
       boolean gamewon = false;
       System.out.println("WELCOME TO Tic-Tac-Toe <X|O>");
       playerboard();
       for(int i = 1; i <= 9; i++)
       {
           System.out.println("Player "+ currentplayer + " turn! Enter row and column (0,1,2)");
           int row = sc.nextInt();
           int col = sc.nextInt();
           if(row < 0 || row > 2 || col < 0 || row > 2)
           {
               System.out.println("Invalid Move, Try again");
               i--;
               continue;
           }
           game[row][col] = currentplayer;
           playerboard();
           if(checkplayer(currentplayer)) 
           {
               System.out.println("GAME OVER! 🎉  PLAYER" + currentplayer +" WINS THE GAME ^_^");
               break;
           }
           //Switching Player
           currentplayer = (currentplayer == 'X') ? 'O' : 'X';
       }
       if(!checkplayer(currentplayer)) 
       {
           System.out.println("DRAW MATCH!");
       }
    }
    static boolean checkplayer(char currentplayer)
    {
        //vertical and horizontal
        for(int i = 0; i < 3; i++)
        {
            if( (game[i][0] == currentplayer && game[i][1] == currentplayer && game[i][2] == currentplayer) || 
            (game[0][i] == currentplayer && game[1][i] == currentplayer && game[2][i] == currentplayer) )
            {
                return true;
            }
        }
        
        //diagonals
        if( (game[0][2] == currentplayer && game[1][1] == currentplayer && game[2][0] == currentplayer) ||
        (game[0][0] == currentplayer && game[1][1] == currentplayer && game[2][2] == currentplayer) )
        {
            return true;
        }
        
        return false;
    }
    static void playerboard(){
        System.out.println("-------------");
        for(int i = 0; i < 3; i++)
        {
            System.out.print("| ");
            for(int j = 0; j < 3; j++)
            {
                System.out.print(game[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }
}
