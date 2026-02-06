package com.example.ChatWebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.EntityManager;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private LoginUserRepository loginUserRepository;
    private EntityManager entityManager;


    public UserService(UserRepository userRepository, EntityManager entityManager) {
        this.userRepository = userRepository;
        this.entityManager = entityManager;
    }

    public void  registerUser(User user) {
        userRepository.insertSignUp(user.getUsername(), user.getUserPhone(), user.getPassword());
    }

    // user login
    public int select_ID(String username, String password) {
        int regId = userRepository.selectRegId(username, password);
        loginUserRepository.insertLogin(regId);
        return regId;
    }

    public void logout_user(int regId) {
        loginUserRepository.logoutUser(regId);
    }

    // update password
    public int selectUsername(String username, String password) {
        int id = userRepository.selectUsername(username);
        if (id != 0){
            userRepository.updatePassword(password, id);
        }
        return id;
    }

    // retrieving receiver id
    public int getReceiverName(TextMessage textMessage) {
        int receiverId = messageRepository.selectReceiverId(textMessage.getReceiverName());
        return receiverId;
    }

    public void insert_Messages(TextMessage textMessage) {
        messageRepository.insertMessage(textMessage.getMessage(), textMessage.getReceiverName(), textMessage.getUserId());
    }

    @Transactional
    public List<TextMessage> displayMessages(int userId1, int userId2, String rec1, String rec2) {
        List<Object[]> messages = messageRepository.displayMessages(userId1, userId2, rec1, rec2);
        List<TextMessage> filteredMessages = new ArrayList<>();
        for (Object[] chat : messages){
            int chatId = (int) chat[0];
            String message = (String) chat[1];
            String receiverName = (String) chat[2];
            int userId = (int) chat[3];
            String chatted_dt = (String) chat[4];
            filteredMessages.add(new TextMessage(chatId, message, receiverName, userId, chatted_dt));
        }
        return filteredMessages;
    }

    public void deleteChatMessage(int chatId){
        messageRepository.deleteMessage(chatId);
    }

    public void updateChatMessage(String message, int chatId){
        messageRepository.updateMessage(message, chatId);
    }
}
