import java.util.Random;

// backend
public class RockPaperScissor {
    // all of the choices the computer can choose
     public static final String[] computerChoices = { "Rock", "Paper", "Scissor"};



//    how to make java gui look better
    private String computerChoice;


    public String getComputerChoice() {
        return computerChoice;
    }

    public int getComputerScore(){
        return computerScore;
    }
    public int getPlayerScore(){
        return playerScore;
    }

    // store the scores
    private int computerScore , playerScore ;

     // used to choose a random number to choose from the available options
    private Random random ;

    // constructor to initialize random obj
    public RockPaperScissor(){
        random = new Random();
    }

    // call this method to begin playing rock paper scissor
    // playerChoice - is the choice made by the player
    // this method will return result of the game ( ie . computer win,  player win, draw )
    public String playRockPaperScissor ( String playerChoice ) {
        // generate computer choices
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];

        String result;

        // Evaluate winner
        if (computerChoice.equals("Rock")) {
            if (playerChoice.equals("paper")) {
                result = " Player wins ";
                playerScore++;

            } else if (playerChoice.equals("Scissor")) {
                result = " computer wins ";
                computerScore++;
            } else {
                result = " Draw ";
            }
        } else if (computerChoice.equals("Paper")) {
            if (playerChoice.equals("Scissor")) {
                result = " Player wins ";
                playerScore++;

            } else if (playerChoice.equals("Rock")) {
                result = " computer wins ";
                computerScore++;
            } else {
                result = " Draw ";
            }
        } else {
            if (playerChoice.equals("Rock")) {
                result = " Player wins ";
                playerScore++;

            } else if (playerChoice.equals("Paper")) {
                result = " computer wins ";
                computerScore++;
            } else {
                result = " Draw ";
            }
        }
        return result;
    }
}
