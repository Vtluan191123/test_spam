package vn.vtluan.test_spam_warehouse.controller;

import org.springframework.web.bind.annotation.*;
import vn.vtluan.test_spam_warehouse.services.LiveKitTokenService;

import java.util.Map;


@RestController
@RequestMapping("/api/livekit")
public class LiveKitController {

    private final LiveKitTokenService tokenService;

    public LiveKitController(LiveKitTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @GetMapping("/token")
    public Map<String, String> getToken(
            @RequestParam String room,
            @RequestParam String identity
    ) {
        String token = tokenService.createToken(room, identity);
        return Map.of("token", token);
    }
}
