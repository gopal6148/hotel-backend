package com.example.hotel_management_system.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Hotel Info
    private String hotelName;
    private String bookingFrom; // Direct, OTA, etc.
    private String refBookingId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Double totalAmount;
    private Double commission;

    // Customer Info
    private String customerName;
    private String customerContact;
    private String customerEmail;
    private String customerAddress;
    private Integer age;

    // Guest Info
    private String guestDetails; // "2 Adults 3 Children"
    private String guestNames;

    // Status
    private String status; // BOOKED, CHECK-IN, etc.
    private String roomNo;
    private String bookingRemark;
    
    // Using simple String for time to match the form input simplicity
    private String checkInTime; 
    private String checkOutTime;

    // Relationships
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "booking_id") // Creates foreign key in child tables
    private List<BillingItem> billingItems;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "booking_id")
    private List<PaymentRecord> paymentHistory;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public String getBookingFrom() {
		return bookingFrom;
	}

	public void setBookingFrom(String bookingFrom) {
		this.bookingFrom = bookingFrom;
	}

	public String getRefBookingId() {
		return refBookingId;
	}

	public void setRefBookingId(String refBookingId) {
		this.refBookingId = refBookingId;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getCommission() {
		return commission;
	}

	public void setCommission(Double commission) {
		this.commission = commission;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerContact() {
		return customerContact;
	}

	public void setCustomerContact(String customerContact) {
		this.customerContact = customerContact;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGuestDetails() {
		return guestDetails;
	}

	public void setGuestDetails(String guestDetails) {
		this.guestDetails = guestDetails;
	}

	public String getGuestNames() {
		return guestNames;
	}

	public void setGuestNames(String guestNames) {
		this.guestNames = guestNames;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRoomNo() {
		return roomNo;
	}

	public void setRoomNo(String roomNo) {
		this.roomNo = roomNo;
	}

	public String getBookingRemark() {
		return bookingRemark;
	}

	public void setBookingRemark(String bookingRemark) {
		this.bookingRemark = bookingRemark;
	}

	public String getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(String checkInTime) {
		this.checkInTime = checkInTime;
	}

	public String getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(String checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public List<BillingItem> getBillingItems() {
		return billingItems;
	}

	public void setBillingItems(List<BillingItem> billingItems) {
		this.billingItems = billingItems;
	}

	public List<PaymentRecord> getPaymentHistory() {
		return paymentHistory;
	}

	public void setPaymentHistory(List<PaymentRecord> paymentHistory) {
		this.paymentHistory = paymentHistory;
	}
    
     

}
