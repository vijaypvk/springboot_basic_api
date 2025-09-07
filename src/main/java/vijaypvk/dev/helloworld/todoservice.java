package vijaypvk.dev.helloworld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class todoservice {
    @Autowired
    private todorepo repo;

    public void printdata(){
        System.out.println(repo.getdata());
    }
    
}
