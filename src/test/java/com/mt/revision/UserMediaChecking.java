//package com.mt.revision;
//
//import com.mt.auth.*;
//import com.mt.config.DatabaseConnection;
//import com.mt.controller.MediaController;
//import com.mt.controller.UserController;
//import com.mt.controller.UserMediaController;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.model.UserMedia;
//import com.mt.repository.*;
//import com.mt.service.*;
//import com.mt.util.BCryptPasswordHasher;
//import com.mt.util.PasswordHasher;
//
//import java.sql.Connection;
//
//public class UserMediaChecking {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepo = new JdbcUserRepository(connection);
//            MediaRepository mediaRepo = new JdbcMediaRepository(connection);
//            UserMediaRepository userMediaRepo = new JdbcUserMediaRepository(connection);
//
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            AuthenticationService authenService = new AuthenticationServiceLogic(userRepo, passwordHasher);
//            UserSession currentUser = new UserSession();
//            AuthorizationService authorService = new AuthorizationServiceLogic(currentUser);
//
//            UserService userService = new UserServiceLogic(userRepo, passwordHasher, currentUser);
//            MediaService mediaService = new MediaServiceLogic(mediaRepo);
//            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepo, currentUser, authorService);
//
//            UserController userController = new UserController(userService);
//            MediaController mediaController = new MediaController(mediaService);
//            UserMediaController userMediaController = new UserMediaController(userMediaService);
//
//            userController.createUser("alice123", "alice@test.com", "mysecret123");
//            Media media = mediaController.createMedia("Spider-Man", MediaType.MOVIE);
//
//            try {
//                UserMedia userMedia = userMediaController.createUserMedia(media);
//                System.out.println("[FAIL] Managed to create a User Media without logging in");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] User-Media creation denied. Please log in first!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                currentUser.login(authenService.login("alice123", "mysecret123"));
//                System.out.println("[SUCCESS] Logged in successfully");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Logged in failed!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            UserMedia userMedia = userMediaController.createUserMedia(media);
//            System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//
//            System.out.println();
//
//            try {
//                userMediaController.pauseMedia(userMedia);
//                System.out.println("[FAIL] User paused the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User failed to pause the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.completeMedia(userMedia);
//                System.out.println("[FAIL] User completed the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User failed to complete the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.dropMedia(userMedia);
//                System.out.println("[FAIL] User dropped the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User failed to drop the media from TODO");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.startMedia(userMedia);
//                System.out.println("[SUCCESS] User started the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to start the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.pauseMedia(userMedia);
//                System.out.println("[SUCCESS] User paused the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to pause the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.dropMedia(userMedia);
//                System.out.println("[SUCCESS] User dropped the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to drop the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.resumeMedia(userMedia);
//                System.out.println("[SUCCESS] User resumed the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to resume the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.completeMedia(userMedia);
//                System.out.println("[SUCCESS] User completed the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to complete the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.pauseMedia(userMedia);
//                System.out.println("[FAIL] User paused the media from COMPLETED");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User failed to pause the media from COMPLETED");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.dropMedia(userMedia);
//                System.out.println("[FAIL] User dropped the media from COMPLETED");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User failed to drop the media from COMPLETED");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.completeMedia(userMedia);
//                System.out.println("[FAIL] User completed the media from COMPLETED");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] User Media is already COMPLETED!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.replayMedia(userMedia);
//                System.out.println("[SUCCESS] User restarted the media");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//            } catch (IllegalArgumentException e) {
//                System.out.println("[FAIL] User failed to restart the media!");
//                System.out.println(userMediaController.findById(userMedia.getUserMediaId()));
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            System.out.println("Current User: " + currentUser.getCurrentUserUsername());
//
//            System.out.println();
//
//            System.out.println("Logging out....");
//
//            currentUser.logout();
//
//            userController.createUser("bob456", "bob@test.com", "mysecret456");
//
//            System.out.println();
//
//            try {
//                currentUser.login(authenService.login("bob456", "mysecret456"));
//                System.out.println("[SUCCESS] Logged in successfully");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Logged in failed!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            System.out.println("Current User: " + currentUser.getCurrentUserUsername());
//
//            System.out.println();
//
//            try {
//                userMediaController.startMedia(userMedia);
//                System.out.println("[FAIL] Bob accessed Alice's media!");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Bob failed to access Alice's media!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                userMediaController.existsById(userMedia.getUserMediaId());
//                System.out.println("[FAIL] Bob retrieved Alice's media!");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Bob failed to retrieve Alice's media!");
//                System.out.println(e.getMessage());
//            }
//
//            System.out.println();
//
//            try {
//                boolean deleted = userMediaController.deleteUserMedia(userMedia.getUserMediaId());
//                System.out.println("[FAIL] Bob deleted Alice's media!");
//                System.out.println("Deleted? " + deleted);
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Bob failed to delete Alice's media!");
//                System.out.println(e.getMessage());
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
