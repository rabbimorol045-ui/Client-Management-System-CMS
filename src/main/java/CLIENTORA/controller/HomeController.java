
package CLIENTORA.controller;

import CLIENTORA.model.User;
import CLIENTORA.model.Client;
import CLIENTORA.repository.ClientRepository;
import CLIENTORA.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public HomeController(
            ClientRepository clientRepository,
            UserRepository userRepository) {

        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));

        List<Client> clients = clientRepository.findByUser(user);

        long totalClients = clients.size();

        long activeClients = clients.stream()
                .filter(client -> "Active".equalsIgnoreCase(client.getStatus()))
                .count();

        long inactiveClients = clients.stream()
                .filter(client -> "Inactive".equalsIgnoreCase(client.getStatus()))
                .count();

        model.addAttribute("user", user);
        model.addAttribute("userName", user.getName());
        model.addAttribute("userEmail", user.getEmail());

        model.addAttribute("clients", clients);
        model.addAttribute("totalClients", totalClients);
        model.addAttribute("activeClients", activeClients);
        model.addAttribute("inactiveClients", inactiveClients);

        return "dashboard";
    }

    // Projects Page
    @GetMapping("/projects")
    public String projects(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));

        model.addAttribute("user", user);
        model.addAttribute("userName", user.getName());
        model.addAttribute("userEmail", user.getEmail());

        return "projects";
    }

    // Meetings Page
    @GetMapping("/meetings")
    public String meetings(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));

        model.addAttribute("user", user);
        model.addAttribute("userName", user.getName());
        model.addAttribute("userEmail", user.getEmail());

        return "meetings";
    }

    // Settings Page
    @GetMapping("/settings")
    public String settings(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));

        model.addAttribute("user", user);
        model.addAttribute("userName", user.getName());
        model.addAttribute("userEmail", user.getEmail());

        return "settings";
    }
}
