package game.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;

public class GameSaverLoader {

    // SPEICHERN ALS .ser
    public static void saveAsSer(GameState state, String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(state);
        }
    }

    // LADEN AUS .ser
    public static GameState loadFromSer(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (GameState) ois.readObject();
        }
    }

    // SPEICHERN ALS .json
    public static void saveAsJson(GameState state, String path) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File(path), state);
    }

    // LADEN AUS .json
    public static GameState loadFromJson(String path) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(new File(path), GameState.class);
    }
}
