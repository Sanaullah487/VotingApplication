package com.Voting.VotingApplication.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Voting.VotingApplication.model.Poll;
import com.Voting.VotingApplication.request.Vote;
import com.Voting.VotingApplication.service.PollService;

@RestController
@RequestMapping("api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController {
    
    private final PollService pollService;
    
    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @PostMapping
    public Poll creatPoll(@RequestBody Poll poll){
        return pollService.createPoll(poll);
    }

    @GetMapping
    public List<Poll> getAllPolls(){
        return pollService.getAllPolls();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPollById(@PathVariable Long id) {
         return pollService.getPollById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
   }

   
   @PostMapping("/vote")
   public void vote(@RequestBody Vote vote){
     pollService.vote(vote.getPollId(), vote.getOptionIndex());

   }

    
}
