
package CLIENTORA.controller;

import CLIENTORA.model.Client;
import CLIENTORA.model.User;
import CLIENTORA.repository.ClientRepository;
import CLIENTORA.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClientController {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public ClientController(
            ClientRepository clientRepository,
            UserRepository userRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    // Get Logged-in User
    private User getLoggedInUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("Logged-in user not found"));
    }

    // Client List
    @GetMapping("/clients")
    public String listClients(
            Authentication authentication,
            Model model) {

        User user = getLoggedInUser(authentication);

        model.addAttribute("clients",
                clientRepository.findByUser(user));

        return "clients";
    }

    // Registration Form
    @GetMapping("/clients/new")
    public String newClient(Model model) {
        model.addAttribute("client", new Client());
        return "client-form";
    }

    // Save New Client
    @PostMapping("/clients/save")
    public String saveClient(
            @ModelAttribute Client client,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        client.setId(null);
        client.setUser(user);

        clientRepository.save(client);

        return "redirect:/clients";
    }

    // Edit Client
    @GetMapping("/clients/edit/{id}")
    public String editClient(
            @PathVariable Long id,
            Authentication authentication,
            Model model) {

        User user = getLoggedInUser(authentication);

        Client client = clientRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new IllegalArgumentException("Client not found"));

        model.addAttribute("client", client);

        return "client-form";
    }

    // Update Client
    @PostMapping("/clients/update/{id}")
    public String updateClient(
            @PathVariable Long id,
            @ModelAttribute Client client,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        Client existingClient =
                clientRepository.findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new IllegalArgumentException("Client not found"));

        existingClient.setName(client.getName());
        existingClient.setEmail(client.getEmail());
        existingClient.setPhone(client.getPhone());
        existingClient.setStatus(client.getStatus());

        clientRepository.save(existingClient);

        return "redirect:/clients";
    }

    // Delete Client
    @PostMapping("/clients/delete/{id}")
    public String deleteClient(
            @PathVariable Long id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        Client client = clientRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new IllegalArgumentException("Client not found"));

        clientRepository.delete(client);

        return "redirect:/clients";
    }
}
