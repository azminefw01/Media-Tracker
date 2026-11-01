//// CRUD = "Create Read Update Delete"
//
//package com.mt.auth;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.service.*;
//import com.mt.repository.*;
//import com.mt.model.*;
//import com.mt.util.*;
//
//import java.sql.Connection;
//
//public class AuthorizationCRUDTest {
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
//            User alice = userService.createUser("Alice1", "alice@test.com", "MySecret123!");
//            User bob = userService.createUser("Bob123", "bob@test.com", "MySecret456!");
//
//            System.out.println("Created Users");
//            System.out.println("Alice: " + alice);
//            System.out.println("Alice password: " + alice.getPasswordHash());
//            System.out.println("Bob: " + bob);
//            System.out.println("Bob password: " + bob.getPasswordHash());
//
//            System.out.println();
//
//            User aliceLoggedIn = authenticationService.login("Alice1", "MySecret123!");
//            UserSession aliceCurrentUser = new UserSession(aliceLoggedIn);
//            AuthorizationService aliceAuthorized = new AuthorizationServiceLogic(aliceCurrentUser);
//            UserMediaService aliceUMS = new UserMediaServiceLogic(userMediaRepository, aliceCurrentUser, aliceAuthorized);
//
//            User bobloggedIn = authenticationService.login("Bob123", "MySecret456!");
//            UserSession bobCurrentUser = new UserSession(bobloggedIn);
//            AuthorizationService bobAuthorized = new AuthorizationServiceLogic(bobCurrentUser);
//            UserMediaService bobUMS = new UserMediaServiceLogic(userMediaRepository, bobCurrentUser, bobAuthorized);
//
//            Media spiderman = mediaService.createMedia("Spider-Man: Brand New Day", MediaType.MOVIE);
//            Media sherlock = mediaService.createMedia("Sherlock Holmes: The Hound of Baskerville", MediaType.BOOK);
//            Media witcher = mediaService.createMedia("The Witcher 3", MediaType.GAME);
//            Media odyssey = mediaService.createMedia("The Odyssey", MediaType.MOVIE);
//
//            System.out.println("Created Media");
//            mediaRepository.findAll()
//                    .stream().forEach(System.out::println);
//
//            System.out.println();
//
//            System.out.println("Test A [Creation]");
//
//            System.out.println("Sub-Test 1: Alice creating a User-Media for her own library");
//            try {
//                UserMedia alice1 = aliceUMS.createUserMedia(spiderman);
//                System.out.println("[SUCCESS] Successfully Created User-Meda for her own library");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to create User-Media for her own library");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-Test 2: Alice creating a User-Meda for Bob's library");
////            try {
////                UserMedia bob1 = aliceUMS.createUserMedia(new UserMedia(bob.getUserId(), witcher.getMediaId()));
////                System.out.println("[FAIL] Alice incorrectly created media for Bob's library");
////            } catch (AuthorizationException e) {
////                System.out.println("[SUCCESS] Alice could not create User-Media for Bob's library");
////                System.out.println("Reason: " + e.getMessage());
////            }
//
//            System.out.println();
//
//            UserMedia alice2 = aliceUMS.createUserMedia(sherlock);
//            UserMedia bob1 = bobUMS.createUserMedia(witcher);
//            UserMedia bob2 = bobUMS.createUserMedia(odyssey);
//
//            System.out.println("Admin test - All User-Media");
//
//            aliceUMS.findAllUserMedia()
//                    .stream()
//                    .forEach(System.out::println);
//
//            System.out.println();
//
//            System.out.println("Test B [Reading]");
//
//            System.out.println("Sub-test 3: Alice requesting her own User-Media");
//            try {
//                System.out.println(aliceUMS.findUserMediaById(alice2.getUserMediaId()));
//                System.out.println("[SUCCESS] Successfully requested her own User-Media");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to request her own User-Media");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-test 4: Alice requesting Bob's User-Media");
//            try {
//                System.out.println(aliceUMS.findUserMediaById(bob1.getUserMediaId()));
//                System.out.println("[FAIL] Alice incorrectly accessed media from Bob's library");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice failed to access media from Bob's library");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-test 5: Alice requesting her own media list");
//            try {
//                aliceUMS.findAllUserMediaByUser(alice)
//                        .stream()
//                        .forEach(System.out::println);
//                System.out.println("[SUCCESS] Successfully found all User-Media for Alice");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to find all User-Media for Alice");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-test 6: Alice requesting Bob's User-Media list");
//            try {
//                aliceUMS.findAllUserMediaByUser(bob);
//                System.out.println("[FAIL] Alice incorrectly accessed Bob's library");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice failed to access Bob's library");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println();
//
//            System.out.println("Test C [Updating]");
//
//            System.out.println("Sub-Test 7: Alice updating her own User-Media");
//            try {
//                System.out.println(alice2);
//                aliceUMS.startMedia(alice2);
//                System.out.println(alice2);
//                aliceUMS.completeMedia(alice2);
//                System.out.println(alice2);
//                System.out.println("[SUCCESS] Successfully updated her own User-Media");
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to update her own User-Media");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-Test 8: Alice updating Bob's User-Media");
//            try {
//                System.out.println(bob2);
//                aliceUMS.startMedia(bob2);
//                System.out.println(bob2);
//                aliceUMS.completeMedia(bob2);
//                System.out.println(bob2);
//                System.out.println("[FAIL] Alice incorrectly updated Bob's User-Media");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice wasn't allowed to update Bob's User-Media");
//                System.out.println(bob2);
//            }
//
//            System.out.println();
//
//            System.out.println("Test D [Deletion]");
//
//            System.out.println("Sub-test 9: Alice deleting her own User-Media");
//            try {
//                boolean result = aliceUMS.deleteUserMedia(alice, sherlock);
//                System.out.println("[SUCCESS] ]Result: " + result + " | Successfully deleted her own User-Media");
//
//                if (aliceUMS.findUserMediaById(alice2.getUserMediaId()).isEmpty()) {
//                    System.out.println("In addition, her User-Media was deleted from the record!");
//                }
//            } catch (AuthorizationException e) {
//                System.out.println("[FAIL] Failed to delete her own User-Media");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println("Sub-test 10: Alice deleting Bob's User-Media");
//            try {
//                boolean result = aliceUMS.deleteUserMedia(bob, witcher);
//                System.out.println("[FAIL] Result: " + result + " | Alice incorrectly deleted Bob's User-Media");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice failed to delete Bob's User-Media");
//                if (bobUMS.findUserMediaById(witcher.getMediaId()).isPresent()) {
//                    System.out.println("In addition, Bob's User-Media was not deleted from the record!");
//                }
//            }
//
//            System.out.println();
//
//            System.out.println("Sub-test 11: Alice creating duplicate media");
//            try {
//                aliceUMS.createUserMedia(spiderman);
//                System.out.println("[FAIL] Alice managed to create a duplicate media");
//            } catch (IllegalArgumentException e) {
//                System.out.println("[SUCCESS] Alice could not create a duplicate media");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//            System.out.println();
//
//            System.out.println("Sub-test 12: No User test");
//            aliceCurrentUser.logout();
//            bobCurrentUser.logout();
//            try {
//                aliceUMS.createUserMedia(witcher);
//                System.out.println("[FAIL] Alice could create user media while logged out");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice failed to create user media while logged out");
//                System.out.println("Reason: " + e.getMessage());
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
