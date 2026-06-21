package com.example.bookmyshow.models;

import java.util.Date;

//6
public class Payment extends BaseModel{
    private int amount;
    private String refno;
    private Date paymentDate;
    private Payment payment;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private Booking booking;


}
