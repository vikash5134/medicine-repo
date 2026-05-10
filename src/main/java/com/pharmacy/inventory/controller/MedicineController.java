package com.pharmacy.inventory.controller;

import com.pharmacy.inventory.model.Medicine;
import com.pharmacy.inventory.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @GetMapping
    public String listMedicines(Model model) {
        model.addAttribute("medicines", medicineService.getAllMedicines());
        return "medicines/list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "medicines/form";
    }

    @PostMapping
    public String saveMedicine(@Valid @ModelAttribute Medicine medicine, BindingResult result) {
        if (result.hasErrors()) {
            return "medicines/form";
        }
        medicineService.saveMedicine(medicine);
        return "redirect:/medicines";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Medicine medicine = medicineService.getMedicineById(id);
        model.addAttribute("medicine", medicine);
        return "medicines/form";
    }

    @PostMapping("/update/{id}")
    public String updateMedicine(@PathVariable Long id, @Valid @ModelAttribute Medicine medicine, BindingResult result) {
        if (result.hasErrors()) {
            return "medicines/form";
        }
        medicine.setId(id);
        medicineService.updateMedicine(medicine);
        return "redirect:/medicines";
    }

    @GetMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return "redirect:/medicines";
    }
}