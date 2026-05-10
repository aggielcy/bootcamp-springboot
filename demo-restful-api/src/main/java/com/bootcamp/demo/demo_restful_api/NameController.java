package com.bootcamp.demo.demo_restful_api;


import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

//controller ->API interface

//CRUD -> Create (POST)/ Read (GET)/Update (PUT)/ Delete (delete)

@Controller
@ResponseBody
public class NameController {

  @GetMapping(value ="/names")
  public List <Name> getName() {
      return MemoryDatabase.names;
  }
  
  //! Create New Object (i.e. Sign up, )
  @PostMapping(value ="/name")
  public Name addName(@RequestBody Name name) {
     return MemoryDatabase.names.add(name)? name:null;
    
  }

  //getByLastName --> List<Name>
  @GetMapping(value ="/names/lastname/{lastName}")
  public List <Name> getNames(@PathVariable String lastName) {
    //skip null check
      return MemoryDatabase.names.stream()
      .filter(e -> lastName.equals(e.getLastName()))
      .collect(Collectors.toList());
  }
  
  //delete
  //Saas
  @DeleteMapping(value ="/name/{lastName}")
  public Boolean deleteByLastName(@PathVariable String lastName){
    return MemoryDatabase.names.removeIf(e -> lastName.equals(e.getLastName()));   
    //! dont if use remove() , only remove the first Object one occurence
  }

  //update (i.e. update Delivery Address, Update Profile Picture)
  @PutMapping(value ="/name/{id}")
  public Name updateName(@PathVariable Long id, @RequestBody Name newName) {     
    for (int i = 0; i<MemoryDatabase.names.size();i++){
      if(id.equals(MemoryDatabase.names.get(i).getId())){
        newName.setId(id);
        MemoryDatabase.names.set(i,newName);
      }
    }
    return newName;
  }


 


}
