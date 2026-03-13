package game;


public class GameManager 
{
    public GameManager() {

    }


    private static GameManager instance;

    public static GameManager getInstance()
    {
        if (GameManager.instance == null)
        {
            GameManager.instance = new GameManager();
        }
        return GameManager.instance;
    }


    private int team1Score = 0;
    private int team2Score = 0;
    private String gameStatus = "waiting";


    public void setTeam1Score (int _score)
    {
        team1Score = _score;
    }


    public void setTeam2Score (int _score)
    {
        team2Score = _score;
    }


    public void setGameStatus (String _status)
    {
        gameStatus = _status;
    }


    @Override
    public String toString()
    {
        return "Status : " + gameStatus + " | Score " + team1Score + " - " + team2Score + "\n";
    } 

}