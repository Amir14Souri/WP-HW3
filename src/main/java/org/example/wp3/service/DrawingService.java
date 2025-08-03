package org.example.wp3.service;

import org.example.wp3.entity.Drawing;
import org.example.wp3.entity.User;
import org.example.wp3.repository.DrawingRepository;
import org.example.wp3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DrawingService {
    @Autowired
    private DrawingRepository drawingRepository;

    @Autowired
    private UserRepository userRepository;

    public Drawing saveDrawing(String username, String jsonContent) {
        User user = userRepository.findById(username).orElseThrow();
        Drawing drawing = Drawing.builder().jsonContent(jsonContent).user(user).build();
        user.setDrawing(drawing);
        return drawingRepository.save(drawing);
    }

    public Drawing getDrawingByUsername(String username) {
        return drawingRepository.findByUserUsername(username);
    }
}
