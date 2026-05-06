package SpringBoot.Task_23.service;


import SpringBoot.Task_23.dto.DriverLoginRequest;
import SpringBoot.Task_23.dto.DriverRegisterRequest;
import SpringBoot.Task_23.entity.Driver;
import SpringBoot.Task_23.repository.DriverRepository;
import SpringBoot.Task_23.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public DriverService(DriverRepository repo,
                         PasswordEncoder encoder,
                         JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(DriverRegisterRequest request) {

        if (repo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Driver driver = new Driver();
        driver.setName(request.getName());
        driver.setEmail(request.getEmail());
        driver.setPhone(request.getPhone());
        driver.setVehicleNumber(request.getVehicleNumber());
        driver.setVehicleType(request.getVehicleType());

        driver.setPassword(encoder.encode(request.getPassword()));

        driver.setAvailable(false);
        driver.setOnline(false);
        driver.setOnRide(false);

        repo.save(driver);

        return "Driver registered successfully";
    }

    public String login(DriverLoginRequest request) {

        Driver driver = repo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (!encoder.matches(request.getPassword(), driver.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(driver.getEmail());
    }

    public void updateAvailability(String email, Boolean available) {
        Driver driver = repo.findByEmail(email).get();

        if (!driver.getOnline()) {
            throw new RuntimeException("Driver is offline");
        }

        driver.setAvailable(available);
        repo.save(driver);
    }

    public void updateOnlineStatus(String email, Boolean online) {
        Driver driver = repo.findByEmail(email).get();

        driver.setOnline(online);

        if (!online) {
            driver.setAvailable(false);
            driver.setOnRide(false);
        }

        repo.save(driver);
    }

    public List<Driver> getAvailableDrivers() {
        return repo.findByAvailableTrueAndOnlineTrue();
    }
}
