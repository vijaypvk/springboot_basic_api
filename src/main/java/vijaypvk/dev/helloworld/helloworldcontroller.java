package vijaypvk.dev.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworldcontroller
{
    @GetMapping("/")
    String sayhello(){
        return"hello world from vijay";
    }

}
