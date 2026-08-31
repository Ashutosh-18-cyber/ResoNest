package com.kiot.resonest;


import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;

@Controller
public class MyAppController {

    private UserRepository userRepository;
    public MyAppController(UserRepository userRepository)
    {
        this.userRepository = userRepository ;
    }

    @PostMapping("/formData")
    public String formHandler(@ModelAttribute User user)
    {
        // To add form data into database
        userRepository.save(user);

//        redirectAttributes.addFlashAttribute("message","Record Inserted Successfully.... :)");

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            RedirectAttributes ra) {

        User user = userRepository.findByEmailAndPassword(email, password);

        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/home";
        } else {
            ra.addFlashAttribute("error", "Invalid Email or Password");
            return "redirect:/login";
        }
    }


    @GetMapping("/home")
    public String homePage(HttpSession session, HttpServletResponse response)
    {
        if (!SessionUtil.isLoggedIn(session)) {
            return "redirect:/login";
        }

        return "HomePage";
    }

    @GetMapping("/courses")
    public String coursePage(){

        return "CoursesPage";
    }

    @GetMapping("/resources")
    public String resourcePage(){

        return "ResourcesPage";
    }

    @GetMapping("/contact")
    public String contactPage(){

        return "ContactPage";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login_signupPage(){

        return "Login_SignUpPage";
    }


    @GetMapping("/byears")
    public String btechyearPage(){

        return "BtechYearsPage";
    }

    @GetMapping("/myears")
    public String mbayearsPage(){

        return "MbaYearsPage";
    }

    @GetMapping("/bsem1,2")
    public String btechsemPage(){

        return "BtechSem1,2Page";
    }

    @GetMapping("/bsem3,4")
    public String btechSemPage(){

        return "BtechSem3,4Page";
    }

    @GetMapping("/bsem5,6")
    public String BtechsemPage(){

        return "BtechSem5,6Page";
    }

    @GetMapping("/bsem7,8")
    public String BtechSemPage(){

        return "BtechSem7,8Page";
    }

    @GetMapping("/msem1,2")
    public String mbasemPage(){

        return "MbaSem1,2Page";
    }

    @GetMapping("/msem3,4")
    public String mbaSemPage(){

        return "MbaSem3,4Page";
    }

    @GetMapping("/bsub1")
    public String btechsub1Page(){

        return "BtechSub1Page";
    }

    @GetMapping("/bsub2")
    public String btechsub2Page(){

        return "BtechSub2Page";
    }

    @GetMapping("/bsub3")
    public String btechsub3Page(){

        return "BtechSub3Page";
    }

    @GetMapping("/bsub4")
    public String btechsub4Page(){

        return "BtechSub4Page";
    }

    @GetMapping("/bsub5")
    public String btechsub5Page(){

        return "BtechSub5Page";
    }

    @GetMapping("/bsub6")
    public String btechsub6Page(){

        return "BtechSub6Page";
    }

    @GetMapping("/bsub7")
    public String btechsub7Page(){

        return "BtechSub7Page";
    }

    @GetMapping("/bsub8")
    public String btechsub8Page(){

        return "BtechSub8Page";
    }

    @GetMapping("/msub1")
    public String mbasub1Page(){

        return "MbaSub1Page";
    }

    @GetMapping("/msub2")
    public String mbasub2Page(){

        return "MbaSub2Page";
    }

    @GetMapping("/sem3specialization")
    public String mbasem3specializationPage(){

        return "MbaSem3SpecializationPage";
    }

    @GetMapping("/marketing")
    public String mbasub3marketingPage(){

        return "MbaSub3MarketingPage";
    }

    @GetMapping("/finance")
    public String mbasub3financePage(){

        return "MbaSub3FinancePage";
    }

    @GetMapping("/humanresources")
    public String mbasub3humanresourcesPage(){

        return "MbaSub3HumanResourcesPage";
    }

    @GetMapping("/operations")
    public String mbasub3operationsPage(){

        return "MbaSub3OperationsPage";
    }

    @GetMapping("/sem4specialization")
    public String mbasem4specializationPage(){

        return "MbaSem4SpecializationPage";
    }

    @GetMapping("/marketing4")
    public String mbasub4marketingPage(){

        return "MbaSub4MarketingPage";
    }

    @GetMapping("/finance4")
    public String mbasub4financePage(){

        return "MbaSub4FinancePage";
    }

    @GetMapping("/humanresources4")
    public String mbasub4humanresourcesPage(){

        return "MbaSub4HumanResourcesPage";
    }

    @GetMapping("/operations4")
    public String mbasub4operationsPage(){

        return "MbaSub4OperationsPage";
    }

    @GetMapping("/cn")
    public String computerNetworks(){

        return "Subjects/Computer_Networks";
    }

    @GetMapping("/cd")
    public String compilerDesign(){

        return "Subjects/Compiler_Design";
    }

    @GetMapping("/spm")
    public String spm(){

        return "Subjects/SPM";
    }

    @GetMapping("/newnav")
    public String navigationNew(){

        return "fragments/NavigationNew";
    }
    





}
