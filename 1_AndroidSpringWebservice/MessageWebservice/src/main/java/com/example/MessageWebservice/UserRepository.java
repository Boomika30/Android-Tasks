package com.example.MessageWebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Procedure(procedureName = "sp_insert_sign_up")
    void insertSignUp(
            @Param("user_names") String username,
            @Param("email_id") String email,
            @Param("phone_number") Long userPhone,
            @Param("pass_word") String password,
            @Param("confirm_password") String confirmPassword
    );

    @Procedure(procedureName = "sp_update_pswd_basedon_emailid")
    void updateEmail(
            @Param("pass_word") String password,
            @Param("confirm_password") String confirmPassword,
            @Param("email_id") String email
    );

    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}
