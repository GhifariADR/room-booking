package com.explore.securityApp.controller;

import com.explore.securityApp.dto.ApiResponse;
import com.explore.securityApp.dto.room.CreateRoomRequest;
import com.explore.securityApp.dto.room.RoomAvailabilityRequest;
import com.explore.securityApp.dto.room.RoomRegisterRequest;
import com.explore.securityApp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/room")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<?>> roomRegister(@Valid @RequestBody RoomRegisterRequest request){
        return ResponseEntity.ok().body(roomService.register(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/update")
    public ResponseEntity<ApiResponse<?>> updateRoom(@Valid @RequestBody CreateRoomRequest request){
        return ResponseEntity.ok().body(roomService.updateRoom(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/updateStatus/{id}")
    public ResponseEntity<ApiResponse<?>> updateRoomStatus(@Valid @PathVariable Long id){
        return ResponseEntity.ok().body(roomService.updateStatus(id));
    }

    @PostMapping("/getAvailability")
    public ResponseEntity<ApiResponse<?>> getAvailability(@Valid @RequestBody RoomAvailabilityRequest request){
        return ResponseEntity.ok().body(roomService.getAvailability(request));
    }

}
