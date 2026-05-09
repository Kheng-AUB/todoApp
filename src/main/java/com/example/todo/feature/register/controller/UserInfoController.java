package com.example.todo.feature.register.controller;

import com.example.todo.feature.register.entity.UserInfo;
import com.example.todo.feature.register.service.UserInfoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class UserInfoController {

    @Autowired
    UserInfoService userInfoService;

    @RequestMapping("/")
    public String loadForm(Model model) {
        model.addAttribute("userInfo", new UserInfo());
        return "register";
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(@ModelAttribute @Valid UserInfo userInfo, BindingResult result, Model model){
        if(result.hasErrors()){
            return "register";
        }

        model.addAttribute("username", userInfo.getUserName());
        userInfoService.register(userInfo);
        return "welcome";
    }

    // Show Login Page
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
    // Process Login
    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {

        UserInfo user = userInfoService.findByUsername(username);

        if (user == null || !userInfoService.checkPassword(password, user.getPassword())) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }

        // ADMIN Login → Show Dashboard with all users
        if ("ADMIN".equalsIgnoreCase(user.getUserName())) {
            model.addAttribute("userInfo", user);
            model.addAttribute("users", userInfoService.getAllUsers());   // Pass all users
            return "dashboard";
        }

        // Normal User Login
        model.addAttribute("username", user.getUserName());
        return "welcome";
    }

    // ==================== ADMIN - Dashboard ====================
//    @GetMapping("/dashboard")
//    public String showDashboard(Model model) {
//        model.addAttribute("users", userInfoService.getAllUsers());
//        return "dashboard";
//    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model){
        UserInfo user = userInfoService.findById(id);
        if (user == null){
            return "redirect:/dashboard";
        }

        model.addAttribute("userInfo", user);
        return "edit-user";
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute UserInfo userInfo,
                             BindingResult result,
                             Model model) {

        // Fetch existing user
        UserInfo existing = userInfoService.findById(userInfo.getId());
        if (existing == null) {
            return "redirect:/dashboard";
        }

        // Manually copy only allowed fields + keep password
        existing.setUserName(userInfo.getUserName());
        existing.setEmail(userInfo.getEmail());
        existing.setUpdateDate(LocalDateTime.now());
        // Password remains unchanged

        // Validate manually only on username and email
        if (userInfo.getUserName() == null || userInfo.getUserName().trim().isEmpty()) {
            result.rejectValue("userName", "error.userName", "Username is required");
        }
        if (userInfo.getEmail() == null || userInfo.getEmail().trim().isEmpty()) {
            result.rejectValue("email", "error.email", "Email is required");
        }

        if (result.hasErrors()) {
            model.addAttribute("userInfo", existing);
            return "edit-user";
        }

        // If no errors → Update
        userInfoService.updateUser(existing);
        return "redirect:/dashboard";
    }

    // ==================== DELETE USER ====================
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userInfoService.deleteById(id);
        return "redirect:/dashboard";
    }

    // Toggle Active Status
    @PostMapping("/toggle-status/{id}")
    public String toggleStatus(@PathVariable Long id) {
        userInfoService.toggleUserStatus(id);
        return "redirect:/dashboard";
    }

}
