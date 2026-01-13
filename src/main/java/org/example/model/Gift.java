package org.example.model;

public class Gift {
    private int id;
    private int tributeId;
    private String itemName;
    private int value;
    private int day;

    public Gift() {}

    public int getTributeId() { return tributeId; }
    public int getValue() { return value; }
    // Setteri...
    public void setTributeId(int tributeId) { this.tributeId = tributeId; }
    public void setValue(int value) { this.value = value; }
    public void setDay(int day) { this.day = day; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setId(int id) { this.id = id; }
}
