//package com.mt.junit;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.*;
//import com.mt.repository.*;
//import com.mt.service.*;
//
//import org.junit.jupiter.api.Test;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class UMSJUnitTest {
//
//    @Test
//    void userMediaFullLifecycleTest() throws SQLException {
//
//        try (Connection connection = DatabaseConnection.getConnection()) {
//
//            UserMediaRepository userMediaRepository =
//                    new JdbcUserMediaRepository(connection);
//
//            UserMediaService userMediaService =
//                    new UserMediaServiceLogic(userMediaRepository);
//
//            MediaRepository mediaRepository =
//                    new JdbcMediaRepository(connection);
//
//            MediaService mediaService =
//                    new MediaServiceLogic(mediaRepository);
//
//            UserRepository userRepository =
//                    new JdbcUserRepository(connection);
//
//            UserService userService =
//                    new UserServiceLogic(userRepository);
//
//
//            // CREATE
//
//            User createdUser =
//                    userService.createUser(
//                            "Tester",
//                            "tester@test.com",
//                            "passtest"
//                    );
//
//            Media createdMedia =
//                    mediaService.createMedia(
//                            "Testing Media",
//                            MediaType.BOOK
//                    );
//
//            UserMedia createdUserMedia =
//                    userMediaService.createUserMedia(
//                            new UserMedia(
//                                    createdUser.getUserId(),
//                                    createdMedia.getMediaId()
//                            )
//                    );
//
//
//            assertNotNull(createdUser);
//            assertNotNull(createdUser.getUserId());
//
//            assertNotNull(createdMedia);
//            assertNotNull(createdMedia.getMediaId());
//
//            assertNotNull(createdUserMedia);
//            assertNotNull(createdUserMedia.getUserMediaId());
//
//            assertEquals(
//                    createdUser.getUserId(),
//                    createdUserMedia.getUserId()
//            );
//
//            assertEquals(
//                    createdMedia.getMediaId(),
//                    createdUserMedia.getMediaId()
//            );
//
//            assertEquals(
//                    MediaStatus.TODO,
//                    createdUserMedia.getMediaStatus()
//            );
//
//            assertNull(createdUserMedia.getCompletedAt());
//
//
//            // FIND BY ID
//
//            var foundUser =
//                    userService.findUserById(createdUser.getUserId());
//
//            var foundMedia =
//                    mediaService.findMediaById(createdMedia.getMediaId());
//
//            var foundUserMedia =
//                    userMediaService.findUserMediaById(
//                            createdUserMedia.getUserMediaId()
//                    );
//
//            assertTrue(foundUser.isPresent());
//            assertTrue(foundMedia.isPresent());
//            assertTrue(foundUserMedia.isPresent());
//
//            assertEquals(
//                    createdUser.getUserId(),
//                    foundUser.get().getUserId()
//            );
//
//            assertEquals(
//                    createdMedia.getMediaId(),
//                    foundMedia.get().getMediaId()
//            );
//
//            assertEquals(
//                    createdUserMedia.getUserMediaId(),
//                    foundUserMedia.get().getUserMediaId()
//            );
//
//
//            // UPDATE
//
//            userService.changeUsername(
//                    createdUser,
//                    "New Tester"
//            );
//
//            mediaService.changeMediaType(
//                    createdMedia,
//                    MediaType.SERIES
//            );
//
//            assertEquals(
//                    "New Tester",
//                    createdUser.getUsername()
//            );
//
//            assertEquals(
//                    MediaType.SERIES,
//                    createdMedia.getMediaType()
//            );
//
//
//            // STATUS CHANGES
//
//            userMediaService.startMedia(createdUserMedia);
//
//            assertEquals(
//                    MediaStatus.IN_PROGRESS,
//                    createdUserMedia.getMediaStatus()
//            );
//
//            assertNull(createdUserMedia.getCompletedAt());
//
//
//            userMediaService.pauseMedia(createdUserMedia);
//
//            assertEquals(
//                    MediaStatus.PAUSED,
//                    createdUserMedia.getMediaStatus()
//            );
//
//            assertNull(createdUserMedia.getCompletedAt());
//
//
//            userMediaService.resumeMedia(createdUserMedia);
//
//            assertEquals(
//                    MediaStatus.IN_PROGRESS,
//                    createdUserMedia.getMediaStatus()
//            );
//
//            assertNull(createdUserMedia.getCompletedAt());
//
//
//            userMediaService.completeMedia(createdUserMedia);
//
//            assertEquals(
//                    MediaStatus.COMPLETED,
//                    createdUserMedia.getMediaStatus()
//            );
//
//            assertNotNull(createdUserMedia.getCompletedAt());
//
//
//            // DELETE
//
//            assertTrue(
//                    userMediaService.deleteUserMedia(
//                            createdUser,
//                            createdMedia
//                    )
//            );
//
//            assertTrue(
//                    userService.deleteUserByUser(createdUser)
//            );
//
//            assertTrue(
//                    mediaService.deleteMediaByMedia(createdMedia)
//            );
//
//
//            // VERIFY DELETION
//
//            assertTrue(
//                    userService.findUserById(
//                            createdUser.getUserId()
//                    ).isEmpty()
//            );
//
//            assertTrue(
//                    mediaService.findMediaById(
//                            createdMedia.getMediaId()
//                    ).isEmpty()
//            );
//
//            assertTrue(
//                    userMediaService.findUserMediaById(
//                            createdUserMedia.getUserMediaId()
//                    ).isEmpty()
//            );
//        }
//    }
//}