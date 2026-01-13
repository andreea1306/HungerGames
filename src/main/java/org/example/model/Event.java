package org.example.model;

public class Event {
    private int id;
    private int tributeId;
    private EventTyp type;
    private int points;
    private int day;

    public Event() {}

    public int getId() { return id; }
    public int getTributeId() { return tributeId; }
    public EventTyp getType() { return type; }
    public int getPoints() { return points; }
    public int getDay() { return day; }
    // Setteri standard...
    public void setType(EventTyp type) { this.type = type; } // Important
    public void setPoints(int points) { this.points = points; }
    public void setDay(int day) { this.day = day; }
    public void setTributeId(int tributeId) { this.tributeId = tributeId; }
    public void setId(int id) { this.id = id; }
}

