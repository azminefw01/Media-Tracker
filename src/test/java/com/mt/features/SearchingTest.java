package com.mt.features;

import com.mt.config.DatabaseConnection;
import com.mt.controller.MediaController;
import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.repository.JdbcMediaRepository;
import com.mt.repository.MediaRepository;
import com.mt.service.MediaService;
import com.mt.service.MediaServiceLogic;

import java.sql.Connection;
import java.util.List;

public class SearchingTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
            MediaService mediaService = new MediaServiceLogic(mediaRepository);
            MediaController mediaController = new MediaController(mediaService);

//            Media spiderman1 = mediaService.createMedia("Spider-Man: Brand New Day", MediaType.MOVIE);
//            Media spiderman2 = mediaService.createMedia("Spider-Man: No Way Home", MediaType.MOVIE);
//            Media sherlock1 = mediaService.createMedia("Sherlock Holmes: The Hound of Baskerville", MediaType.BOOK);
//            Media sherlock2 = mediaService.createMedia("Sherlock Holmes: A Study in Scarlet", MediaType.BOOK);
//            Media sherlock3 = mediaService.createMedia("Sherlock Holmes: The Sign of the Four", MediaType.BOOK);
//            Media sherlock4 = mediaService.createMedia("Sherlock Holmes: The Valley of Fear", MediaType.BOOK);
//            Media witcher = mediaService.createMedia("The Witcher 3", MediaType.GAME);
//            Media odyssey = mediaService.createMedia("The Odyssey", MediaType.MOVIE);

            List<Media> result = mediaController.searchMediaByTitle("Sher");

            for (Media media : result) {
                System.out.println(media);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
