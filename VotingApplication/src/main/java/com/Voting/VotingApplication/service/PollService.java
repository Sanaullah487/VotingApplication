package com.Voting.VotingApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Voting.VotingApplication.model.OptionVote;
import com.Voting.VotingApplication.model.Poll;
import com.Voting.VotingApplication.repository.PollRepository;

@Service
public class PollService {
    private final PollRepository pollRepository;
    public PollService(PollRepository pollRepository){
        this.pollRepository = pollRepository;
    }
    public Poll createPoll(Poll poll) {
        return  pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id){
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex){
        // Get poll from DB
         Poll poll = pollRepository.findById(pollId)
         .orElseThrow(()-> new RuntimeException("Poll not Found"));

        // Get all options
        List<OptionVote> options = poll.getOptions();

        // if index for vote is not valid, throw error 
        if(optionIndex < 0 || optionIndex >= options.size()){
            throw new IllegalArgumentException("Invalid option index");
        }
        // Get Selected optons
        OptionVote selectedOption = options.get(optionIndex);

        // increment vote for selected option 
        selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);

        // save incremented option into the database
        pollRepository.save(poll);




   }
    
}
