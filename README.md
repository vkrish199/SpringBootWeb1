Understanding MVC:

1. Create a jsp page (view) - refer index.jsp
2. Create a controller - java class - add @Controller annotation - refer HomeController
3. We need to map the methods to URL - @RequestMapping annotation
4. The method must return a jsp page that needs to be displayed
5. Request response can be handle in 2 ways:
    1. Servlet way
    2. Spring way
6. In Spring way, we can use @RequestParam annotation to read the key coming from client
and map it to a different variable name
7. Also in spring way we can use Model object to transfer the data between controller and jsp
8. We can use ModelAndView object if we want to deal with both model and view operations
9. We can use application properties to automatically resolve views
   spring.mvc.view.prefix=/views/
   spring.mvc.view.suffix=.jsp
10. ModelAttribute - refer alienForm and addAlien and modelAttributeExample
11. We can skip the @ModelAttribute if the name of the object is same. Use it only for custom
    names
12. Ex:
    @RequestMapping("addAlien")
    public String addAlien(@ModelAttribute("my_alien") Alien alien) {
    return "result_using_spring";
    }

    //if we want to use name as alien no need of ModelAttribute
    @RequestMapping("addAlien")
    public String addAlien(Alien alien) {
    return "result_using_spring";
    }
13. Model Attribute can also be used on top of a method ex:
    @ModelAttribute("techStack")
    public String courseName() {
    return "Java";
    }