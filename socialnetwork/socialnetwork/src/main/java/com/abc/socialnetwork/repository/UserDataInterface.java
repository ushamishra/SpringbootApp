package com.abc.socialnetwork.repository;

import com.abc.socialnetwork.entities.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDataInterface extends JpaRepository<UserData,Long> {
}
