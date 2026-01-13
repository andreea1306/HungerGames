package org.example.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campuri extra daca exista
public class Tribut {
    private int id;
    private String name;
    private int district;
    private Status status;
    private int skillLevel;

    // Constructor gol necesar pentru Jackson
    public Tribut() {}

    // Getteri si Setteri (necesari pentru Jackson si logica)
    public int getId() { return id; }
    public String getName() { return name; }
    public int getDistrict() { return district; }
    public Status getStatus() { return status; }
    public int getSkillLevel() { return skillLevel; }

    // Setteri
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDistrict(int district) { this.district = district; }
    public void setStatus(Status status) { this.status = status; }
    public void setSkillLevel(int skillLevel) { this.skillLevel = skillLevel; }

    // Formatare pentru afisare [cite: 101]
    @Override
    public String toString() {
        return id + " " + name + " | D" + district + " | " + status + " | skill=" + skillLevel;
    }
}
