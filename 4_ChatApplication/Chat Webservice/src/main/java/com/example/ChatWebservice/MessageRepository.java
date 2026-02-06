package com.example.ChatWebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<TextMessage, Long> {

    // insert message
    @Procedure(procedureName = "Sp_Insert_Chat")
    void insertMessage(
            @Param("msg") String message,
            @Param("receivername") String receiver_name,
            @Param("userid") int userid
    );

    // retrieves receiver id
    @Procedure(procedureName = "Sp_Retrieve_Username")
    int selectReceiverId(
            @Param("username") String username
    );

    // display all messages
    @Procedure(procedureName = "Sp_Display_Chat")
    List<Object[]> displayMessages(
            @Param("userid1") int userId1,
            @Param("userid2") int userId2,
            @Param("rec1") String rec1,
            @Param("rec2") String rec2
    );

    // delete message
    @Procedure(procedureName = "Sp_Delete_Msg")
    void deleteMessage(
            @Param("chatid") int chatId
    );

    // edit message
    @Procedure(procedureName = "Sp_Update_Msg")
    void updateMessage(
            @Param("msg") String message,
            @Param("chatid") int chatId
    );
}
