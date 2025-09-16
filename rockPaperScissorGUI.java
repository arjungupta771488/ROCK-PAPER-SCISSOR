import jdk.jfr.MetadataDefinition;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.util.function.ObjDoubleConsumer;

public class rockPaperScissorGUI extends JFrame implements ActionListener {
    //player buttons
    JButton rockButton , paperButton, scissorButton ;
    // will display the choice of computer
    JLabel computerChoice ;
    JLabel computerScoreLabel , playerScoreLabel ;
    // backend obj
    RockPaperScissor rockPaperScissor;



    public rockPaperScissorGUI (){
        // title
        super( " ROCK PAPER SCISSOR " );
        setSize(450,574);
        setLayout( null );
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo( null );
         rockPaperScissor = new RockPaperScissor();
        addGUIComponets() ;
    }
    public void addGUIComponets(){
        // adding computer score label
        computerScoreLabel = new JLabel(" Computer : 0 ");
        computerScoreLabel.setBounds( 0 , 43 , 450, 30 );
        computerScoreLabel.setFont(new Font(" dailog ",Font.BOLD , 26 ));
        computerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(computerScoreLabel);

        // adding computer choice
        computerChoice = new JLabel( " ? ");
        computerChoice.setBounds( 175, 118, 98, 81);
        computerChoice.setFont(new Font(" Dialog ", Font.PLAIN, 18 ));
        computerChoice.setHorizontalAlignment(SwingConstants.CENTER );

        computerChoice.setBorder( BorderFactory.createLineBorder( Color.BLACK ));
        add( computerChoice);

        //create a play score label
        playerScoreLabel = new JLabel(" player : 0 ");
        playerScoreLabel.setBounds(0,317,450,30 );
        playerScoreLabel.setFont( new Font(" Dialog ", Font.BOLD,26 ));
        playerScoreLabel.setHorizontalAlignment( SwingConstants.CENTER );
        add ( playerScoreLabel);

        // rock button
        rockButton = new JButton("Rock");
        rockButton.setBounds(40, 387,105,81 );
        rockButton.setFont(new Font(" Dailog ", Font.PLAIN, 18));
        rockButton.addActionListener(this );
        add( rockButton);

        // paper button
        paperButton = new JButton("Paper");
        paperButton.setBounds(165 , 387 , 105 , 81);
        paperButton.setFont(new Font( " Dailog " , Font.PLAIN , 18 ));
        paperButton.addActionListener(this );
        add(paperButton);

        // scissor button
        scissorButton= new JButton("Scissor");
        scissorButton.setBounds(290 , 381, 105,81);
        scissorButton.setFont( new Font(" Dialog ", Font.PLAIN , 18 ));
        scissorButton.addActionListener(this );
        add( scissorButton);


    }
    // display a message that will show the winner and try again button to play again
    private void showDialog( String message ){

        JDialog resultDialog = new JDialog(this, " RESULT ", true );

        resultDialog.setSize(227, 124);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        resultDialog.setResizable(false);

        JLabel resultLabel = new JLabel( message);
        resultLabel.setFont(new Font(" Dialog", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultDialog.add( resultLabel, BorderLayout.CENTER);

        //TRY AGAIN BUTTON
        JButton tryAgainButton = new JButton(" TRY AGAIN ");
        tryAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // reset computer choices
                computerChoice.setText(" ? ");

                resultDialog.dispose();
            }
        });
        resultDialog.add( tryAgainButton , BorderLayout.SOUTH);

        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true );
    }
    public void actionPerformed( ActionEvent e ){
        // get player choice
        String playerChoice = e.getActionCommand().toString();

        // play rock paper scissor and store result
        String result = rockPaperScissor.playRockPaperScissor( playerChoice);

         // load computers choice
        computerChoice.setText(rockPaperScissor.getComputerChoice());


        // update score
        computerScoreLabel.setText("Computer : " + rockPaperScissor.getComputerScore() );

        playerScoreLabel.setText(" Player : " + rockPaperScissor.getPlayerScore() );

        // display result dialog
        showDialog(result);




    }
}

