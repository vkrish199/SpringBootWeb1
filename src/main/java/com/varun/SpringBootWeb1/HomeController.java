package com.varun.SpringBootWeb1;

import com.varun.SpringBootWeb1.models.Alien;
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

    @RequestMapping("/")
    public String home() {
        System.out.println("Home method called!!");
        return "index";
    }

    //Accepting and Sending data to view the servlet way
//    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session) {
//
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));
//
//        int result = num1+num2;
//
//        session.setAttribute("result", result);
//
//        return "result_using_servlet.jsp";
//
//    }

    //Accepting and Sending data to view the spring way
    @RequestMapping("add")
    public ModelAndView add(@RequestParam("num1") int x,
                      @RequestParam("num2") int y,
                      ModelAndView mv) {

        int result = x + y;

        mv.addObject("result", result);
        mv.setViewName("result_using_spring");

        return mv;

    }

    @RequestMapping("alien_form")
    public String alienForm() {
        return "modelAttributeExample";
    }

    //Using Model attribute
    @RequestMapping("addAlien")
    public String addAlien(@ModelAttribute("my_alien") Alien alien) {
        return "result_using_spring";
    }

    @ModelAttribute("techStack")
    public String courseName() {
        return "Java";
    }

}
