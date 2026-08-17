//package com.mt.repository;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.model.User;
//
//import java.sql.Connection;
//
//public class MediaUserIntegrationTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            JdbcMediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            JdbcUserRepository userRepository = new JdbcUserRepository(connection);
//
//            User alice = userRepository.save(new User("Alice", "tester1@test.com", "pass1"));
//            User bob = userRepository.save(new User("Bob", "tester2@test.com",  "pass2"));
//
//            Long aliceId = alice.getUserId();
//            Long bobId = bob.getUserId();
//
//            Media spiderman = new Media("Spider-Man: Brand New Day", MediaType.MOVIE);
//            spiderman.setUserId(aliceId);
//            mediaRepository.save(spiderman);
//
//            Media witcher = new Media("The Witcher 3", MediaType.GAME);
//            witcher.setUserId(aliceId);
//            mediaRepository.save(witcher);
//
//            Media sherlock = new Media("Sherlock Holmes: The Hound of Baskerville", MediaType.BOOK);
//            sherlock.setUserId(aliceId);
//            mediaRepository.save(sherlock);
//
//            Media odyssey = new Media("The Odyssey", MediaType.MOVIE);
//            odyssey.setUserId(bobId);
//            mediaRepository.save(odyssey);
//
//            Media eldenring = new Media("Elden Ring", MediaType.GAME);
//            eldenring.setUserId(bobId);
//            mediaRepository.save(eldenring);
//
//            Media superman = new Media("Superman Spider-Man Crossover issue#1", MediaType.COMICS);
//            superman.setUserId(bobId);
//            mediaRepository.save(superman);
//
//
//            System.out.println("User 'Alice':");
//            System.out.println(alice);
//            System.out.println();
//            for (Media m : mediaRepository.findMediaByUser(aliceId)) {
//                System.out.println(m);
//            }
//
//            System.out.println();
//
//            System.out.println("User 'Bob':");
//            System.out.println(bob);
//            System.out.println();
//            for (Media m : mediaRepository.findMediaByUser(bobId)) {
//                System.out.println(m);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
