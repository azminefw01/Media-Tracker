package com.mt.revision;

import com.mt.auth.*;
import com.mt.config.DatabaseConnection;
import com.mt.controller.MediaController;
import com.mt.controller.UserController;
import com.mt.controller.UserMediaController;
import com.mt.model.MediaType;
import com.mt.repository.*;
import com.mt.service.*;
import com.mt.util.BCryptPasswordHasher;
import com.mt.util.PasswordHasher;

import java.sql.Connection;

public class MediaAuthChecking {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
            UserRepository userRepository = new JdbcUserRepository(connection);
            UserMediaRepository userMediaRepository = new JdbcUserMediaRepository(connection);

            PasswordHasher passwordHasher = new BCryptPasswordHasher();
            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);

            UserSession currentUser = new UserSession();
            AuthorizationService authorizationService = new AuthorizationServiceLogic(currentUser);

            MediaService mediaService = new MediaServiceLogic(mediaRepository, authorizationService);
            UserService userService = new UserServiceLogic(userRepository, passwordHasher, currentUser);
            UserMediaService userMediaService = new UserMediaServiceLogic(userMediaRepository, currentUser, authorizationService);

            MediaController mediaController = new MediaController(mediaService);
            UserController userController = new UserController(userService);
            UserMediaController userMediaController = new UserMediaController(userMediaService);

            userController.createUser("admin000", "admin@admin.com", "secretadmin000");

