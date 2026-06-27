package au.com.bowling.business;

import au.com.bowling.data.ScoresModel;
import au.com.bowling.presentation.GamePresenterImpl;
import au.com.bowling.presentation.GamePresenter;

/**
 * <b>DependencyManager</b>
 *
 * A Dependency Injection simulation that builds and manages required classes and
 * links them to their corresponding interfaces
 */
public class DependencyManager {
    private ScoresModel scoresModel;
    private ScoreCalculator scoreCalculator;
    private BowlingGame bowlingGame;
    private GamePresenterImpl gamePresenter;
    
    public DependencyManager(){
        scoresModel = ScoresModel.getScoresModel();
        scoreCalculator = new ScoreCalculatorImpl(scoresModel);
        bowlingGame = new BowlingGameImpl(scoresModel, scoreCalculator);
        gamePresenter = new GamePresenterImpl(scoresModel, bowlingGame);
    }

    /**
     *
     * @return scoreModel instance
     */
    public ScoresModel getScoreModel(){
        return scoresModel;
    }

    /**
     *
     * @return scoreCalculator instance
     */
    public ScoreCalculator getScoreCalculator(){
        return scoreCalculator;
    }

    /**
     *
     * @return bowlingGame instance
     */
    public BowlingGame getBowlingGame(){
        return bowlingGame;
    }

    /**
     *
     * @return gamePresenter instance
     */
    public GamePresenter getGamePresenter(){
        return gamePresenter;
    }
}
