package SpringBoot.Task_23.controller;


import SpringBoot.Task_23.dto.DriverLoginRequest;
import SpringBoot.Task_23.dto.DriverRegisterRequest;
import SpringBoot.Task_23.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody DriverRegisterRequest request) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody DriverLoginRequest request) {
        return ResponseEntity.ok(service.login(request));
    }

    @PutMapping("/availability")
    
    public ResponseEntity<?> updateAvailability(
            @RequestParam Boolean available,
            Authentication auth) {

        service.updateAvailability(auth.getName(), available);
        return ResponseEntity.ok("Updated");
    }

    @PutMapping("/status")
    public ResponseEntity<?> updateStatus(
            @RequestParam Boolean online,
            Authentication auth) {

        service.updateOnlineStatus(auth.getName(), online);
        return ResponseEntity.ok("Status updated");
    }

    @GetMapping("/available")
    public ResponseEntity<?> availableDrivers() {
        return ResponseEntity.ok(service.getAvailableDrivers());
    }
}
