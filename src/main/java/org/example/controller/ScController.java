package org.example.controller;

import org.example.mapper.ScMapper;
import org.example.table.Sc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ScController {
    @Autowired
    private ScMapper scMapper;

    @GetMapping("/sc/all")
    public List<Sc> selectScALL() {
        return scMapper.selectScALL();
    }
    @GetMapping("/sc/delete")
    public String deleteSc(String sno,String cno) {
        scMapper.deleteSc(sno,cno);
        return "删除成功！";
    }
    @PostMapping("/sc/update")
    public String updateSc(@RequestBody Sc sc) {
        scMapper.insertSc(sc);
        return "添加成功！";
    }
    @GetMapping("/sc/update1")
    public String updateSc1(@RequestParam String sno,@RequestParam String cno,@RequestParam String semester) {
        scMapper.updateSc(sno,cno,semester);
        return "修改成功";
    }
}
