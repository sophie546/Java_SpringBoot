    package com.example.demo.Controller;

    import jakarta.servlet.http.HttpSession;
    import com.example.demo.model.UserProfile;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.*;
    import com.example.demo.repository.UserProfileRepository;

    import java.util.ArrayList;
    import java.util.List;

    @Controller
    public class HelloController {

        @Autowired
        private UserProfileRepository userProfileRepository;
        boolean isLogin = false;

        @GetMapping("/")
        public String index(HttpSession session,Model model) {
            session.setAttribute("name","Sophia");
            session.setAttribute("items", List.of("Coding","Gaming","Gym"));

            model.addAttribute("name","Sophia");
            model.addAttribute("websiteName","this Site");
            model.addAttribute("items", List.of("Coding","Gaming","Gym"));
            model.addAttribute("isLoggedIn",isLogin);
            return "index";
        }

        @GetMapping("/toggleLogin")
        public String toggleLogin(Model model) {
            isLogin = !isLogin;
            model.addAttribute("isLoggedIn",isLogin);
            isLogin = false;
            return "Login";
        }

        @GetMapping("/viewSettings")
        public String viewSettings(HttpSession session,Model model) {
            List<UserProfile> userProfiles = userProfileRepository.findAll();
            if(userProfiles.isEmpty()){
                userProfiles = new ArrayList<>();
            }
            session.setAttribute("userProfiles",userProfiles);
            model.addAttribute("userProfiles",userProfiles);
            return "viewSettings";
        }

        @PostMapping("/viewSettings/delete")
        public String deleteUser(@RequestParam Long id) {
            userProfileRepository.deleteById(id);
            return "redirect:/viewSettings";
        }


        @GetMapping("/profile")
      public String showProfile(HttpSession session,Model model){
            UserProfile userProfile = (UserProfile) session.getAttribute("userProfile");
            if(userProfile == null){
                userProfile = new UserProfile();
            }
            model.addAttribute("userProfile",userProfile);
            return "profile";
      }

      @PostMapping("/profile/userProfile")
      public String updateUserProfile(@ModelAttribute UserProfile userProfile,HttpSession session){
            session.setAttribute("userProfile",userProfile);
            userProfileRepository.save(userProfile);
            return "redirect:/profile";
      }

      @PostMapping("/updateProfile")
      public String updateProfile(@RequestParam Long id,HttpSession session,Model model){
            UserProfile userProfile = userProfileRepository.findById(id)
                            .orElse(new UserProfile());
            model.addAttribute("userProfile",userProfile);
            return "updateProfile";
      }

      @PostMapping("/EditProfile")
      public String editProfile(@ModelAttribute UserProfile userProfile,HttpSession session,Long id){
            UserProfile profileID = userProfileRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid ID"));

            profileID.setName(userProfile.getName());
            profileID.setHobbies(userProfile.getHobbies());
            profileID.setAge(userProfile.getAge());

            userProfileRepository.save(profileID);
            return "redirect:/viewSettings";
      }



         /*
        @PostMapping("/Profile/ParamInfos")
        public String otherInfos(
                @RequestParam ("place") String place,
                @RequestParam ("favNumber") int favNumber
                ,HttpSession session)
        {
            session.setAttribute("place",place);
            session.setAttribute("favNumber",favNumber);
            return "redirect:/profile";
        }
      */


        /*
         @GetMapping("/profile")
        public String showProfile(HttpSession session, Model model) {
            String name = (String) session.getAttribute("name");
            List<String> items = (List<String>) session.getAttribute("items");
            Integer age = (Integer) session.getAttribute("age");

            if(age==null){
                age=0;
            }

            model.addAttribute("age",age);
            model.addAttribute("name",name);
            model.addAttribute("items",items);
            return "profile";
        }


         @PostMapping("/profile/age")
        public String profile(@RequestParam("age") int age,Model model,HttpSession session) {
            session.setAttribute("age",age);
            return "redirect:/profile";
        }
         */


    }
