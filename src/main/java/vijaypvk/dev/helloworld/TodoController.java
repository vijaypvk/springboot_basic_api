package vijaypvk.dev.helloworld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TodoController {
 @GetMapping("/")
 String todo(){
    return "summa"; 
 }
 @GetMapping("/{id}")
 String todoId(@PathVariable int id ){
    return "summa by id "+id;
 }

 @GetMapping("")
 String todoidParm(@RequestParam int id){
    return "summa by id using request param "+id;
 }

 @PostMapping("/create")
 String createUser(@RequestBody String body){
    return "User created with data: " + body;
 }

 @Autowired
 private todoservice service;

 @GetMapping("/get")
 String gettodo(){
   service.printdata();

   return "data printed in console";
 }
}
