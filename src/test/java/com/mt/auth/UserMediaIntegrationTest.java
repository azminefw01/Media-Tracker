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
//import java.util.Scanner;
//
//public class UserMediaIntegrationTest {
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
//            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepository);
//
//            Scanner scanner = new Scanner(System.in);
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
//            System.out.println("Enter Username: ");
//            String aliceUsername = scanner.nextLine();
//            System.out.println("Enter Password: ");
//            String alicePassword = scanner.nextLine();
//
//            System.out.println();
//
//            User aliceLoggedIn = authenticationService.login(aliceUsername, alicePassword);
//
//            System.out.println("Logging in....");
//
//            System.out.println();
//
//            UserSession aliceCurrentUser = new UserSession(aliceLoggedIn);
//
//            userMediaService.findAllUserMediaByUser(aliceCurrentUser.getCurrentUser())
//                    .stream()
//                    .forEach(System.out::println);
//
//            System.out.println();
//
//            aliceCurrentUser.logout();
//
//            System.out.println("Logging out...");
//
//            System.out.println();
//
//            System.out.printf("Enter Username: ");
//            String bobUsername = scanner.nextLine();
//            System.out.println("Enter Password: ");
//            String bobPassword = scanner.nextLine();
//
//            System.out.println();
//
//            User bobLoggedIn = authenticationService.login(bobUsername, bobPassword);
//
//            System.out.println("Logging in...");
//
//            UserSession bobCurrentUser = new UserSession(bobLoggedIn);
//
//            userMediaService.findAllUserMediaByUser(bobCurrentUser.getCurrentUser())
//                    .stream()
//                    .forEach(System.out::println);
//
//            System.out.println();
//
//            bobCurrentUser.logout();
//
//            System.out.println("Logging out...");
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
