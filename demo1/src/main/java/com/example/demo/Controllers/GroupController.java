package com.example.demo.Controllers;

import com.example.demo.Db;
import com.example.demo.entity.Group;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController()
@RequestMapping("/group")


public class GroupController {


    @GetMapping
    public List<Group> getGroups() {
        return Db.groups;
    }

    @GetMapping(value = "/{id}")
    public Group getGroup(@PathVariable  int id) {
        return Db.groups.get(id);
    }

    @DeleteMapping("/{id}")
    public void deleteGroup(@PathVariable Integer id) {
        for (Group group : Db.groups) {
            if (group.getId().equals(id)) {
                Db.groups.remove(group);
                return;
            }
        }

    }
    @PostMapping
    public void createGroup(@RequestBody Group group) {
        group.setId(++Group.lastId);
        Db.groups.add(group);
    }
    @PutMapping
    public void updateGroup(@RequestBody Group newGroupInfo) {
        Group group=null;
        for (Group group1 : Db.groups) {
            if (group1.getId().equals(newGroupInfo.getId())) {
                group = group1;
            }
        }
        group.setName(newGroupInfo.getName());

    }


}
