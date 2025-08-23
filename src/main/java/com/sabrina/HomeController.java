package com.sabrina;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
        return "index";
    }

    // using httpservlet request and session, not the best approach to use when using springboot
//    @RequestMapping("add")
//    public String add(HttpServletRequest request, HttpSession session){
//        int num1 = Integer.parseInt(request.getParameter("num1") );
//        int num2 = Integer.parseInt(request.getParameter("num2") );
//        int result = num1 + num2;
//        session.setAttribute("result", result);
//
//        return "return.jsp";
//    }

    @RequestMapping("add")
    public ModelAndView add(@RequestParam int num1, @RequestParam int num2, ModelAndView modelAndView){

        int result = num1 + num2;
        modelAndView.addObject("result", result);
        modelAndView.setViewName("return");
        return modelAndView;
    }
}
