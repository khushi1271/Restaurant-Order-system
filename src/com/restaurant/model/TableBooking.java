package com.restaurant.model;

public class TableBooking {
    private int id;
    private int tableId;
    private int userId;
    private String bookingDate;
    private String bookingTime;
    private int guests;
    private String status;

    public TableBooking(int id, int tableId, int userId, String bookingDate, String bookingTime, int guests, String status) {
        this.id = id;
        this.tableId = tableId;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.guests = guests;
        this.status = status;
    }

    public int getTableId() { return tableId; }
    public void setTableId(int tableId) { this.tableId = tableId; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
    public int getGuests() { return guests; }
    public void setGuests(int guests) { this.guests = guests; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
