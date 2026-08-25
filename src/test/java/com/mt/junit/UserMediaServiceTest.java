//package com.mt.junit;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.model.User;
//import com.mt.model.UserMedia;
//import com.mt.repository.*;
//import com.mt.service.*;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class UserMediaServiceTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);
//            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepository);
//
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            UserService userService = new UserServiceLogic(userRepository);
//
//            User createdUser = userService.createUser("Tester", "tester@test.com", "passtest");
//            Media createdMedia = mediaService.createMedia("Testing Media", MediaType.BOOK);
//            UserMedia createdUserMedia = userMediaService.createUserMedia(new UserMedia(createdUser.getUserId(), createdMedia.getMediaId()));
//
//            System.out.println("Creation");
//            System.out.println("Created User: " + createdUser);
//            System.out.println("Created Media: " + createdMedia);
//            System.out.println("Created UserMedia: " + createdUserMedia);
//
//            System.out.println();
//
//            System.out.println("Finding by ID:");
//            System.out.println("Found User: " + userService.findUserById(createdUser.getUserId()));
//            System.out.println("Found Media: " + mediaService.findMediaById(createdMedia.getMediaId()));
//            System.out.println("Found User-Media " + userMediaService.findUserMediaById(createdUserMedia.getUserMediaId()));
//
//            System.out.println();
//
//            System.out.println("Finding All");
//            System.out.println("All Users: " + userService.findAllUsers());
//            System.out.println("All Media: " + mediaService.findAllMedia());
//            System.out.println("All User-Media: " + userMediaService.findAllUserMedia());
//
//            System.out.println();
//
//            System.out.println("Update");
//            userService.changeUsername(createdUser, "New Tester");
//            mediaService.changeMediaType(createdMedia, MediaType.SERIES);
//            userMediaService.startMedia(createdUserMedia);
//            System.out.println("Updated User: " + createdUser);
//            System.out.println("Updated Media: " + createdMedia);
//            System.out.println("Started UserMedia: " + createdUserMedia);
//            userMediaService.pauseMedia(createdUserMedia);
//            System.out.println("Paused UserMedia: " + createdUserMedia);
//            userMediaService.resumeMedia(createdUserMedia);
//            System.out.println("Resumed UserMedia: " + createdUserMedia);
//            userMediaService.completeMedia(createdUserMedia);
//            System.out.println("Completed UserMedia: " + createdUserMedia);
//
//            System.out.println();
//
//            System.out.println("Deletion:");
//            System.out.println("Deleted User-Media: " + userMediaService.deleteUserMedia(createdUser, createdMedia));
//            System.out.println("Deleted User: " + userService.deleteUserByUser(createdUser));
//            System.out.println("Deleted Media: " + mediaService.deleteMediaByMedia(createdMedia));
//
//            System.out.println();
//
//            System.out.println("Delete All");
//            System.out.println("All Users: " + userService.findAllUsers());
//            System.out.println("All Media: " + mediaService.findAllMedia());
//            System.out.println("All User-Media: " + userMediaService.findAllUserMedia());
//
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}
