//package com.mt.repository;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.repository.JdbcMediaRepository;
//import com.mt.repository.MediaRepository;
//
//import java.sql.Connection;
//
//public class MediaRepositoryTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//
//            Media media = new Media("Spider-Man: Brand New Day", MediaType.MOVIE);
//
//            media.setUserId(null);
//
//            Media testedMedia = mediaRepository.save(media);
//
//            System.out.println("Saved Media: ");
//            //System.out.println("\n");
//            System.out.println(testedMedia);
//            //System.out.println("\n");
//            System.out.println("Generated ID: " + testedMedia.getMediaId());
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
