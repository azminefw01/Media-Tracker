//package com.mt.features;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.controller.MediaController;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.repository.JdbcMediaRepository;
//import com.mt.repository.MediaRepository;
//import com.mt.service.MediaService;
//import com.mt.service.MediaServiceLogic;
//
//import java.sql.Connection;
//import java.util.List;
//
//public class SearchingTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//            MediaController mediaController = new MediaController(mediaService);
//
////            Media movie1 = mediaService.createMedia("Spider-Man: Homecoming", MediaType.MOVIE);
////            Media movie2 = mediaService.createMedia("Spider-Man: Far From Home", MediaType.MOVIE);
////            Media movie3 = mediaService.createMedia("The Batman", MediaType.MOVIE);
////            Media movie4 = mediaService.createMedia("The Dark Knight", MediaType.MOVIE);
////            Media movie5 = mediaService.createMedia("Iron Man", MediaType.MOVIE);
////            Media movie6 = mediaService.createMedia("Avengers: Endgame", MediaType.MOVIE);
////            Media movie7 = mediaService.createMedia("Avengers: Infinity War", MediaType.MOVIE);
////            Media movie8 = mediaService.createMedia("Interstellar", MediaType.MOVIE);
////            Media movie9 = mediaService.createMedia("Inception", MediaType.MOVIE);
////            Media movie10 = mediaService.createMedia("The Lord of the Rings: The Fellowship of the Ring", MediaType.MOVIE);
////            Media movie11 = mediaService.createMedia("The Lord of the Rings: The Two Towers", MediaType.MOVIE);
////            Media movie12 = mediaService.createMedia("The Lord of the Rings: The Return of the King", MediaType.MOVIE);
////
////            Media game1 = mediaService.createMedia("The Witcher 2: Assassins of Kings", MediaType.GAME);
////            Media game2 = mediaService.createMedia("The Witcher 3: Wild Hunt", MediaType.GAME);
////            Media game3 = mediaService.createMedia("Cyberpunk 2077", MediaType.GAME);
////            Media game4 = mediaService.createMedia("Cyberpunk 2077: Phantom Liberty", MediaType.GAME);
////            Media game5 = mediaService.createMedia("The Legend of Zelda: Breath of the Wild", MediaType.GAME);
////            Media game6 = mediaService.createMedia("The Legend of Zelda: Tears of the Kingdom", MediaType.GAME);
////            Media game7 = mediaService.createMedia("Red Dead Redemption 2", MediaType.GAME);
////            Media game8 = mediaService.createMedia("Elden Ring", MediaType.GAME);
////            Media game9 = mediaService.createMedia("Dark Souls III", MediaType.GAME);
////            Media game10 = mediaService.createMedia("Persona 5 Royal", MediaType.GAME);
////            Media game11 = mediaService.createMedia("Trails in the Sky", MediaType.GAME);
////            Media game12 = mediaService.createMedia("The Legend of Heroes: Trails of Cold Steel", MediaType.GAME);
////
////            Media anime1 = mediaService.createMedia("Attack on Titan", MediaType.ANIME);
////            Media anime2 = mediaService.createMedia("Fullmetal Alchemist: Brotherhood", MediaType.ANIME);
////            Media anime3 = mediaService.createMedia("Death Note", MediaType.ANIME);
////            Media anime4 = mediaService.createMedia("Steins;Gate", MediaType.ANIME);
////            Media anime5 = mediaService.createMedia("Hunter x Hunter", MediaType.ANIME);
////            Media anime6 = mediaService.createMedia("One Piece", MediaType.ANIME);
////            Media anime7 = mediaService.createMedia("Naruto", MediaType.ANIME);
////            Media anime8 = mediaService.createMedia("Naruto: Shippuden", MediaType.ANIME);
////            Media anime9 = mediaService.createMedia("Demon Slayer: Kimetsu no Yaiba", MediaType.ANIME);
////            Media anime10 = mediaService.createMedia("Jujutsu Kaisen", MediaType.ANIME);
////            Media anime11 = mediaService.createMedia("Frieren: Beyond Journey's End", MediaType.ANIME);
////            Media anime12 = mediaService.createMedia("Your Lie in April", MediaType.ANIME);
////
////            Media series1 = mediaService.createMedia("Sherlock", MediaType.SERIES);
////            Media series2 = mediaService.createMedia("Breaking Bad", MediaType.SERIES);
////            Media series3 = mediaService.createMedia("Better Call Saul", MediaType.SERIES);
////            Media series4 = mediaService.createMedia("Game of Thrones", MediaType.SERIES);
////            Media series5 = mediaService.createMedia("House of the Dragon", MediaType.SERIES);
////            Media series6 = mediaService.createMedia("Stranger Things", MediaType.SERIES);
////            Media series7 = mediaService.createMedia("The Mandalorian", MediaType.SERIES);
////            Media series8 = mediaService.createMedia("The Last of Us", MediaType.SERIES);
////            Media series9 = mediaService.createMedia("Dark", MediaType.SERIES);
////            Media series10 = mediaService.createMedia("The Office", MediaType.SERIES);
////            Media series11 = mediaService.createMedia("Friends", MediaType.SERIES);
////            Media series12 = mediaService.createMedia("Black Mirror", MediaType.SERIES);
////
////            Media book1 = mediaService.createMedia("Sherlock Holmes: The Adventures of Sherlock Holmes", MediaType.BOOK);
////            Media book2 = mediaService.createMedia("Sherlock Holmes: The Memoirs of Sherlock Holmes", MediaType.BOOK);
////            Media book3 = mediaService.createMedia("Sherlock Holmes: The Return of Sherlock Holmes", MediaType.BOOK);
////            Media book4 = mediaService.createMedia("Sherlock Holmes: His Last Bow", MediaType.BOOK);
////            Media book5 = mediaService.createMedia("Sherlock Holmes: The Case-Book of Sherlock Holmes", MediaType.BOOK);
////            Media book6 = mediaService.createMedia("The Hobbit", MediaType.BOOK);
////            Media book7 = mediaService.createMedia("The Fellowship of the Ring", MediaType.BOOK);
////            Media book8 = mediaService.createMedia("The Two Towers", MediaType.BOOK);
////            Media book9 = mediaService.createMedia("The Return of the King", MediaType.BOOK);
////            Media book10 = mediaService.createMedia("Dune", MediaType.BOOK);
////            Media book11 = mediaService.createMedia("The Name of the Wind", MediaType.BOOK);
////            Media book12 = mediaService.createMedia("The Three-Body Problem", MediaType.BOOK);
////
////            Media comic1 = mediaService.createMedia("The Amazing Spider-Man", MediaType.COMICS);
////            Media comic2 = mediaService.createMedia("The Spectacular Spider-Man", MediaType.COMICS);
////            Media comic3 = mediaService.createMedia("Spider-Man: Blue", MediaType.COMICS);
////            Media comic4 = mediaService.createMedia("Spider-Man: Kraven's Last Hunt", MediaType.COMICS);
////            Media comic5 = mediaService.createMedia("Batman: Year One", MediaType.COMICS);
////            Media comic6 = mediaService.createMedia("Batman: The Killing Joke", MediaType.COMICS);
////            Media comic7 = mediaService.createMedia("Batman: Hush", MediaType.COMICS);
////            Media comic8 = mediaService.createMedia("Watchmen", MediaType.COMICS);
////            Media comic9 = mediaService.createMedia("V for Vendetta", MediaType.COMICS);
////            Media comic10 = mediaService.createMedia("The Sandman", MediaType.COMICS);
////            Media comic11 = mediaService.createMedia("Invincible", MediaType.COMICS);
////            Media comic12 = mediaService.createMedia("The Walking Dead", MediaType.COMICS);
//
//
//            List<Media> result = mediaController.searchMediaByTitleAndMediaType("sher", null);
//
//            for (Media media : result) {
//                System.out.println(media);
//            }
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
