package org.example.bai5.controler;



import org.example.bai5.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping
public class DoctorController {

    private final List<Doctor> list = new ArrayList<>(Arrays.asList(
            new Doctor("BS01","Nguyen Van A","Tim mach",5,"0123456789","Ha Noi","2020-01-01","a.jpg"),
            new Doctor("BS02","Tran Thi B","Da lieu",3,"0987654321","HCM","2021-05-10","b.jpg")
    ));

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", list);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form-add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Doctor doctor) {
        list.add(doctor);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable(name = "id") String id, Model model) {
        Doctor doctor = list.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("doctor", doctor);
        return "form-edit";
    }


    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(doctor.getId())) {
                list.set(i, doctor);
                break;
            }
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") String id) {
        list.removeIf(d -> d.getId().equals(id));
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = list.stream()
                .filter(d -> d.getPhone().contains(phone))
                .toList();

        model.addAttribute("doctors", result);
        return "list";
    }
}
