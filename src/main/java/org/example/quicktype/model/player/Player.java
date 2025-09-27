package org.example.quicktype.model.player;

/**
 * @author IA Developer
 * @version 1.0
 * Representa al jugador con un ID y un nombre de usuario (nickname).
 */
public class Player {
    private int id;
    private String nickname;

    public Player(int id, String nickname) { // El constructor debe asignar las variables [15, 16]
        this.id = id;
        this.nickname = nickname;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public void setId(int id) {
        this.id = id;
    }
}