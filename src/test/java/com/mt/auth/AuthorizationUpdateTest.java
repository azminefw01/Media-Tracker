//package com.mt.auth;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.model.User;
//import com.mt.model.UserMedia;
//import com.mt.repository.*;
//import com.mt.service.*;
//import com.mt.util.BCryptPasswordHasher;
//import com.mt.util.PasswordHasher;
//
//import java.sql.Connection;
//
//public class AuthorizationUpdateTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            UserMediaRepository userMediaRepository  = new JdbcUserMediaRepository(connection);
//
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);
//
//            UserService userService = new UserServiceLogic(userRepository, passwordHasher);
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//
//            User alice = userService.createUser("Alice", "alice@test.com", "MySecret123!");
//            User bob = userService.createUser("Bob", "bob@test.com", "MySecret456!");
//
//            System.out.println("Created Users");
//            System.out.println("Alice: " + alice);
//            System.out.println("Alice password: " + alice.getPasswordHash());
//            System.out.println("Bob: " + bob);
//            System.out.println("Bob password: " + bob.getPasswordHash());
//
//            System.out.println();
//
//            User aliceLoggedIn = authenticationService.login("Alice", "MySecret123!");
//            UserSession aliceCurrentUser = new UserSession(aliceLoggedIn);
//            AuthorizationService aliceAuthorized = new AuthorizationServiceLogic(aliceCurrentUser);
//
//            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepository, aliceCurrentUser, aliceAuthorized);
//
//            Media spiderman = mediaService.createMedia("Spider-Man: Brand New Day", MediaType.MOVIE);
//            Media witcher = mediaService.createMedia("The Witcher 3", MediaType.GAME);
//            Media sherlock = mediaService.createMedia("Sherlock Holmes: The Hound of Baskerville", MediaType.BOOK);
//            Media odyssey = mediaService.createMedia("The Odyssey", MediaType.MOVIE);
//            Media elden = mediaService.createMedia("Elden Ring", MediaType.GAME);
//            Media superman = mediaService.createMedia("Superman Spider-Man Crossover issue # 1", MediaType.COMICS);
//            Media dbz = mediaService.createMedia("Dragon Ball Z", MediaType.ANIME);
//
//            UserMedia alice1 = userMediaService.createUserMedia(new UserMedia(alice.getUserId(), spiderman.getMediaId()));
//            UserMedia bob1 = userMediaService.createUserMedia(new UserMedia(bob.getUserId(), odyssey.getMediaId()));
//            UserMedia alice2 = userMediaService.createUserMedia(new UserMedia(alice.getUserId(), witcher.getMediaId()));
//            UserMedia bob2 = userMediaService.createUserMedia(new UserMedia(bob.getUserId(), elden.getMediaId()));
//            UserMedia alice3 = userMediaService.createUserMedia(new UserMedia(alice.getUserId(), sherlock.getMediaId()));
//            UserMedia bob3 = userMediaService.createUserMedia(new UserMedia(bob.getUserId(), superman.getMediaId()));
//            UserMedia alice4 = userMediaService.createUserMedia(new UserMedia(alice.getUserId(), dbz.getMediaId()));
//            UserMedia bob4 = userMediaService.createUserMedia(new UserMedia(bob.getUserId(), dbz.getMediaId()));
//
//            mediaService.findAllMedia()
//                    .stream()
//                    .forEach(System.out::println);
//
//            System.out.println();
//
//            System.out.println("Updating Alice's media");
//            try {
//                System.out.println(alice1);
//                userMediaService.startMedia(alice1);
//                System.out.println(alice1);
//                userMediaService.completeMedia(alice1);
//                System.out.println(alice1);
//                System.out.println("Successfully authorized to update Alice's media");
//            } catch (AuthorizationException e) {
//                System.out.println("Failed to authorize Alice!");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println();
//
//            System.out.println("Updating Bob's media");
//            try {
//                System.out.println(bob1);
//                userMediaService.startMedia(bob1);
//                System.out.println(bob1);
//                userMediaService.completeMedia(bob1);
//                System.out.println(bob1);
//                System.out.println("Failed!: Alice incorrectly authorized to update Bob's media!");
//            } catch (AuthorizationException e) {
//                System.out.println("Success! : ALice couldn't authorize to update Bob's media!");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
