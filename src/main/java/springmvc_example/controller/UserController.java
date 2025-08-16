package springmvc_example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import springmvc_example.model.User;
import springmvc_example.service.UserService;
 
@Controller
@RequestMapping(value="/user")
public class UserController {
	 
	@Autowired
	 UserService userService;
	@RequestMapping(value="/list", method=RequestMethod.GET)
	 public ModelAndView list(){
	  ModelAndView model = new ModelAndView("user/user_page");
	  
	  System.out.println("IMPRIMENDO LOGS");
	  
	  List<User> list = userService.listAllUsers();
	  System.out.println("#	ELEMENTOS " + list.size());
	  
	  model.addObject("listUser", list);
	  
	  return model;
	 }
	
	@RequestMapping(value="/add", method=RequestMethod.GET)
	 public ModelAndView add(){
	  ModelAndView model = new ModelAndView("user/user_form");
	  
	  User user = new User();
	  model.addObject("userForm", user);
	  
	  return model;
	 }
	
	@RequestMapping(value="/update/{id}", method=RequestMethod.GET)
	 public ModelAndView update(@PathVariable("id") int id){
	  ModelAndView model = new ModelAndView("user/user_form");
	  
	  User user = userService.findUserById(id);
	  model.addObject("userForm", user);
	  
	  return model;
	 }
	
	@RequestMapping(value="/save", method=RequestMethod.POST)
	 public ModelAndView save(@ModelAttribute("userForm") User user){
		
	  System.out.println("IMPRIMENDO USER");
	  System.out.println("Id : " +user.getId());
	  System.out.println("Nombre : " +user.getFirstname());
	  System.out.println("Apellido : " +user.getLastname());
	  System.out.println("Direccion: " +user.getAddress());	  
		
		
	  if(user != null && user.getId() != null){
	   userService.updateUser(user);
	  } else {
	   userService.addUser(user);
	  }
	  
	  return new ModelAndView("redirect:/user/list");
	 }
	
	@RequestMapping(value="/delete/{id}", method=RequestMethod.GET)
	 public ModelAndView delete(@PathVariable("id") int id){
	  userService.deleteUser(id);
	  
	  return new ModelAndView("redirect:/user/list");
	 }
}
	 
