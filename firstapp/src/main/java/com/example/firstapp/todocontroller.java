package com.example.firstapp;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo")
public class todocontroller  {
    @GetMapping("/i")
    String gettodo(){
        return ("Todo");
    }

    @GetMapping("/id")
    String gettodoid(){
        return ("ID");
    }

    //path variable
    @GetMapping("/{id}")
    String gettodowithid(@PathVariable int id)
    {
        return ("To do list " + id );
    }


    //request parm
    @GetMapping("/")
    String gettodowid(@RequestParam int id){
        return ("To do list " + id);
    }

    //Request Body

    @PutMapping("/create")
    String createuser(@RequestBody String user){
        return user;
    }




}
