package coms309.laptop;

import coms309.people.Person;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * Controller used to showcase Create and Read from a LIST
 *
 * @author Vivek Bengre
 */

@RestController
public class LaptopController {

    // Note that there is only ONE instance of PeopleController in 
    // Springboot system.
    HashMap<String, Laptop> laptopList = new  HashMap<>();

    //CRUDL (create/read/update/delete/list)
    // use POST, GET, PUT, DELETE, GET methods for CRUDL

    // THIS IS THE LIST OPERATION
    // gets all the people in the list and returns it in JSON format
    // This controller takes no input. 
    // Springboot automatically converts the list to JSON format 
    // in this case because of @ResponseBody
    // Note: To LIST, we use the GET method
    @GetMapping("/laptops")
    public  HashMap<String,Laptop> getAllLaptop() {
        return laptopList;
    }


    // THIS IS THE READ OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We extract the person from the HashMap.
    // springboot automatically converts Person to JSON format when we return it
    // in this case because of @ResponseBody
    // Note: To READ we use GET method

    //sofi edits
    @GetMapping("/laptops")
    public @ResponseBody Laptop getLaptop(@PathVariable String laptop) {
        Laptop l = laptopList.get(laptop);
        return l;
    }

    //end of sofi edits

    // THIS IS THE UPDATE OPERATION
    // We extract the person from the HashMap and modify it.
    // Springboot automatically converts the Person to JSON format
    // Springboot gets the PATHVARIABLE from the URL
    // Here we are returning what we sent to the method
    // in this case because of @ResponseBody
    // Note: To UPDATE we use PUT method
//    @PutMapping("/laptops/{userName}")
//    public Laptop updateLaptop(@PathVariable String laptop, Laptop l) {
//        laptopList.replace(laptop, l);
//        return laptopList.get(laptop);
//    }

    // THIS IS THE DELETE OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We return the entire list -- converted to JSON
    // in this case because of @ResponseBody
    // Note: To DELETE we use delete method
    
//    @DeleteMapping("/laptops/{userName}")
//    public @ResponseBody HashMap<String, Laptop> deletePerson(@PathVariable String laptop) {
//        laptopList.remove(laptop);
//        return laptopList;
//    }
}

