package ua.stu.tpp.lab3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.stu.tpp.lab3.repository.*;

@Controller
public class MainController {

    @Autowired private ClubRepository clubRepo;
    @Autowired private AmpluaRepository ampluaRepo;
    @Autowired private SportsmanRepository sportsmanRepo;

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/")
    public String showDashboard(Model model) {
        model.addAttribute("clubs", clubRepo.findAll());
        model.addAttribute("ampluas", ampluaRepo.findAll());
        model.addAttribute("sportsmen", sportsmanRepo.findAllWithDetails());
        return "clubs";
    }

    @PostMapping("/club/new")
    public String addClub(@RequestParam String name) {
        clubRepo.add(name);
        return "redirect:/";
    }

    @PostMapping("/club/delete/{id}")
    public String deleteClub(@PathVariable Long id) {
        clubRepo.delete(id);
        return "redirect:/";
    }

    @PostMapping("/amplua/new")
    public String addAmplua(@RequestParam String name) {
        ampluaRepo.add(name);
        return "redirect:/";
    }

    @PostMapping("/amplua/delete/{id}")
    public String deleteAmplua(@PathVariable Long id) {
        ampluaRepo.delete(id);
        return "redirect:/";
    }

    @PostMapping("/sportsman/delete/{id}")
    public String deleteSportsman(@PathVariable Long id) {
        sportsmanRepo.delete(id);
        return "redirect:/";
    }

    @GetMapping("/club/edit/{id}")
    public String editClubPage(@PathVariable Long id, Model model) {
        model.addAttribute("club", clubRepo.findById(id));
        return "edit_club"; // Потрібно створити цей файл (див. нижче)
    }

    @PostMapping("/club/update")
    public String updateClub(@RequestParam Long id, @RequestParam String name) {
        clubRepo.update(id, name);
        return "redirect:/";
    }

    @PostMapping("/sportsman/new")
    public String addSportsman(@RequestParam String name, 
                               @RequestParam Long clubId, 
                               @RequestParam Long ampluaId) {
        sportsmanRepo.add(name, clubId, ampluaId);
        return "redirect:/";
    }

    // --- РЕДАГУВАННЯ АМПЛУА ---

    @GetMapping("/amplua/edit/{id}")
    public String editAmpluaPage(@PathVariable Long id, Model model) {
        model.addAttribute("amplua", ampluaRepo.findById(id));
        return "edit_amplua";
    }

    @PostMapping("/amplua/update")
    public String updateAmplua(@RequestParam Long id, @RequestParam String name) {
        ampluaRepo.update(id, name);
        return "redirect:/";
    }

    // --- РЕДАГУВАННЯ СПОРТСМЕНІВ ---

    @GetMapping("/sportsman/edit/{id}")
    public String editSportsmanPage(@PathVariable Long id, Model model) {
        model.addAttribute("sportsman", sportsmanRepo.findById(id));
        model.addAttribute("clubs", clubRepo.findAll());     // Щоб вибрати новий клуб
        model.addAttribute("ampluas", ampluaRepo.findAll()); // Щоб вибрати нове амплуа
        return "edit_sportsman";
    }

    @PostMapping("/sportsman/update")
    public String updateSportsman(@RequestParam Long id, 
                                  @RequestParam String name,
                                  @RequestParam Long clubId,
                                  @RequestParam Long ampluaId) {
        sportsmanRepo.update(id, name, clubId, ampluaId);
        return "redirect:/";
    }
}