//            try {
//                mediaController.createMedia("Spider-Man", MediaType.MOVIE);
//                System.out.println("[FAIL] Created a media without logging in");
//            } catch (AuthorizationException e) {
//                System.out.println("[PASS] Failed to create a media without logging in");
//            }

            currentUser.login(authenticationService.login("admin000", "secretadmin000"));

            try {
                mediaController.createMedia("Spider-Man: Homecoming", MediaType.MOVIE);
                mediaController.createMedia("Spider-Man: Far From Home", MediaType.MOVIE);
                mediaController.createMedia("The Batman", MediaType.MOVIE);
                mediaController.createMedia("The Dark Knight", MediaType.MOVIE);
                mediaController.createMedia("Iron Man", MediaType.MOVIE);
                mediaController.createMedia("Avengers: Endgame", MediaType.MOVIE);
                mediaController.createMedia("Avengers: Infinity War", MediaType.MOVIE);
                mediaController.createMedia("Interstellar", MediaType.MOVIE);
                mediaController.createMedia("Inception", MediaType.MOVIE);
                mediaController.createMedia("The Lord of the Rings: The Fellowship of the Ring", MediaType.MOVIE);
                mediaController.createMedia("The Lord of the Rings: The Two Towers", MediaType.MOVIE);
                mediaController.createMedia("The Lord of the Rings: The Return of the King", MediaType.MOVIE);

                mediaController.createMedia("The Witcher 2: Assassins of Kings", MediaType.GAME);
                mediaController.createMedia("The Witcher 3: Wild Hunt", MediaType.GAME);
                mediaController.createMedia("Cyberpunk 2077", MediaType.GAME);
                mediaController.createMedia("Cyberpunk 2077: Phantom Liberty", MediaType.GAME);
                mediaController.createMedia("The Legend of Zelda: Breath of the Wild", MediaType.GAME);
                mediaController.createMedia("The Legend of Zelda: Tears of the Kingdom", MediaType.GAME);
                mediaController.createMedia("Red Dead Redemption 2", MediaType.GAME);
                mediaController.createMedia("Elden Ring", MediaType.GAME);
                mediaController.createMedia("Dark Souls III", MediaType.GAME);
                mediaController.createMedia("Persona 5 Royal", MediaType.GAME);
                mediaController.createMedia("Trails in the Sky", MediaType.GAME);
                mediaController.createMedia("The Legend of Heroes: Trails of Cold Steel", MediaType.GAME);

                mediaController.createMedia("Attack on Titan", MediaType.ANIME);
                mediaController.createMedia("Fullmetal Alchemist: Brotherhood", MediaType.ANIME);
                mediaController.createMedia("Death Note", MediaType.ANIME);
                mediaController.createMedia("Steins;Gate", MediaType.ANIME);
                mediaController.createMedia("Hunter x Hunter", MediaType.ANIME);
                mediaController.createMedia("One Piece", MediaType.ANIME);
                mediaController.createMedia("Naruto", MediaType.ANIME);
                mediaController.createMedia("Naruto: Shippuden", MediaType.ANIME);
                mediaController.createMedia("Demon Slayer: Kimetsu no Yaiba", MediaType.ANIME);
                mediaController.createMedia("Jujutsu Kaisen", MediaType.ANIME);
                mediaController.createMedia("Frieren: Beyond Journey's End", MediaType.ANIME);
                mediaController.createMedia("Your Lie in April", MediaType.ANIME);

                mediaController.createMedia("Sherlock", MediaType.SERIES);
                mediaController.createMedia("Breaking Bad", MediaType.SERIES);
                mediaController.createMedia("Better Call Saul", MediaType.SERIES);
                mediaController.createMedia("Game of Thrones", MediaType.SERIES);
                mediaController.createMedia("House of the Dragon", MediaType.SERIES);
                mediaController.createMedia("Stranger Things", MediaType.SERIES);
                mediaController.createMedia("The Mandalorian", MediaType.SERIES);
                mediaController.createMedia("The Last of Us", MediaType.SERIES);
                mediaController.createMedia("Dark", MediaType.SERIES);
                mediaController.createMedia("The Office", MediaType.SERIES);
                mediaController.createMedia("Friends", MediaType.SERIES);
                mediaController.createMedia("Black Mirror", MediaType.SERIES);

                mediaController.createMedia("Sherlock Holmes: The Adventures of Sherlock Holmes", MediaType.BOOK);
                mediaController.createMedia("Sherlock Holmes: The Memoirs of Sherlock Holmes", MediaType.BOOK);
                mediaController.createMedia("Sherlock Holmes: The Return of Sherlock Holmes", MediaType.BOOK);
                mediaController.createMedia("Sherlock Holmes: His Last Bow", MediaType.BOOK);
                mediaController.createMedia("Sherlock Holmes: The Case-Book of Sherlock Holmes", MediaType.BOOK);
                mediaController.createMedia("The Hobbit", MediaType.BOOK);
                mediaController.createMedia("The Fellowship of the Ring", MediaType.BOOK);
                mediaController.createMedia("The Two Towers", MediaType.BOOK);
                mediaController.createMedia("The Return of the King", MediaType.BOOK);
                mediaController.createMedia("Dune", MediaType.BOOK);
                mediaController.createMedia("The Name of the Wind", MediaType.BOOK);
                mediaController.createMedia("The Three-Body Problem", MediaType.BOOK);

                mediaController.createMedia("The Amazing Spider-Man", MediaType.COMICS);
                mediaController.createMedia("The Spectacular Spider-Man", MediaType.COMICS);
                mediaController.createMedia("Spider-Man: Blue", MediaType.COMICS);
                mediaController.createMedia("Spider-Man: Kraven's Last Hunt", MediaType.COMICS);
                mediaController.createMedia("Batman: Year One", MediaType.COMICS);
                mediaController.createMedia("Batman: The Killing Joke", MediaType.COMICS);
                mediaController.createMedia("Batman: Hush", MediaType.COMICS);
                mediaController.createMedia("Watchmen", MediaType.COMICS);
                mediaController.createMedia("V for Vendetta", MediaType.COMICS);
                mediaController.createMedia("The Sandman", MediaType.COMICS);
                mediaController.createMedia("Invincible", MediaType.COMICS);
                mediaController.createMedia("The Walking Dead", MediaType.COMICS);
                System.out.println("[PASS] Created medias by logging in");
            } catch (AuthorizationException e) {
                System.out.println("[FAIL] Failed to create a media without logging in");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
