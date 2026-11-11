package com.mt.ui;

import com.mt.MTApplication;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class JavaFxLauncher extends Application {

    private final ExecutorService backendExecutor =
            Executors.newSingleThreadExecutor();

    private final StackPane root = new StackPane();

    // Created, used, and closed on the backend thread.
    private MTApplication backend;

    // Read and written on the JavaFX thread.
    private boolean closing;

    @Override
    public void start(Stage stage) {
        root.getStyleClass().add("app-root");
        root.setPadding(new Insets(32));

        Scene scene = new Scene(root, 1200, 800);

        URL stylesheet = getClass().getResource("/css/media-tracker.css");

        if (stylesheet == null) {
            throw new IllegalStateException(
                    "Missing stylesheet: /css/media-tracker.css"
            );
        }

        scene.getStylesheets().add(stylesheet.toExternalForm());

        stage.setTitle("Media Tracker");
        stage.setMinWidth(900);
        stage.setMinHeight(760);
        stage.setScene(scene);

        showLoading();
        stage.show();

        runBackend(
                () -> {
                    backend = new MTApplication();
                    return null;
                },
                () -> showLogin(""),
                this::showStartupFailure
        );
    }

    private void showLoading() {
        ProgressIndicator progress = new ProgressIndicator();
        progress.setMaxSize(42, 42);

        Label message = new Label("Opening your media space…");
        message.getStyleClass().add("subtitle");

        VBox content = new VBox(20, progress, message);
        content.setAlignment(Pos.CENTER);

        root.getChildren().setAll(content);
    }

    private void showLogin(String notice) {
        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Label title = new Label("Welcome back.");
        title.getStyleClass().add("heading");

        Label subtitle = new Label(
                "Your movies, books, games, and more. All in one place."
        );
        subtitle.getStyleClass().add("subtitle");
        subtitle.setWrapText(true);

        Label usernameLabel = new Label("Username");
        usernameLabel.getStyleClass().add("field-label");

        TextField username = new TextField();
        username.setPromptText("Enter your username");
        usernameLabel.setLabelFor(username);

        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("field-label");

        PasswordField password = new PasswordField();
        password.setPromptText("Enter your password");
        passwordLabel.setLabelFor(password);

        Label feedback = new Label(notice);
        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(42);

        Button signIn = new Button("Sign in");
        signIn.getStyleClass().add("primary-button");
        signIn.setMaxWidth(Double.MAX_VALUE);
        signIn.setDefaultButton(true);

        signIn.disableProperty().bind(
                username.textProperty().isEmpty()
                        .or(password.textProperty().isEmpty())
        );

        signIn.setOnAction(event -> {
            String enteredUsername = username.getText();
            String enteredPassword = password.getText();

            if (enteredUsername.isBlank() || enteredPassword.isBlank()) {
                feedback.setText("Enter your username and password.");
                return;
            }

            feedback.setText("Signing in…");
            signIn.setText("Signing in…");

            runBackend(
                    () -> {
                        backend.login(enteredUsername, enteredPassword);
                        return null;
                    },
                    () -> {
                        password.clear();
                        showCatalog();
                    },
                    error -> {
                        password.clear();
                        signIn.setText("Sign in");

                        if (error instanceof IllegalArgumentException) {
                            feedback.setText(error.getMessage());
                        } else {
                            error.printStackTrace();
                            feedback.setText(
                                    "Unable to sign in right now. "
                                            + "Check the database connection and try again."
                            );
                        }

                        password.requestFocus();
                    }
            );
        });

        VBox form = new VBox(
                10,
                usernameLabel,
                username,
                passwordLabel,
                password,
                feedback,
                signIn
        );
        VBox.setMargin(passwordLabel, new Insets(10, 0, 0, 0));

        Button register = new Button("Create an account");
        register.getStyleClass().add("secondary-button");
        register.setMaxWidth(Double.MAX_VALUE);
        register.setOnAction(event -> showRegistration());

        form.getChildren().add(register);

        VBox card = new VBox(18, brand, title, subtitle, form);
        card.getStyleClass().add("card");
        card.setMaxWidth(460);
        card.setMaxHeight(VBox.USE_PREF_SIZE);
        VBox.setMargin(form, new Insets(12, 0, 0, 0));

        root.getChildren().setAll(card);
        Platform.runLater(username::requestFocus);
    }

    private void showRegistration() {
        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Label title = new Label("Create your account.");
        title.getStyleClass().add("heading");
        title.setWrapText(true);

        Label subtitle = new Label(
                "Start building your personal media library."
        );
        subtitle.getStyleClass().add("subtitle");
        subtitle.setWrapText(true);

        Label usernameLabel = new Label("Username");
        usernameLabel.getStyleClass().add("field-label");

        TextField username = new TextField();
        username.setPromptText("Choose a username");
        usernameLabel.setLabelFor(username);

        Label emailLabel = new Label("Email");
        emailLabel.getStyleClass().add("field-label");

        TextField email = new TextField();
        email.setPromptText("Enter your email");
        emailLabel.setLabelFor(email);

        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("field-label");

        PasswordField password = new PasswordField();
        password.setPromptText("Choose a password");
        passwordLabel.setLabelFor(password);

        Label confirmationLabel = new Label("Confirm password");
        confirmationLabel.getStyleClass().add("field-label");

        PasswordField confirmation = new PasswordField();
        confirmation.setPromptText("Enter your password again");
        confirmationLabel.setLabelFor(confirmation);

        Label feedback = new Label();
        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(42);

        Button createAccount = new Button("Create account");
        createAccount.getStyleClass().add("primary-button");
        createAccount.setMaxWidth(Double.MAX_VALUE);
        createAccount.setDefaultButton(true);

        createAccount.disableProperty().bind(
                username.textProperty().isEmpty()
                        .or(email.textProperty().isEmpty())
                        .or(password.textProperty().isEmpty())
                        .or(confirmation.textProperty().isEmpty())
        );

        createAccount.setOnAction(event -> {
            String enteredUsername = username.getText();
            String enteredEmail = email.getText();
            String enteredPassword = password.getText();

            if (enteredUsername.isBlank()
                    || enteredEmail.isBlank()
                    || enteredPassword.isBlank()) {
                feedback.setText("Please complete every field.");
                return;
            }

            if (!enteredPassword.equals(confirmation.getText())) {
                feedback.setText("The passwords do not match.");
                confirmation.clear();
                confirmation.requestFocus();
                return;
            }

            feedback.setText("Creating your account…");
            createAccount.setText("Creating account…");

            runBackend(
                    () -> {
                        backend.getUserController().createUser(
                                enteredUsername,
                                enteredEmail,
                                enteredPassword
                        );
                        return null;
                    },
                    () -> {
                        password.clear();
                        confirmation.clear();
                        showLogin("Account created. You can now sign in.");
                    },
                    error -> {
                        password.clear();
                        confirmation.clear();
                        createAccount.setText("Create account");

                        if (error instanceof IllegalArgumentException) {
                            feedback.setText(error.getMessage());
                        } else {
                            error.printStackTrace();
                            feedback.setText(
                                    "We couldn't confirm account creation. "
                                            + "Check your connection. If the account "
                                            + "was saved, you can try signing in."
                            );
                        }
                    }
            );
        });

        Button back = new Button("Back to sign in");
        back.getStyleClass().add("secondary-button");
        back.setMaxWidth(Double.MAX_VALUE);
        back.setOnAction(event -> {
            password.clear();
            confirmation.clear();
            showLogin("");
        });

        VBox form = new VBox(
                10,
                usernameLabel, username,
                emailLabel, email,
                passwordLabel, password,
                confirmationLabel, confirmation,
                feedback, createAccount, back
        );

        VBox card = new VBox(18, brand, title, subtitle, form);
        card.getStyleClass().add("card");
        card.setMaxWidth(480);
        card.setMaxHeight(VBox.USE_PREF_SIZE);

        StackPane content = new StackPane(card);
        content.setPadding(new Insets(12));

        javafx.scene.control.ScrollPane scroll =
                new javafx.scene.control.ScrollPane(content);

        scroll.getStyleClass().add("auth-scroll");
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(
                javafx.scene.control.ScrollPane.ScrollBarPolicy.NEVER
        );

        root.getChildren().setAll(scroll);
        Platform.runLater(username::requestFocus);
    }

    private void showWelcome(String username) {
        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Label title = new Label("You're signed in.");
        title.getStyleClass().add("heading");

        Label account = new Label("Welcome, " + username + ".");
        account.getStyleClass().add("subtitle");
        account.setWrapText(true);

        Label description = new Label(
                "Your media space is ready. "
                        + "The catalog and personal library screens are coming next."
        );
        description.getStyleClass().add("subtitle");
        description.setWrapText(true);

        Label feedback = new Label();
        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);

        Button logout = new Button("Log out");
        logout.getStyleClass().add("secondary-button");
        logout.setMaxWidth(Double.MAX_VALUE);

        logout.setOnAction(event -> runBackend(
                () -> {
                    backend.logout();
                    return null;
                },
                () -> showLogin("You have been logged out."),
                error -> {
                    error.printStackTrace();
                    feedback.setText("Unable to log out. Please try again.");
                }
        ));

        VBox card = new VBox(
                20, brand, title, account, description, feedback, logout
        );
        card.getStyleClass().add("card");
        card.setMaxWidth(520);
        card.setMaxHeight(VBox.USE_PREF_SIZE);

        root.getChildren().setAll(card);
    }

    private void showCatalog() {
        CatalogView catalog = new CatalogView(
                backend,
                backendExecutor,
                this::showLibrary,
                this::showAccount,
                this::logoutFromMainScreen
        );

        root.getChildren().setAll(catalog);
        catalog.refresh();
    }

    private void showLibrary() {
        LibraryView library = new LibraryView(
                backend,
                backendExecutor,
                this::showCatalog,
                this::showAccount,
                this::logoutFromMainScreen
        );

        root.getChildren().setAll(library);
        library.refresh();
    }

    private void showAccount() {
        AccountView account = new AccountView(
                backend,
                backendExecutor,
                this::showCatalog,
                this::showLibrary,
                this::logoutFromMainScreen,
                () -> showLogin(
                        "Your account and personal library have been deleted."
                )
        );

        root.getChildren().setAll(account);
        account.refresh();
    }

    private void logoutFromMainScreen() {
        runBackend(
                () -> {
                    backend.logout();
                    return null;
                },
                () -> showLogin("You have been logged out."),
                error -> {
                    error.printStackTrace();

                    javafx.scene.control.Alert alert =
                            new javafx.scene.control.Alert(
                                    javafx.scene.control.Alert.AlertType.ERROR
                            );

                    alert.initOwner(root.getScene().getWindow());
                    alert.setTitle("Logout failed");
                    alert.setHeaderText("Unable to log out");
                    alert.setContentText("Please try again.");
                    alert.showAndWait();
                }
        );
    }

    private void showStartupFailure(Throwable error) {
        error.printStackTrace();

        Label title = new Label("Unable to start.");
        title.getStyleClass().add("heading");

        Label explanation = new Label(
                "Check that MySQL is running and that the database "
                        + "configuration is correct, then reopen Media Tracker."
        );
        explanation.getStyleClass().add("subtitle");
        explanation.setWrapText(true);

        Button exit = new Button("Close application");
        exit.getStyleClass().add("secondary-button");
        exit.setMaxWidth(Double.MAX_VALUE);
        exit.setOnAction(event -> Platform.exit());

        VBox card = new VBox(22, title, explanation, exit);
        card.getStyleClass().add("card");
        card.setMaxWidth(480);
        card.setMaxHeight(VBox.USE_PREF_SIZE);

        root.getChildren().setAll(card);
    }

    private void runBackend(
            Callable<Void> operation,
            Runnable onSuccess,
            Consumer<Throwable> onFailure) {

        root.setDisable(true);

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {
                return operation.call();
            }
        };

        task.setOnSucceeded(event -> {
            if (closing) {
                return;
            }

            root.setDisable(false);
            onSuccess.run();
        });

        task.setOnFailed(event -> {
            if (closing) {
                return;
            }

            root.setDisable(false);
            onFailure.accept(task.getException());
        });

        backendExecutor.execute(task);
    }

    @Override
    public void stop() {
        closing = true;

        // Queue cleanup after any operation already using the connection.
        backendExecutor.execute(() -> {
            if (backend != null) {
                try {
                    backend.logout();
                } finally {
                    backend.shutdown();
                }
            }
        });

        backendExecutor.shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}