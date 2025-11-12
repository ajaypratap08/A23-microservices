package com.example.A7_JobApp;

import com.example.A7_JobApp.model.JobPost;
import com.example.A7_JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JobController {
    @Autowired
    private JobService service;

     @GetMapping({"/home", "/"})
    public String home(){
         return "home";
     }

     @GetMapping("addjob")
    public String addjob(){
         return "addjob";
     }

    @GetMapping("success")
    public String success(){
        return "success";
    }

    @GetMapping("viewalljobs")
    public String viewJobs(Model m){
        List<JobPost> jobs = service.getAllJobs();
        m.addAttribute("jobPosts",jobs);
        return "viewalljobs";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobPost){
         service.addJob(jobPost);
         return "success";
    }
}
