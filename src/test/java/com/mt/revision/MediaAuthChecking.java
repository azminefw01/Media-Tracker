package com.mt.revision;

import com.mt.auth.*;
import com.mt.config.DatabaseConnection;
import com.mt.controller.MediaController;
import com.mt.controller.UserController;
import com.mt.controller.UserMediaController;
import com.mt.model.MediaType;
import com.mt.repository.*;
import com.mt.service.*;
import com.mt.util.BCryptPasswordHasher;
import com.mt.util.PasswordHasher;

import java.sql.Connection;

public class MediaAuthChecking {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
            UserRepository userRepository = new JdbcUserRepository(connection);
            UserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);

            PasswordHasher passwordHasher = new BCryptPasswordHasher();
            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);

            UserSession currentUser = new UserSession();
            AuthorizationService authorizationService = new AuthorizationServiceLogic(currentUser);

            MediaService mediaService = new MediaServiceLogic(mediaRepository, authorizationService);
            UserService userService = new UserServiceLogic(userRepository, passwordHasher, currentUser);
            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepository, currentUser, authorizationService);

            MediaController mediaController = new MediaController(mediaService);
            UserController userController = new UserController(userService);
            UserMediaController userMediaController = new UserMediaController(userMediaService);

            userController.createUser("alice123", "alice@test.com", "mysecret123");

//            try {
//                mediaController.createMedia("Spider-Man", MediaType.MOVIE);
//                System.out.println("[FAIL] Created a media without logging in");
//            } catch (AuthorizationException e) {
//                System.out.println("[PASS] Failed to create a media without logging in");
//            }
//
//            currentUser.login(authenticationService.login("alice123", "mysecret123"));
//
//            try {
//                mediaController.createMedia("Spider-Man", MediaType.MOVIE);
//                System.out.println("[PASS] Created a media by logging in");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to create a media without logging in");
//            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
