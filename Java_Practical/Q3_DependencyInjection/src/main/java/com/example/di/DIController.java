package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DIController {

    // field injected service
    @Autowired
    private NotificationServiceField fieldService;

    private final NotificationServiceConstructor constructorService;
    private final NotificationServiceSetter setterService;

    // constructor injection for the other two
    @Autowired
    public DIController(NotificationServiceConstructor constructorService,
                        NotificationServiceSetter setterService) {
        this.constructorService = constructorService;
        this.setterService = setterService;
    }

    @GetMapping("/test")
    public String test() {
        String msg = "Test";
        StringBuilder sb = new StringBuilder();
        sb.append(fieldService.notify(msg)).append("\n");
        sb.append(constructorService.notify(msg)).append("\n");
        sb.append(setterService.notify(msg));
        return sb.toString();
    }
}
