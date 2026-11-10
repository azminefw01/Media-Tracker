//package com.mt.features;
//
//import com.mt.auth.*;
//import com.mt.config.DatabaseConnection;
//import com.mt.controller.MediaController;
//import com.mt.model.*;
//import com.mt.repository.*;
//import com.mt.service.*;
//import com.mt.util.BCryptPasswordHasher;
//import com.mt.util.PasswordHasher;
//
//import java.sql.Connection;
//
//public class FilteringTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            UserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);
//
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            UserService userService = new UserServiceLogic(userRepository, passwordHasher);
//            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);
//
//
//
//            // Users and Media
//
//            User alice = userService.createUser("alice1", "alice@test.com", "mysecret123");
//            User bob = userService.createUser("bob123", "bob@test.com", "mysecret456");
//
//            System.out.println(alice + " - " + alice.getPasswordHash());
//            System.out.println(bob + " - " + bob.getPasswordHash());
//
//            Media movie1 = mediaService.createMedia("Spider-Man: Homecoming", MediaType.MOVIE);
//            Media movie2 = mediaService.createMedia("Spider-Man: Far From Home", MediaType.MOVIE);
//            Media movie3 = mediaService.createMedia("The Batman", MediaType.MOVIE);
//            Media movie4 = mediaService.createMedia("The Dark Knight", MediaType.MOVIE);
//            Media movie5 = mediaService.createMedia("Iron Man", MediaType.MOVIE);
//            Media movie6 = mediaService.createMedia("Avengers: Endgame", MediaType.MOVIE);
//            Media movie7 = mediaService.createMedia("Avengers: Infinity War", MediaType.MOVIE);
//            Media movie8 = mediaService.createMedia("Interstellar", MediaType.MOVIE);
//            Media movie9 = mediaService.createMedia("Inception", MediaType.MOVIE);
//            Media movie10 = mediaService.createMedia("The Lord of the Rings: The Fellowship of the Ring", MediaType.MOVIE);
//            Media movie11 = mediaService.createMedia("The Lord of the Rings: The Two Towers", MediaType.MOVIE);
//            Media movie12 = mediaService.createMedia("The Lord of the Rings: The Return of the King", MediaType.MOVIE);
//
//            Media game1 = mediaService.createMedia("The Witcher 2: Assassins of Kings", MediaType.GAME);
//            Media game2 = mediaService.createMedia("The Witcher 3: Wild Hunt", MediaType.GAME);
//            Media game3 = mediaService.createMedia("Cyberpunk 2077", MediaType.GAME);
//            Media game4 = mediaService.createMedia("Cyberpunk 2077: Phantom Liberty", MediaType.GAME);
//            Media game5 = mediaService.createMedia("The Legend of Zelda: Breath of the Wild", MediaType.GAME);
//            Media game6 = mediaService.createMedia("The Legend of Zelda: Tears of the Kingdom", MediaType.GAME);
//            Media game7 = mediaService.createMedia("Red Dead Redemption 2", MediaType.GAME);
//            Media game8 = mediaService.createMedia("Elden Ring", MediaType.GAME);
//            Media game9 = mediaService.createMedia("Dark Souls III", MediaType.GAME);
//            Media game10 = mediaService.createMedia("Persona 5 Royal", MediaType.GAME);
//            Media game11 = mediaService.createMedia("Trails in the Sky", MediaType.GAME);
//            Media game12 = mediaService.createMedia("The Legend of Heroes: Trails of Cold Steel", MediaType.GAME);
//
//            Media anime1 = mediaService.createMedia("Attack on Titan", MediaType.ANIME);
//            Media anime2 = mediaService.createMedia("Fullmetal Alchemist: Brotherhood", MediaType.ANIME);
//            Media anime3 = mediaService.createMedia("Death Note", MediaType.ANIME);
//            Media anime4 = mediaService.createMedia("Steins;Gate", MediaType.ANIME);
//            Media anime5 = mediaService.createMedia("Hunter x Hunter", MediaType.ANIME);
//            Media anime6 = mediaService.createMedia("One Piece", MediaType.ANIME);
//            Media anime7 = mediaService.createMedia("Naruto", MediaType.ANIME);
//            Media anime8 = mediaService.createMedia("Naruto: Shippuden", MediaType.ANIME);
//            Media anime9 = mediaService.createMedia("Demon Slayer: Kimetsu no Yaiba", MediaType.ANIME);
//            Media anime10 = mediaService.createMedia("Jujutsu Kaisen", MediaType.ANIME);
//            Media anime11 = mediaService.createMedia("Frieren: Beyond Journey's End", MediaType.ANIME);
//            Media anime12 = mediaService.createMedia("Your Lie in April", MediaType.ANIME);
//
//            Media series1 = mediaService.createMedia("Sherlock", MediaType.SERIES);
//            Media series2 = mediaService.createMedia("Breaking Bad", MediaType.SERIES);
//            Media series3 = mediaService.createMedia("Better Call Saul", MediaType.SERIES);
//            Media series4 = mediaService.createMedia("Game of Thrones", MediaType.SERIES);
//            Media series5 = mediaService.createMedia("House of the Dragon", MediaType.SERIES);
//            Media series6 = mediaService.createMedia("Stranger Things", MediaType.SERIES);
//            Media series7 = mediaService.createMedia("The Mandalorian", MediaType.SERIES);
//            Media series8 = mediaService.createMedia("The Last of Us", MediaType.SERIES);
//            Media series9 = mediaService.createMedia("Dark", MediaType.SERIES);
//            Media series10 = mediaService.createMedia("The Office", MediaType.SERIES);
//            Media series11 = mediaService.createMedia("Friends", MediaType.SERIES);
//            Media series12 = mediaService.createMedia("Black Mirror", MediaType.SERIES);
//
//            Media book1 = mediaService.createMedia("Sherlock Holmes: The Adventures of Sherlock Holmes", MediaType.BOOK);
//            Media book2 = mediaService.createMedia("Sherlock Holmes: The Memoirs of Sherlock Holmes", MediaType.BOOK);
//            Media book3 = mediaService.createMedia("Sherlock Holmes: The Return of Sherlock Holmes", MediaType.BOOK);
//            Media book4 = mediaService.createMedia("Sherlock Holmes: His Last Bow", MediaType.BOOK);
//            Media book5 = mediaService.createMedia("Sherlock Holmes: The Case-Book of Sherlock Holmes", MediaType.BOOK);
//            Media book6 = mediaService.createMedia("The Hobbit", MediaType.BOOK);
//            Media book7 = mediaService.createMedia("The Fellowship of the Ring", MediaType.BOOK);
//            Media book8 = mediaService.createMedia("The Two Towers", MediaType.BOOK);
//            Media book9 = mediaService.createMedia("The Return of the King", MediaType.BOOK);
//            Media book10 = mediaService.createMedia("Dune", MediaType.BOOK);
//            Media book11 = mediaService.createMedia("The Name of the Wind", MediaType.BOOK);
//            Media book12 = mediaService.createMedia("The Three-Body Problem", MediaType.BOOK);
//
//            Media comic1 = mediaService.createMedia("The Amazing Spider-Man", MediaType.COMICS);
//            Media comic2 = mediaService.createMedia("The Spectacular Spider-Man", MediaType.COMICS);
//            Media comic3 = mediaService.createMedia("Spider-Man: Blue", MediaType.COMICS);
//            Media comic4 = mediaService.createMedia("Spider-Man: Kraven's Last Hunt", MediaType.COMICS);
//            Media comic5 = mediaService.createMedia("Batman: Year One", MediaType.COMICS);
//            Media comic6 = mediaService.createMedia("Batman: The Killing Joke", MediaType.COMICS);
//            Media comic7 = mediaService.createMedia("Batman: Hush", MediaType.COMICS);
//            Media comic8 = mediaService.createMedia("Watchmen", MediaType.COMICS);
//            Media comic9 = mediaService.createMedia("V for Vendetta", MediaType.COMICS);
//            Media comic10 = mediaService.createMedia("The Sandman", MediaType.COMICS);
//            Media comic11 = mediaService.createMedia("Invincible", MediaType.COMICS);
//            Media comic12 = mediaService.createMedia("The Walking Dead", MediaType.COMICS);
//
//
//
//            // Login Sessions
//
//            User aliceLoggedIn = authenticationService.login("alice1", "mysecret123");
//            UserSession aliceSession = new UserSession(aliceLoggedIn);
//            AuthorizationService aliceAuth = new AuthorizationServiceLogic(aliceSession);
//            UserMediaService aliceUMS = new UserMediaServiceLogic(userMediaRepository, aliceSession, aliceAuth);
//
//            User bobLoggedIn = authenticationService.login("bob123", "mysecret456");
//            UserSession bobSession = new UserSession(bobLoggedIn);
//            AuthorizationService bobAuth = new AuthorizationServiceLogic(bobSession);
//            UserMediaService bobUMS = new UserMediaServiceLogic(userMediaRepository, bobSession, bobAuth);
//
//
//
//            // Users adding Media and setting random statuses
//
//            // ==================== ALICE ====================
//
//            // Movies
//            UserMedia aliceMovie1 = aliceUMS.createUserMedia(movie1);
//            aliceUMS.startMedia(aliceMovie1);
//            aliceUMS.pauseMedia(aliceMovie1);
//
//            UserMedia aliceMovie3 = aliceUMS.createUserMedia(movie3);
//            aliceUMS.startMedia(aliceMovie3);
//            aliceUMS.completeMedia(aliceMovie3);
//
//            UserMedia aliceMovie4 = aliceUMS.createUserMedia(movie4);
//            // TODO
//
//            UserMedia aliceMovie6 = aliceUMS.createUserMedia(movie6);
//            aliceUMS.startMedia(aliceMovie6);
//
//            UserMedia aliceMovie8 = aliceUMS.createUserMedia(movie8);
//            aliceUMS.startMedia(aliceMovie8);
//            aliceUMS.pauseMedia(aliceMovie8);
//
//            UserMedia aliceMovie11 = aliceUMS.createUserMedia(movie11);
//            aliceUMS.startMedia(aliceMovie11);
//            aliceUMS.completeMedia(aliceMovie11);
//
//
//            // Games
//            UserMedia aliceGame2 = aliceUMS.createUserMedia(game2);
//            aliceUMS.startMedia(aliceGame2);
//
//            UserMedia aliceGame3 = aliceUMS.createUserMedia(game3);
//            // TODO
//
//            UserMedia aliceGame5 = aliceUMS.createUserMedia(game5);
//            aliceUMS.startMedia(aliceGame5);
//            aliceUMS.pauseMedia(aliceGame5);
//
//            UserMedia aliceGame8 = aliceUMS.createUserMedia(game8);
//            aliceUMS.startMedia(aliceGame8);
//            aliceUMS.completeMedia(aliceGame8);
//
//            UserMedia aliceGame10 = aliceUMS.createUserMedia(game10);
//            // TODO
//
//
//            // Anime
//            UserMedia aliceAnime1 = aliceUMS.createUserMedia(anime1);
//            aliceUMS.startMedia(aliceAnime1);
//            aliceUMS.pauseMedia(aliceAnime1);
//
//            UserMedia aliceAnime2 = aliceUMS.createUserMedia(anime2);
//            aliceUMS.startMedia(aliceAnime2);
//
//            UserMedia aliceAnime5 = aliceUMS.createUserMedia(anime5);
//            aliceUMS.startMedia(aliceAnime5);
//            aliceUMS.completeMedia(aliceAnime5);
//
//            UserMedia aliceAnime9 = aliceUMS.createUserMedia(anime9);
//            // TODO
//
//            UserMedia aliceAnime11 = aliceUMS.createUserMedia(anime11);
//            aliceUMS.startMedia(aliceAnime11);
//            aliceUMS.pauseMedia(aliceAnime11);
//
//
//            // Series
//            UserMedia aliceSeries1 = aliceUMS.createUserMedia(series1);
//            aliceUMS.startMedia(aliceSeries1);
//
//            UserMedia aliceSeries2 = aliceUMS.createUserMedia(series2);
//            aliceUMS.startMedia(aliceSeries2);
//            aliceUMS.completeMedia(aliceSeries2);
//
//            UserMedia aliceSeries6 = aliceUMS.createUserMedia(series6);
//            // TODO
//
//            UserMedia aliceSeries9 = aliceUMS.createUserMedia(series9);
//            aliceUMS.startMedia(aliceSeries9);
//            aliceUMS.pauseMedia(aliceSeries9);
//
//
//            // Books
//            UserMedia aliceBook1 = aliceUMS.createUserMedia(book1);
//            aliceUMS.startMedia(aliceBook1);
//            aliceUMS.completeMedia(aliceBook1);
//
//            UserMedia aliceBook3 = aliceUMS.createUserMedia(book3);
//            // TODO
//
//            UserMedia aliceBook6 = aliceUMS.createUserMedia(book6);
//            aliceUMS.startMedia(aliceBook6);
//
//            UserMedia aliceBook10 = aliceUMS.createUserMedia(book10);
//            aliceUMS.startMedia(aliceBook10);
//            aliceUMS.pauseMedia(aliceBook10);
//
//
//            // Comics
//            UserMedia aliceComic1 = aliceUMS.createUserMedia(comic1);
//            aliceUMS.startMedia(aliceComic1);
//
//            UserMedia aliceComic4 = aliceUMS.createUserMedia(comic4);
//            aliceUMS.startMedia(aliceComic4);
//            aliceUMS.completeMedia(aliceComic4);
//
//            UserMedia aliceComic6 = aliceUMS.createUserMedia(comic6);
//            // TODO
//
//            UserMedia aliceComic10 = aliceUMS.createUserMedia(comic10);
//            aliceUMS.startMedia(aliceComic10);
//            aliceUMS.pauseMedia(aliceComic10);
//
//
//            // ==================== BOB ====================
//
//            // Movies
//            UserMedia bobMovie2 = bobUMS.createUserMedia(movie2);
//            bobUMS.startMedia(bobMovie2);
//            bobUMS.completeMedia(bobMovie2);
//
//            UserMedia bobMovie3 = bobUMS.createUserMedia(movie3);
//            bobUMS.startMedia(bobMovie3);
//
//            UserMedia bobMovie5 = bobUMS.createUserMedia(movie5);
//            // TODO
//
//            UserMedia bobMovie7 = bobUMS.createUserMedia(movie7);
//            bobUMS.startMedia(bobMovie7);
//            bobUMS.pauseMedia(bobMovie7);
//
//            UserMedia bobMovie9 = bobUMS.createUserMedia(movie9);
//            bobUMS.startMedia(bobMovie9);
//            bobUMS.completeMedia(bobMovie9);
//
//            UserMedia bobMovie10 = bobUMS.createUserMedia(movie10);
//            bobUMS.startMedia(bobMovie10);
//
//            UserMedia bobMovie12 = bobUMS.createUserMedia(movie12);
//            // TODO
//
//
//            // Games
//            UserMedia bobGame1 = bobUMS.createUserMedia(game1);
//            bobUMS.startMedia(bobGame1);
//            bobUMS.pauseMedia(bobGame1);
//
//            UserMedia bobGame4 = bobUMS.createUserMedia(game4);
//            bobUMS.startMedia(bobGame4);
//            bobUMS.completeMedia(bobGame4);
//
//            UserMedia bobGame6 = bobUMS.createUserMedia(game6);
//            // TODO
//
//            UserMedia bobGame7 = bobUMS.createUserMedia(game7);
//            bobUMS.startMedia(bobGame7);
//
//            UserMedia bobGame9 = bobUMS.createUserMedia(game9);
//            bobUMS.startMedia(bobGame9);
//            bobUMS.pauseMedia(bobGame9);
//
//            UserMedia bobGame12 = bobUMS.createUserMedia(game12);
//            // TODO
//
//
//            // Anime
//            UserMedia bobAnime3 = bobUMS.createUserMedia(anime3);
//            bobUMS.startMedia(bobAnime3);
//            bobUMS.completeMedia(bobAnime3);
//
//            UserMedia bobAnime4 = bobUMS.createUserMedia(anime4);
//            bobUMS.startMedia(bobAnime4);
//            bobUMS.pauseMedia(bobAnime4);
//
//            UserMedia bobAnime6 = bobUMS.createUserMedia(anime6);
//            // TODO
//
//            UserMedia bobAnime7 = bobUMS.createUserMedia(anime7);
//            bobUMS.startMedia(bobAnime7);
//
//            UserMedia bobAnime10 = bobUMS.createUserMedia(anime10);
//            bobUMS.startMedia(bobAnime10);
//            bobUMS.completeMedia(bobAnime10);
//
//            UserMedia bobAnime12 = bobUMS.createUserMedia(anime12);
//            bobUMS.startMedia(bobAnime12);
//
//
//            // Series
//            UserMedia bobSeries3 = bobUMS.createUserMedia(series3);
//            bobUMS.startMedia(bobSeries3);
//            bobUMS.pauseMedia(bobSeries3);
//
//            UserMedia bobSeries4 = bobUMS.createUserMedia(series4);
//            bobUMS.startMedia(bobSeries4);
//            bobUMS.completeMedia(bobSeries4);
//
//            UserMedia bobSeries5 = bobUMS.createUserMedia(series5);
//            // TODO
//
//            UserMedia bobSeries7 = bobUMS.createUserMedia(series7);
//            bobUMS.startMedia(bobSeries7);
//
//            UserMedia bobSeries8 = bobUMS.createUserMedia(series8);
//            bobUMS.startMedia(bobSeries8);
//            bobUMS.pauseMedia(bobSeries8);
//
//            UserMedia bobSeries12 = bobUMS.createUserMedia(series12);
//            // TODO
//
//
//            // Books
//            UserMedia bobBook2 = bobUMS.createUserMedia(book2);
//            bobUMS.startMedia(bobBook2);
//
//            UserMedia bobBook4 = bobUMS.createUserMedia(book4);
//            bobUMS.startMedia(bobBook4);
//            bobUMS.completeMedia(bobBook4);
//
//            UserMedia bobBook7 = bobUMS.createUserMedia(book7);
//            // TODO
//
//            UserMedia bobBook9 = bobUMS.createUserMedia(book9);
//            bobUMS.startMedia(bobBook9);
//            bobUMS.pauseMedia(bobBook9);
//
//            UserMedia bobBook11 = bobUMS.createUserMedia(book11);
//            bobUMS.startMedia(bobBook11);
//
//            UserMedia bobBook12 = bobUMS.createUserMedia(book12);
//            // TODO
//
//
//            // Comics
//            UserMedia bobComic2 = bobUMS.createUserMedia(comic2);
//            bobUMS.startMedia(bobComic2);
//            bobUMS.completeMedia(bobComic2);
//
//            UserMedia bobComic3 = bobUMS.createUserMedia(comic3);
//            bobUMS.startMedia(bobComic3);
//
//            UserMedia bobComic5 = bobUMS.createUserMedia(comic5);
//            bobUMS.startMedia(bobComic5);
//            bobUMS.pauseMedia(bobComic5);
//
//            UserMedia bobComic7 = bobUMS.createUserMedia(comic7);
//            // TODO
//
//            UserMedia bobComic8 = bobUMS.createUserMedia(comic8);
//            bobUMS.startMedia(bobComic8);
//            bobUMS.completeMedia(bobComic8);
//
//            UserMedia bobComic11 = bobUMS.createUserMedia(comic11);
//            bobUMS.startMedia(bobComic11);
//            bobUMS.pauseMedia(bobComic11);
//
//            UserMedia bobComic12 = bobUMS.createUserMedia(comic12);
//            // TODO
//
//
//
//            // Testing
////            System.out.println();
////            for (UserMedia um : bobUMS.filterCurrentUserMediaByStatus(MediaStatus.IN_PROGRESS)) {
////                System.out.println(um);
////            }
//
//            System.out.println();
//            MediaController mediaController = new MediaController(mediaService);
//            for (Media m : mediaController.getAllMedia()) {
//                System.out.println(m);
//            }
//
////            System.out.println();
////            for(UserMedia um : aliceUMS.filterCurrentUserMediaByMediaType(MediaType.MOVIE)) {
////                System.out.println(um);
////            }
//
//
//            System.out.println();
//
//            aliceSession.logout();
//
//            try {
//                for (UserMedia um : aliceUMS.searchAndFilterUserMedia(" r", null, null)) {
//                    System.out.println(um);
//                }
//            } catch (Exception ex) {
//                System.out.println("No user logged in!");
//                System.out.println(ex.getMessage());
//            }
//
//
//            // Extra Authorization test
//            System.out.println();
//            System.out.println("Extra Authorization Test");
//            try {
//                aliceUMS.pauseMedia(bobMovie3);
//                System.out.println("[FAIL] Alice managed to modify this User-Media");
//            } catch (AuthorizationException e) {
//                System.out.println("[SUCCESS] Alice isn't authorized to modify this User-Media");
//                System.out.println(e.getMessage());
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
