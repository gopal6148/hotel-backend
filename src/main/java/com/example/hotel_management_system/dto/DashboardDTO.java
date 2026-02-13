package com.example.hotel_management_system.dto;

public class DashboardDTO {
	
	private long totalHotels;
    private long totalRooms;
    private long todayBookings;
    private long checkedInCount;
    
	public long getTotalHotels() {
		return totalHotels;
	}
	public void setTotalHotels(long totalHotels) {
		this.totalHotels = totalHotels;
	}
	public long getTotalRooms() {
		return totalRooms;
	}
	public void setTotalRooms(long totalRooms) {
		this.totalRooms = totalRooms;
	}
	public long getTodayBookings() {
		return todayBookings;
	}
	public void setTodayBookings(long todayBookings) {
		this.todayBookings = todayBookings;
	}
	public long getCheckedInCount() {
		return checkedInCount;
	}
	public void setCheckedInCount(long checkedInCount) {
		this.checkedInCount = checkedInCount;
	}
    
    

}
