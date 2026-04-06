package com.restaurant.model;

public class Booking {
    private int id;
    private int userId;
    private int tableId;
    private String date;
    private String time;
    private int peopleCount;

    public Booking() {}

    public Booking(int id, int userId, int tableId, String date, String time, int peopleCount) {
        this.id = id;
        this.userId = userId;
        this.tableId = tableId;
        this.date = date;
        this.time = time;
        this.peopleCount = peopleCount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getTableId() { return tableId; }
    public void setTableId(int tableId) { this.tableId = tableId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public int getPeopleCount() { return peopleCount; }
    public void setPeopleCount(int peopleCount) { this.peopleCount = peopleCount; }
}
