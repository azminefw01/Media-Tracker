//package com.mt.revision;
//
//import com.mt.auth.*;
//import com.mt.config.DatabaseConnection;
//import com.mt.controller.MediaController;
//import com.mt.controller.UserController;
//import com.mt.controller.UserMediaController;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.repository.*;
//import com.mt.service.*;
//import com.mt.util.BCryptPasswordHasher;
//import com.mt.util.PasswordHasher;
//
//import java.sql.Connection;
//
//public class AuthorizationChecking {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepo = new JdbcUserRepository(connection);
//            MediaRepository mediaRepo = new JdbcMediaRepository(connection);
//            UserMediaRepository userMediaRepo = new JdbcUserMediaRepository(connection);
//
//            PasswordHasher passHash = new BCryptPasswordHasher();
//            AuthenticationService authenService = new AuthenticationServiceLogic(userRepo, passHash);
//            UserSession currentUser = new UserSession();
//            AuthorizationService authorService = new AuthorizationServiceLogic(currentUser);
//
//            UserService userService = new UserServiceLogic(userRepo, passHash, currentUser);
//            MediaService mediaService = new MediaServiceLogic(mediaRepo);
//            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepo, currentUser, authorService);
//
//            UserController userController = new UserController(userService);
//            MediaController mediaController = new MediaController(mediaService);
//            UserMediaController userMediaController = new UserMediaController(userMediaService);
//
//
//            try {
//                userMediaController.createUserMedia(new Media("Test", MediaType.MOVIE));
//                System.out.println("[FAIL] A logged out user has created a media!");
//            } catch (AuthorizationException e) {
//                System.out.println("[PASS] No User-Media was created!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.searchAndFilterUserMedia(null, null, null);
//                System.out.println("[FAIL] Logged out access was allowed!");
//            } catch (AuthorizationException e) {
//                System.out.println("[PASS] Logged out access was rejected!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            userController.createUser("alice123", "test1@test.com", "mysecret123");
//            userController.createUser("bob456", "test2@test.com",  "mysecret456");
//
//            currentUser.login(authenService.login("alice123", "mysecret123"));
//
//            System.out.println("Currently logged in as: " + currentUser.getCurrentUserUsername());
//
//            try {
//                userMediaController.searchAndFilterUserMedia(null, null, null);
//                System.out.println("[PASS] Logged in User accessed the combined search");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Logged in User could not access the combined search!");
//            }
//
//            System.out.println();
//
//            currentUser.logout();
//
//            try {
//                System.out.println("[FAIL] Currently logged in as: " + currentUser.getCurrentUserUsername());
//            } catch (IllegalStateException e) {
//                System.out.println("[PASS] No user logged in!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.searchAndFilterUserMedia(null, null, null);
//                System.out.println("[FAIL] Logged out access was allowed!");
//            } catch (AuthorizationException e) {
//                System.out.println("[PASS] Logged out access was rejected!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            currentUser.login(authenService.login("bob456", "mysecret456"));
//
//            System.out.println("Currently logged in as: " + currentUser.getCurrentUserUsername());
//
//            try {
//                userMediaController.searchAndFilterUserMedia(null, null, null);
//                System.out.println("[PASS] Logged in User accessed the combined search");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Logged in User could not access the combined search!");
//            }
//
//            System.out.println();
//
//            currentUser.logout();
//
//            try {
//                System.out.println("[FAIL] Currently logged in as: " + currentUser.getCurrentUserUsername());
//            } catch (IllegalStateException e) {
//                System.out.println("[PASS] No user logged in!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                currentUser.login(authenService.login("alice123", "msecret123"));
//                System.out.println("[FAIL] Accepted the wrong password!");
//            } catch (IllegalArgumentException e) {
//                System.out.println(currentUser.isLoggedIn() ? "[FAIL] Session logged in from the wrong password!" : "[PASS] Incorrect password rejected! | Session remains logged out!");;
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            Media aliceMedia = mediaController.createMedia("Alice Tese", MediaType.MOVIE);
//            Media bobMedia = mediaController.createMedia("Bob Test", MediaType.BOOK);
//
//            currentUser.login(authenService.login("alice123", "mysecret123"));
//
//            userMediaController.createUserMedia(aliceMedia);
//
//            currentUser.logout();
//
//            currentUser.login(authenService.login("bob456", "mysecret456"));
//
//            userMediaController.createUserMedia(bobMedia);
//
//            currentUser.logout();
//
//            currentUser.login(authenService.login("alice123", "mysecret123"));
//
//            try {
//                System.out.println(userMediaController.searchAndFilterUserMedia(null, null, null));
//                System.out.println("[PASS] Successfully retrieved Alice's media!");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to retrieve Alice's media!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            currentUser.logout();
//
//            currentUser.login(authenService.login("bob456", "mysecret456"));
//
//            try {
//                System.out.println(userMediaController.searchAndFilterUserMedia(null, null, null));
//                System.out.println("[PASS] Successfully retrieved Bob's media!");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to retrieve Bob's media!");
//                System.out.println(e.getMessage());
//            }
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
