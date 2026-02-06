package com.example.ChatWebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Void> registerUser( @RequestBody User user) {
        userService.registerUser(user);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        int regId = userService.select_ID(loginRequest.getUsername(), loginRequest.getPassword());
        if (regId != 0) {
            return new ResponseEntity<>(new LoginResponse(regId), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Invalid Credential", HttpStatus.UNAUTHORIZED);
        }
    }

    @PutMapping("/logout")
    public ResponseEntity<Void> logoutUser(@RequestBody LoginUser loginUser) {
        userService.logout_user(loginUser.getRegId());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/updatePassword")
    public ResponseEntity<?> updatePassword(@RequestBody UpdatePassword updatePassword) {
        int id = userService.selectUsername(updatePassword.getUsername(), updatePassword.getPassword());
        return new ResponseEntity<>(new LoginResponse(id), HttpStatus.OK);
    }

    // to select the receiver name to whom you wants to text.
    @PostMapping("/selectReceiverName")
    public ResponseEntity<?> getReceiverId(@RequestBody TextMessage textMessage) {
        int receiverId = userService.getReceiverName(textMessage);
        return new ResponseEntity<>(receiverId, HttpStatus.OK);
    }

    @PostMapping("/insertMessage")
    public ResponseEntity<Void> insertMessages(@RequestBody TextMessage textMessage){
        userService.insert_Messages(textMessage);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/getAllMessages")
    public ResponseEntity<List<TextMessage>> getAllMessages(@RequestParam("userId1") int userId1,@RequestParam("userId2") int userId2, @RequestParam("rec1") String rec1, @RequestParam("rec2") String rec2){
        List<TextMessage> messages = userService.displayMessages(userId1, userId2, rec1, rec2);
        return new ResponseEntity<>(messages, HttpStatus.OK);
    }

    @PostMapping("/delete")
    public ResponseEntity<Void> deleteMessages(@RequestParam("chatId") int chatId){
        userService.deleteChatMessage(chatId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<Void> updateMessages(@RequestBody TextMessage textMessage){
        userService.updateChatMessage(textMessage.getMessage(), textMessage.getChatId());
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
