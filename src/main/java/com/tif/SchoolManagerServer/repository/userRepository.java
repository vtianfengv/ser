package com.tif.SchoolManagerServer.repository;

import com.tif.SchoolManagerServer.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface userRepository extends JpaRepository<UserInfo,Long> {
    Optional<UserInfo> findByNameAndPass(String name, String pass);

    //登录
    @Query("select u from UserInfo u where (u.code = ?1 or u.phone=?1) and u.pass = ?2")
    Optional<UserInfo> login(String spar, String pass);
}