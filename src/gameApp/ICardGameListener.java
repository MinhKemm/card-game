package gameApp;
import hand.BaseHand;
import hand.Hand;
import player.ThirteenPlayer;

public interface ICardGameListener {
	public void newGameStarted();
	public void newRound();
	public void nextPlayer();
	public void handPlayed(BaseHand<?> h);
	public void playerPassed();
	public void gameEnded();
	public void gettingMove();
}
