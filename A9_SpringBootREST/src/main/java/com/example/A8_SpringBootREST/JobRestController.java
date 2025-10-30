package com.example.A8_SpringBootREST;

import com.example.A8_SpringBootREST.model.JobPost;
import com.example.A8_SpringBootREST.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
        @Autowired
    public JobService service;
        @GetMapping(path="jobPosts", produces = {"application/json"})
        @ResponseBody
    public List<JobPost> getAllJobs(){
            return service.getAllJobs();
        }

        @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId){
            return service.getJob(postId);
        }

    @PostMapping(path="jobPost", consumes = {"application/json"})
    public JobPost addJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }
    @DeleteMapping("/jobPost/{postId}")
    public String deleteJob(@PathVariable("postId") int postId ){
        service.deleteJob(postId);
        return "Deleted";
    }
    @GetMapping("/load")
    public String load(){
            service.load();
            return new String("LOADED...");
    }
@GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
            return service.search(keyword);
    }
}
