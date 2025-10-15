package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Booking;
import com.example.ticketbooking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking saveBooking(Booking booking){
        // Add validations like seat availability here as needed
        return bookingRepository.save(booking);
    }

    @Override
    public Optional<Booking> getBookingById(Long id){
        return bookingRepository.findById(id);
    }

    @Override
    public List<Booking> getBookingsByUserId(Long userId){
        return bookingRepository.findByUserUserId(userId);
    }

    @Override
    public List<Booking> getBookingsByJourneyId(Long journeyId){
        return bookingRepository.findByJourneyJourneyId(journeyId);
    }

    @Override
    public void deleteBookingById(Long id){
        bookingRepository.deleteById(id);
    }
}
