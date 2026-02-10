package stats;

import chesscomponents.chesspiece.ChessPieceColor;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Stats {
    private int whiteWins,blackWins,ties,whiteCheckmates,blackCheckmates;
    private final String filePath;

    public Stats(String filePath) {
        this.filePath = filePath;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            String line;
            String[] parts = new String[2];

            List<String> informations = new ArrayList<>();

            while((line = reader.readLine()) != null) {
                informations.add(line.split(" ")[1]);
            }

            whiteWins = Integer.parseInt(informations.getFirst());
            blackWins = Integer.parseInt(informations.get(1));
            ties = Integer.parseInt(informations.get(2));
            whiteCheckmates = Integer.parseInt(informations.get(3));
            blackCheckmates = Integer.parseInt(informations.get(4));
        }
        catch(IOException e) {
            System.out.println(e);
        }
    }

    public int getWins(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whiteWins;
        }
        else {
            return blackWins;
        }
    }

    public int getWhiteWins() {
        return whiteWins;
    }

    public int getBlackWins() {
        return blackWins;
    }

    public void setWins(ChessPieceColor color,int wins) {
        if(color == ChessPieceColor.WHITE) {
            whiteWins = wins;
        }
        else {
            blackWins = wins;
        }
    }

    public void setWhiteWins(int wins) {
        whiteWins = wins;
    }

    public void setBlackWins(int wins) {
        blackWins = wins;
    }

    public int getWhiteCheckmates() {
        return whiteCheckmates;
    }

    public void setWhiteCheckmates(int checkmates) {
        this.whiteCheckmates = checkmates;
    }

    public int getBlackCheckmates() {
        return blackCheckmates;
    }

    public void setBlackCheckmates(int checkmates) {
        this.blackCheckmates = checkmates;
    }

    public int getCheckmates(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whiteCheckmates;
        }
        else {
            return blackCheckmates;
        }
    }

    public void setCheckmates(ChessPieceColor color,int checkmates) {
        if(color == ChessPieceColor.WHITE) {
            whiteCheckmates = checkmates;
        }
        else {
            blackCheckmates = checkmates;
        }
    }

    public int getTies() {
        return ties;
    }

    public void setTies(int ties) {
        this.ties = ties;
    }

    public void updateStatsFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
            writer.write("whiteWins: " + whiteWins);
            writer.newLine();
            writer.write("blackWins: " + blackWins);
            writer.newLine();
            writer.write("ties: " + ties);
            writer.newLine();
            writer.write("whiteCheckmates: " + whiteCheckmates);
            writer.newLine();
            writer.write("blackCheckmates: " + blackCheckmates);
            writer.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}
