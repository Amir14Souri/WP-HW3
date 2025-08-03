package org.example.wp3.controller;

import org.example.wp3.entity.Drawing;
import org.example.wp3.service.DrawingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/drawings")
public class DrawingController {
    @Autowired
    private DrawingService drawingService;

    @PostMapping("/{username}")
    public Drawing saveDrawing(@PathVariable String username, @RequestBody String jsonContent) {
        return drawingService.saveDrawing(username, jsonContent);
    }

    @GetMapping("/{username}")
    public Drawing getDrawing(@PathVariable String username) {
        return drawingService.getDrawingByUsername(username);
    }
}
