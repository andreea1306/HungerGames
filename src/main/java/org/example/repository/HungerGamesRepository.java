package org.example.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Event;
import org.example.model.Gift;
import org.example.model.Tribut;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HungerGamesRepository {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Tribut> loadTributes(String filePath) {
        try {
            return mapper.readValue(new File(filePath), new TypeReference<List<Tribut>>(){});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Event> loadEvents(String filePath) {
        try {
            return mapper.readValue(new File(filePath), new TypeReference<List<Event>>(){});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Gift> loadGifts(String filePath) {
        try {
            return mapper.readValue(new File(filePath), new TypeReference<List<Gift>>(){});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
