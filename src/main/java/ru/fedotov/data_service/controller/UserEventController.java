package ru.fedotov.data_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.fedotov.data_service.entity.UserEventEntity;
import ru.fedotov.data_service.repository.UserEventRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api")
public class UserEventController {
    
    @Autowired
    private UserEventRepository userEventRepository;

    // GET /api/events - все события
    @GetMapping("/events")
    public ResponseEntity<List<Map<String, String>>> getEvents() {
        try {
            List<UserEventEntity> events = userEventRepository.findAll();
            List<Map<String, String>> response = new ArrayList<>();

            for (UserEventEntity event : events) {
                Map<String, String> map = new HashMap<>();
                map.put("id", event.getId().toString());
                map.put("eventType", event.getEventType());
                map.put("eventTime", event.getEventTime().toString());
                map.put("userId", event.getUserId());
                map.put("details", event.getDetails());
                response.add(map);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // POST /api/events - создать событие
    @PostMapping("/events")
    public ResponseEntity<Map<String, String>> createEvent(@RequestBody Map<String, String> request) {
        try {
            UserEventEntity event = new UserEventEntity();
            event.setEventType(request.get("eventType"));
            event.setUserId(request.get("userId"));
            event.setDetails(request.get("details"));
            event.setEventTime(LocalDateTime.now());
            
            UserEventEntity savedEvent = userEventRepository.save(event);
            
            Map<String, String> response = new HashMap<>();
            response.put("id", savedEvent.getId().toString());
            response.put("message", "Event created successfully");
            response.put("eventType", savedEvent.getEventType());
            response.put("userId", savedEvent.getUserId());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to create event: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    // GET /api/events/{id} - событие по ID
    @GetMapping("/events/{id}")
    public ResponseEntity<Map<String, String>> getEventById(@PathVariable Long id) {
        try {
            Optional<UserEventEntity> event = userEventRepository.findById(id);
            
            if (event.isPresent()) {
                Map<String, String> response = new HashMap<>();
                response.put("id", event.get().getId().toString());
                response.put("eventType", event.get().getEventType());
                response.put("eventTime", event.get().getEventTime().toString());
                response.put("userId", event.get().getUserId());
                response.put("details", event.get().getDetails());
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Event not found with id: " + id);
                return ResponseEntity.status(404).body(error);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Internal server error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    // DELETE /api/events/{id} - удалить событие
    @DeleteMapping("/events/{id}")
    public ResponseEntity<Map<String, String>> deleteEvent(@PathVariable Long id) {
        try {
            if (userEventRepository.existsById(id)) {
                userEventRepository.deleteById(id);
                Map<String, String> response = new HashMap<>();
                response.put("message", "Event deleted successfully");
                response.put("id", id.toString());
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Event not found with id: " + id);
                return ResponseEntity.status(404).body(error);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to delete event: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    // GET /api/events/count - количество событий
    @GetMapping("/events/count")
    public ResponseEntity<Map<String, Long>> getEventsCount() {
        try {
            long count = userEventRepository.count();
            Map<String, Long> response = new HashMap<>();
            response.put("count", count);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Long> error = new HashMap<>();
            error.put("error", -1L);
            return ResponseEntity.internalServerError().body(error);
        }
    }
}
