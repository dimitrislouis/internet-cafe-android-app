package gr.softeng.team14.dao;

import gr.softeng.team14.domain.User;

public interface UserDAO {
        void save(User user);
        User findByUsername(String username);
        boolean usernameExists(String username);
        boolean emailExists(String email);
    }

