package com.example.bookmyshow.controller;

import com.example.bookmyshow.dto.BookTicketRequestDTO;
import com.example.bookmyshow.dto.BookTicketResponseDTO;
import com.example.bookmyshow.dto.ResponseStatus;
import com.example.bookmyshow.models.Booking;
import com.example.bookmyshow.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/bookings")
public class BookingController {
    private BookingService bookingService;

    @Autowired
    BookingController (BookingService bookingService){

        this.bookingService = bookingService;
    }
    @PostMapping("/book")
    BookTicketResponseDTO bookTicket( @RequestBody BookTicketRequestDTO request){
        BookTicketResponseDTO response = new BookTicketResponseDTO();


            Booking booking = bookingService.bookTicket(
                    request.getShowSeatIds(),
                    request.getShowId(),
                    request.getUserId()
            );

            response.setBookingId(booking.getId());
            response.setAmount(booking.getAmount());
            response.setResponseStatus(ResponseStatus.SUCCESS);
        return response;
        }




    }


