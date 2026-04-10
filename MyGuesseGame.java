package GuesserGame;
import java.util.*;

class Guesser{
    int GuesserNum;  //instance Variable it can use anywhere
    public int GuesserNumb(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Guesser Kindly guess a Number");
        GuesserNum= sc.nextInt();
        return GuesserNum;

    }
}



class Player{
    int PlayerNum;  //instance Variable it can use anywhere
    public int PlayerNumb(){
        Scanner sc = new Scanner(System.in);
      PlayerNum= sc.nextInt();
        return PlayerNum;

    }
}



class Umpire{
    int Gnum;
    int Pnum1;
    int Pnum2;
    int Pnum3;

    public void CollectNumFormGuesser(){
        Guesser G = new Guesser();
        Gnum = G.GuesserNumb(); //guesser se jo number aaayega vo G mai aakr store
    }

    public void CollectNumFormPlayer(){

         System.out.println("Player 1 guess a Number");
         Player P1 = new Player();
         Pnum1 = P1.PlayerNumb(); //player se jo number aaayega vo G mai aakr store
       
       

          System.out.println("Player 2 guess a Number");
         Player P2 = new Player();
         Pnum2 = P2.PlayerNumb(); 
      
       

         System.out.println("Player 3 guess a Number");
        Player P3 = new Player();
        Pnum3 = P3.PlayerNumb(); 
       
        
        
       
       
    }

    public void Compare(){
        
        if(Gnum==Pnum1){
            if(Gnum==Pnum2 && Gnum==Pnum3){
                System.out.println("All Players Won the Game");
            }
            else if(Gnum==Pnum2){
                System.err.println("Player 1 Nd Player 2 won the Game");
            }
            else if(Gnum==Pnum3){
                System.err.println("Player 1 Nd Player 3 won the Game");
            }
            else{
                System.out.println("Only Player 1 Won the Game");
            }
        }
        else if(Gnum==Pnum2){
            if(Gnum==Pnum3){
                System.out.println("Player 2 Nd Player 3");
            }
            else{
                System.out.println("Player 2");
            }
        }
        else if(Gnum==Pnum3){
            System.out.println("Only Player 3 won the game");
        }
        else{
            System.out.println("No One Won the Game");
        }
    }

}


public class MyGuesseGame{
    public static void main(String[] args) {

        System.out.println("------Game Started-----");
        Umpire UM = new Umpire();
        UM.CollectNumFormGuesser();
        UM.CollectNumFormPlayer();
        UM.Compare();
         System.out.println("------Game Over-----");

    }
}