//package com.mt.service;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.Media;
//import com.mt.model.MediaType;
//import com.mt.repository.JdbcMediaRepository;
//import com.mt.repository.MediaRepository;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.util.Scanner;
//
//public class MediaServiceTest {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            MediaRepository mediaRepository = new JdbcMediaRepository(connection);
//            MediaService mediaService = new MediaServiceLogic(mediaRepository);
//
//            Media media = mediaService.createMedia("Test", MediaType.MOVIE);
//
//            System.out.println(media);
//
//            media.setTitle("New test");
//
//            System.out.println(media);
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}
