package com.tayatu.springBootMVC;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @ModelAttribute("courseName")
    public  String courses(){
        return "java";
    }

    @RequestMapping("/home")
    public  String  home(){
        return "index";
    }



    @RequestMapping("/add")
    public  ModelAndView  add(@RequestParam("first") int num1, @RequestParam("second") int num2, ModelAndView mv){

        int result= num1 + num2;

        mv.addObject("result" , result);

        mv.setViewName("results");

         return mv;
    }

    @RequestMapping("/addAlien")
    public  String addAlien( Alien alien){
        System.out.println(alien);
        return  "alien";

    }
}
