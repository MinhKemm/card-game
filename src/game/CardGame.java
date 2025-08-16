package game;

import java.util.*;

import player.ThirteenPlayer;
public abstract class CardGame {
	protected ArrayList<ThirteenPlayer> players = new ArrayList<ThirteenPlayer>();
	protected int maxPlayers = 0;
	protected int numPlayers = 0; 
	protected ThirteenPlayer currentPlayer;
	
	public int playersCount(){
		return players.size();
	}
	public void addPlayer(ThirteenPlayer p){
		players.add(p);
	}
	public ThirteenPlayer getPlayer(int i){
		return (ThirteenPlayer) players.get(i);
	}
	public void removePlayer(int i){
		players.remove(i);
	} 
	public void removePlayer(ThirteenPlayer p){
		players.remove(p);
	}
	public ArrayList<ThirteenPlayer> getPlayers(){
		return players;
	}
	public ThirteenPlayer getCurrentPlayer() {
		return currentPlayer;
	}	
}
