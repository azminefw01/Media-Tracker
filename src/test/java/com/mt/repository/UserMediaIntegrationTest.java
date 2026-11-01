//package com.mt.repository;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.*;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class UserMediaIntegrationTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            JdbcUserRepository userRepository = new JdbcUserRepository(connection);
//            JdbcMediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            JdbcUserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);
//
//            User alice = userRepository.save(new User("Alice", "tester1@test.com", "pass1"));
//            User bob = userRepository.save(new User("Bob", "tester2@test.com",  "pass2"));
//
//            Media spiderman = mediaRepository.save(new Media("Spider-Man: Brand New Day", MediaType.MOVIE));
//            Media witcher = mediaRepository.save(new Media("The Witcher 3", MediaType.GAME));
//            Media sherlock = mediaRepository.save(new Media("Sherlock Holmes: The Hound of Baskerville", MediaType.BOOK));
//            Media odyssey = mediaRepository.save(new Media("The Odyssey", MediaType.MOVIE));
//            Media elden = mediaRepository.save( new Media("Elden Ring", MediaType.GAME));
//            Media superman = mediaRepository.save(new Media("Superman Spider-Man Crossover issue # 1", MediaType.COMICS));
//            Media dbz = mediaRepository.save(new Media("Dragon Ball Z", MediaType.ANIME));
//            Media mentalist = mediaRepository.save(new Media("The Mentalist", MediaType.SERIES));
//
//            userMediaRepository.save(alice.getUserId(), spiderman.getMediaId());
//            userMediaRepository.save(bob.getUserId(), odyssey.getMediaId());
//            userMediaRepository.save(alice.getUserId(), witcher.getMediaId());
//            userMediaRepository.save(bob.getUserId(), elden.getMediaId());
//            userMediaRepository.save(alice.getUserId(), sherlock.getMediaId());
//            userMediaRepository.save(bob.getUserId(), superman.getMediaId());
////            userMediaRepository.save(alice.getUserId(), dbz.getMediaId());
//            UserMedia alize_dbz = userMediaRepository.save(alice.getUserId(), dbz.getMediaId());
//            userMediaRepository.save(bob.getUserId(), dbz.getMediaId());
//            userMediaRepository.save(alice.getUserId(), mentalist.getMediaId());
////            userMediaRepository.save(bob.getUserId(), mentalist.getMediaId());
//            UserMedia bob_mentalist = userMediaRepository.save(bob.getUserId(), mentalist.getMediaId());
//
//            for (User u : userRepository.findAll()) {
//                System.out.println(u);
//            }
//
//            System.out.println();
//
//            for (Media m : mediaRepository.findAll()) {
//                System.out.println(m);
//            }
//
//            System.out.println();
//
//            System.out.println("Alice:");
//
//            for (UserMedia um : userMediaRepository.findMediaByUser(alice)) {
//                System.out.println(um);
//            }
//
//            System.out.println();
//
//            System.out.println("Bob:");
//
//            for (UserMedia um : userMediaRepository.findMediaByUser(bob)) {
//                System.out.println(um);
//            }
//
//            System.out.println();
//
//            for (UserMedia um : userMediaRepository.findAllUserMedia()) {
//                System.out.println(um);
//            }
//
//            System.out.println();
//
//            System.out.println(userMediaRepository.findById(alize_dbz.getUserMediaId()));
//
//            System.out.println();
//
//            System.out.println(userMediaRepository.findById(bob_mentalist.getUserMediaId()));
//
//            System.out.println();
//
//            System.out.println(userMediaRepository.findById(alice.getUserId(), spiderman.getMediaId()));
//
//            System.out.println();
//
//            System.out.println(userMediaRepository.findById(bob.getUserId(), odyssey.getMediaId()));
//
//            System.out.println();
//
//            for (UserMedia um : userMediaRepository.findUserMediaByStatus(MediaStatus.TODO)) {
//                System.out.println(um);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//
//    }
//}
