package ranking;

import file.management.FileManager;
import system.Jogo;

import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Ranking {
    private ArrayList<Player> players = new ArrayList<Player>();
    private FileManager fileManager;

    public Ranking(){
        fileManager = new FileManager("points.txt");

        //adicionar o que foi lido do arquivo no arraylist
        try {
            String input = this.fileManager.read();
            System.out.println(input);
            if(input != null && !input.isEmpty()){
                String[] lines = input.split("\n");
                for(int i = 0; i < lines.length; i++){
                    System.out.println(Arrays.toString(lines[i].split(";")));
                    players.add(new Player(lines[i].split(";")[0], Integer.parseInt(lines[i].split(";")[1])));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public void addPlayer(Player p){
        players.add(p);
    }

    public void renderRanking(){
        StringBuilder mensagem = new StringBuilder();
        mensagem.append("FIM DE JOGO\n");
        mensagem.append("---------------------------\n");
        mensagem.append("Sua Pontuação: " + Jogo.getPontos() + "\n");
        mensagem.append("---------------------------\n");

        Collections.sort(players);
        int tamanho = 10;
        if(players.size() < 10){
            tamanho = players.size();
        }

        mensagem.append(String.format("🏆 RANKING TOP %d 🏆\n", tamanho));

        System.out.println(players);
        for(int i = 0; i < tamanho; i++){
            mensagem.append(String.format("%d. %s - %d\n", i+1, players.get(i).getName(), players.get(i).getPoints()));
        }

        JOptionPane.showMessageDialog(null, mensagem.toString(), "Ranking", JOptionPane.INFORMATION_MESSAGE);

        try {
            this.fileManager.write(this.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString(){
        Collections.sort(players);
        String str = "";

        for(Player p : players){
            str += p.getName() + ";" + p.getPoints() + "\n";
        }

        return str;
    }

}
