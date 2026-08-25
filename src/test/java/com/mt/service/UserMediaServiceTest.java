//package com.mt.service;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.model.User;
//import com.mt.model.UserMedia;
//import com.mt.repository.*;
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
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            UserService userService = new UserServiceLogic(userRepository);
//
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//
//            Media media = mediaService.createMedia("Test Media", MediaType.MOVIE);
//            User user = userService.createUser("Test User", "test.com", "password");
//            UserMedia userMedia = userMediaService.createUserMedia(new UserMedia(user.getUserId(), media.getMediaId()));
//
//            System.out.println(userMedia);
//
//            userMediaService.startMedia(userMedia);
//
//            System.out.println(userMedia);
//
//            userMediaService.completeMedia(userMedia);
//
//            System.out.println(userMedia);
//
//            userMediaService.replayMedia(userMedia);
//
//            System.out.println(userMedia);
//
//            userMediaService.pauseMedia(userMedia);
//
//            System.out.println(userMedia);
//
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}
