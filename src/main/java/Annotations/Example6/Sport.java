package Annotations.Example6;

public class Sport {

    private String sportName;
    private int numberOfPlayers;
    private String gameType;

    public Sport() {
        System.out.println("Sport object is created");
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public void setNumberOfPlayers(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    public void setGameType(String gameType) {
        this.gameType = gameType;
    }

    public String getSportName() {
        return sportName;
    }

    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }

    public String getGameType() {
        return gameType;
    }
}