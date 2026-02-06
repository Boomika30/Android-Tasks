package com.example.ChatWebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginUserRepository extends JpaRepository<LoginUser, Long> {

    // insert Login user
    @Procedure(procedureName = "Sp_Insert_Login")
    void insertLogin(
           @Param("regid") int regId
    );

    // logout login user
    @Procedure(procedureName = "Sp_Update_LogoutDT")
    void logoutUser(
            @Param("regid") int regId
    );
}
