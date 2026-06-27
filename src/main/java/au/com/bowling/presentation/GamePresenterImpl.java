package au.com.bowling.presentation;

import au.com.bowling.business.BowlingGame;
import au.com.bowling.data.ScoresModel;

/**
 * <b>GamePresenterImpl</b>
 *
 * This class implements GamePresenter interface to stringify the current state of the game
 */
public class GamePresenterImpl implements GamePresenter{
    private ScoresModel scoresModel;
    private BowlingGame bowlingGame;
    public GamePresenterImpl(ScoresModel scoresModel, BowlingGame bowlingGame){
        this.bowlingGame = bowlingGame;
        this.scoresModel = scoresModel;
    }

    /**
     * generates gameScoreboard string which represents the current state of the game
     * @return String value
     */
    @Override
    public String getGameScoreboard(){
        String gameScoreboard = "";
        for(int i = 0; i < ScoresModel.maxNumOfAttempts; i++)
            gameScoreboard += scoresModel.attemptsScore[i] + ", ";
        gameScoreboard += "\n";
        for(int i = 0; i < ScoresModel.maxNumOfFrames; i++)
            gameScoreboard += scoresModel.frameTypes[i] + ", ";
        int score = bowlingGame.score();
        gameScoreboard += "\nScore: " +
                (score == -1 ? "Waiting for the next roll...": score);

        return gameScoreboard;
    }
}
