package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Feedback;
import com.example.ticketbooking.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackServiceImpl(FeedbackRepository feedbackRepository){
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public Feedback saveFeedback(Feedback feedback){
        return feedbackRepository.save(feedback);
    }

    @Override
    public Optional<Feedback> getFeedbackById(Long id){
        return feedbackRepository.findById(id);
    }

    @Override
    public List<Feedback> getFeedbacksByDriverId(Long driverId){
        return feedbackRepository.findByDriverDriverId(driverId);
    }

    @Override
    public List<Feedback> getFeedbacksByBusId(Long busId){
        return feedbackRepository.findByBusBusId(busId);
    }

    @Override
    public void deleteFeedbackById(Long id){
        feedbackRepository.deleteById(id);
    }
}
