package com.mt.repository;

import com.mt.config.DatabaseConnection;
import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.User;
import com.mt.model.UserMedia;

import java.sql.Connection;
import java.sql.SQLException;

public class UpdateDeleteTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            JdbcUserRepository userRepository = new JdbcUserRepository(connection);
            JdbcMediaRepository mediaRepository = new JdbcMediaRepository(connection);
            JdbcUserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);

            User user1 = userRepository.save(new User("User 1", "tester1@test.com", "pass1"));
            User user2 = userRepository.save(new User("User 2", "tester2@test.com", "pass2"));
            User user3 = userRepository.save(new User("User 3", "tester3@test.com", "pass3"));
            User user4 = userRepository.save(new User("User 4", "tester4@test.com", "pass4"));
            User user5 = userRepository.save(new User("User 5", "tester5@test.com", "pass5"));


            Media movie1 = mediaRepository.save(new Media("Inception", MediaType.MOVIE));
            Media movie2 = mediaRepository.save(new Media("The Matrix", MediaType.MOVIE));
            Media movie3 = mediaRepository.save(new Media("Interstellar", MediaType.MOVIE));

            Media game1 = mediaRepository.save(new Media("The Witcher 3", MediaType.GAME));
            Media game2 = mediaRepository.save(new Media("Minecraft", MediaType.GAME));
            Media game3 = mediaRepository.save(new Media("Elden Ring", MediaType.GAME));

            Media anime1 = mediaRepository.save(new Media("Attack on Titan", MediaType.ANIME));
            Media anime2 = mediaRepository.save(new Media("Death Note", MediaType.ANIME));
            Media anime3 = mediaRepository.save(new Media("Fullmetal Alchemist: Brotherhood", MediaType.ANIME));

            Media series1 = mediaRepository.save(new Media("Breaking Bad", MediaType.SERIES));
            Media series2 = mediaRepository.save(new Media("Stranger Things", MediaType.SERIES));
            Media series3 = mediaRepository.save(new Media("The Office", MediaType.SERIES));

            Media book1 = mediaRepository.save(new Media("1984", MediaType.BOOK));
            Media book2 = mediaRepository.save(new Media("The Hobbit", MediaType.BOOK));
            Media book3 = mediaRepository.save(new Media("Dune", MediaType.BOOK));

            Media comics1 = mediaRepository.save(new Media("Watchmen", MediaType.COMICS));
            Media comics2 = mediaRepository.save(new Media("Batman: Year One", MediaType.COMICS));
            Media comics3 = mediaRepository.save(new Media("Spider-Man: Blue", MediaType.COMICS));


            UserMedia userMedia1 = userMediaRepository.save(user1.getUserId(), movie1.getMediaId());
            UserMedia userMedia2 = userMediaRepository.save(user1.getUserId(), game1.getMediaId());
            UserMedia userMedia3 = userMediaRepository.save(user1.getUserId(), anime1.getMediaId());

            UserMedia userMedia4 = userMediaRepository.save(user2.getUserId(), movie1.getMediaId());
            UserMedia userMedia5 = userMediaRepository.save(user2.getUserId(), movie2.getMediaId());
            UserMedia userMedia6 = userMediaRepository.save(user2.getUserId(), series1.getMediaId());

            UserMedia userMedia7 = userMediaRepository.save(user3.getUserId(), game1.getMediaId());
            UserMedia userMedia8 = userMediaRepository.save(user3.getUserId(), book1.getMediaId());
            UserMedia userMedia9 = userMediaRepository.save(user3.getUserId(), comics1.getMediaId());

            UserMedia userMedia10 = userMediaRepository.save(user4.getUserId(), anime1.getMediaId());
            UserMedia userMedia11 = userMediaRepository.save(user4.getUserId(), anime2.getMediaId());
            UserMedia userMedia12 = userMediaRepository.save(user4.getUserId(), comics2.getMediaId());

            UserMedia userMedia13 = userMediaRepository.save(user5.getUserId(), movie3.getMediaId());
            UserMedia userMedia14 = userMediaRepository.save(user5.getUserId(), game2.getMediaId());
            UserMedia userMedia15 = userMediaRepository.save(user5.getUserId(), book2.getMediaId());

            System.out.println("Deleting test | Deleting 'Inception' from User 1");

            System.out.println();


//            for (User u : userRepository.findAll()) {
//                System.out.println(u);
//            }
//
//            System.out.println();
//
            for (Media m : mediaRepository.findAll()) {
                System.out.println(m);
            }

            System.out.println();

            System.out.println("Before deleting");

            System.out.println();

            System.out.println("User 1");

            for (UserMedia um : userMediaRepository.findMediaByUser(user1)) {
                System.out.println(um);
            }

            System.out.println();

            System.out.println("User 2");

            for (UserMedia um : userMediaRepository.findMediaByUser(user2)) {
                System.out.println(um);
            }

            System.out.println();

            userMediaRepository.deleteByUserAndMedia(user1, movie1);

            System.out.println("After deleting");

            System.out.println();

            System.out.println("User 1");

            for (UserMedia um : userMediaRepository.findMediaByUser(user1)) {
                System.out.println(um);
            }

            System.out.println();

            System.out.println("User 2");

            for (UserMedia um : userMediaRepository.findMediaByUser(user2)) {
                System.out.println(um);
            }

            System.out.println();

            for (Media m : mediaRepository.findAll()) {
                System.out.println(m);
            }

            System.out.println();

            System.out.println("Updating Test | setting 'The Matrix' to 'The Lord of the Rings'");

            System.out.println();

            System.out.println("Before updating");

            System.out.println();

            System.out.println(movie2);

            movie2.setTitle("The Lord of the Rings");

            System.out.println();

            System.out.println("After updating");

            System.out.println();

            System.out.println(movie2);



        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
