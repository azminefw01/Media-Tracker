package com.mt;

import com.mt.auth.*;
import com.mt.config.DatabaseConnection;
import com.mt.controller.MediaController;
import com.mt.controller.UserController;
import com.mt.controller.UserMediaController;
import com.mt.model.User;
import com.mt.repository.*;
import com.mt.service.*;
import com.mt.util.BCryptPasswordHasher;
import com.mt.util.PasswordHasher;

import java.sql.Connection;
import java.sql.SQLException;

public class MTApplication {
    private final Connection connection;

    private final UserRepository userRepository;
    private final MediaRepository mediaRepository;
    private final UserMediaRepository userMediaRepository;

    private final PasswordHasher passwordHasher;
    private final AuthenticationService authenticationService;

    private final UserSession userSession;
    private final AuthorizationService authorizationService;

    private final UserService userService;
    private final MediaService mediaService;
    private final UserMediaService userMediaService;

    private final UserController userController;
    private final MediaController mediaController;
    private final UserMediaController userMediaController;

    public MTApplication() throws SQLException {
        Connection connection;

        try {
            connection = DatabaseConnection.getConnection();

        } catch (RuntimeException e) {
            if ("FAILED TO CONNECT TO THE DATABASE!".equals(e.getMessage())) {
                System.err.println("ERROR: Could not connect to database.");
                System.err.println("Make sure MySQL is running.");
            }

            throw e;
        }

        this.connection = connection;

        try {
            this.userRepository = new JdbcUserRepository(connection);
            this.mediaRepository = new JdbcMediaRepository(connection);
            this.userMediaRepository = new JdbcUserMediaRepository(connection);

            this.passwordHasher = new BCryptPasswordHasher();
            this.authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);

            this.userSession = new UserSession();
            this.authorizationService = new AuthorizationServiceLogic(userSession);

            this.userService = new UserServiceLogic(userRepository, passwordHasher, userSession);
            this.mediaService = new MediaServiceLogic(mediaRepository, authorizationService);
            this.userMediaService = new UserMediaServiceLogic(userMediaRepository, userSession, authorizationService);

            this.userController = new UserController(userService);
            this.mediaController = new MediaController(mediaService);
            this.userMediaController = new UserMediaController(userMediaService);

        } catch (RuntimeException | Error failure) {
            try {
                connection.close();
            } catch (SQLException closeFailure) {
                failure.addSuppressed(closeFailure);
            }

            throw failure;
        }
    }

    public UserController getUserController() {
        return userController;
    }

    public MediaController getMediaController() {
        return mediaController;
    }

    public UserMediaController getUserMediaController() {
        return userMediaController;
    }

    public void login(String username, String password) {
        User currentUser = authenticationService.login(username, password);

        userSession.login(currentUser);
    }

    public void logout() {
        userSession.logout();
    }

    public boolean isLoggedIn() {
        return userSession.isLoggedIn();
    }

    public String getCurrentUsername() {
        return userSession.getCurrentUserUsername();
    }

    public String getCurrentEmail() {
        return userSession.getCurrentUserEmail();
    }

    public void shutdown() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Application shutdown complete. Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error while closing database connection: " + e.getMessage());
        }
    }
}
