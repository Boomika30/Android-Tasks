package com.example.ChatWebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // insert register user
    @Procedure(procedureName = "Sp_Reg_Insert")
    void insertSignUp(
            @Param("username") String username,
            @Param("phone") Long userPhone,
            @Param("pswd") String password
    );

    // select id for User login
    @Procedure(procedureName = "Sp_Ret_RegID")
    int selectRegId(
            @Param("username") String username,
            @Param("pswd") String password
    );

    // select id for update password
    @Procedure(procedureName = "Sp_Retrieve_Username")
    int selectUsername(
            @Param("username") String username
    );

    // insert updated password
    @Procedure(procedureName = "Sp_Update_Pswd")
    void updatePassword(
            @Param("pswd") String password,
            @Param("regid") int regId
    );
}
