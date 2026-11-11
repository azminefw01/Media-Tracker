package com.mt.ui;

import com.mt.MTApplication;
import com.mt.auth.AuthorizationException;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;

public class AccountView extends BorderPane {

    private final MTApplication backend;
    private final ExecutorService executor;
    private final Runnable onDeleted;

    private final Label accountDetails = new Label("Loading account…");
    private final Label feedback = new Label();

    private final TextField username = new TextField();
    private final TextField email = new TextField();

    private final PasswordField currentPassword = new PasswordField();
    private final PasswordField newPassword = new PasswordField();
    private final PasswordField confirmPassword = new PasswordField();

    private final VBox forms = new VBox(20);
    private boolean accountLoaded;

    private record AccountDetails(String username, String email) {
    }

    public AccountView(
            MTApplication backend,
            ExecutorService executor,
            Runnable onCatalog,
            Runnable onLibrary,
            Runnable onLogout,
            Runnable onDeleted) {

        this.backend = backend;
        this.executor = executor;
        this.onDeleted = onDeleted;

        setPadding(new Insets(8));
        setTop(buildHeader(onCatalog, onLibrary, onLogout));

        forms.getChildren().addAll(
                buildProfileSection(),
                buildPasswordSection(),
                buildDeletionSection()
        );
        forms.setMaxWidth(760);
        forms.setDisable(true);

        StackPane content = new StackPane(forms);
        content.setPadding(new Insets(4, 8, 16, 0));
        StackPane.setAlignment(forms, Pos.TOP_CENTER);

        ScrollPane scroll = new ScrollPane(content);
        scroll.getStyleClass().add("auth-scroll");
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        setCenter(scroll);

        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(48);
        BorderPane.setMargin(feedback, new Insets(12, 0, 0, 0));
        setBottom(feedback);
    }

    private VBox buildHeader(
            Runnable onCatalog,
            Runnable onLibrary,
            Runnable onLogout) {

        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Button catalog = navigationButton("Catalog", onCatalog);
        Button library = navigationButton("My library", onLibrary);
        Button logout = navigationButton("Log out", onLogout);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(
                12, brand, spacer, catalog, library, logout
        );
        navigation.setAlignment(Pos.CENTER_LEFT);

        Label heading = new Label("Account settings");
        heading.getStyleClass().add("heading");

        accountDetails.getStyleClass().add("subtitle");
        accountDetails.setWrapText(true);

        Button reload = navigationButton("Reload account", this::refresh);

        VBox header = new VBox(
                12, navigation, heading, accountDetails, reload
        );
        header.setPadding(new Insets(0, 0, 20, 0));

        return header;
    }

    private Button navigationButton(String text, Runnable action) {
        Button button = new Button(text);
        button.getStyleClass().add("secondary-button");
        button.setOnAction(event -> action.run());
        return button;
    }

    private VBox buildProfileSection() {
        Label heading = sectionHeading("Profile");

        username.setPromptText("New username");
        username.setPrefColumnCount(24);

        Button saveUsername = new Button("Save username");
        saveUsername.getStyleClass().add("secondary-button");
        saveUsername.disableProperty().bind(
                username.textProperty().isEmpty()
        );
        saveUsername.setOnAction(event -> changeUsername());

        FlowPane usernameRow = new FlowPane(
                10, 10, username, saveUsername
        );

        email.setPromptText("New email address");
        email.setPrefColumnCount(24);

        Button saveEmail = new Button("Save email");
        saveEmail.getStyleClass().add("secondary-button");
        saveEmail.disableProperty().bind(email.textProperty().isEmpty());
        saveEmail.setOnAction(event -> changeEmail());

        FlowPane emailRow = new FlowPane(
                10, 10, email, saveEmail
        );

        return section(
                heading,
                fieldLabel("Username", username),
                usernameRow,
                fieldLabel("Email", email),
                emailRow
        );
    }

    private VBox buildPasswordSection() {
        currentPassword.setPromptText("Enter your current password");
        newPassword.setPromptText("Choose a new password");
        confirmPassword.setPromptText("Enter the new password again");

        Button save = new Button("Change password");
        save.getStyleClass().add("primary-button");

        save.disableProperty().bind(
                currentPassword.textProperty().isEmpty()
                        .or(newPassword.textProperty().isEmpty())
                        .or(confirmPassword.textProperty().isEmpty())
        );
        save.setOnAction(event -> changePassword());

        return section(
                sectionHeading("Password"),
                fieldLabel("Current password", currentPassword),
                currentPassword,
                fieldLabel("New password", newPassword),
                newPassword,
                fieldLabel("Confirm new password", confirmPassword),
                confirmPassword,
                save
        );
    }

    private VBox buildDeletionSection() {
        Label explanation = new Label(
                "Permanently delete your account and all personal library "
                        + "entries, including their progress and timestamps. "
                        + "Shared catalog entries remain available."
        );
        explanation.getStyleClass().add("subtitle");
        explanation.setWrapText(true);

        Button delete = new Button("Delete account");
        delete.getStyleClass().add("danger-button");
        delete.setOnAction(event -> confirmDeletion());

        return section(
                sectionHeading("Delete account"),
                explanation,
                delete
        );
    }

    private VBox section(javafx.scene.Node... children) {
        VBox section = new VBox(12, children);
        section.getStyleClass().add("creation-panel");
        return section;
    }

    private Label sectionHeading(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-heading");
        return label;
    }

    private Label fieldLabel(String text, Control control) {
        Label label = new Label(text);
        label.getStyleClass().add("field-label");
        label.setLabelFor(control);
        return label;
    }

    public void refresh() {
        feedback.setText("Loading account…");

        runTask(
                () -> new AccountDetails(
                        backend.getCurrentUsername(),
                        backend.getCurrentEmail()
                ),
                details -> {
                    displayAccount(details);
                    clearPasswords();
                    feedback.setText("");
                },
                error -> {
                    accountDetails.setText("Account details unavailable.");
                    showError(
                            error,
                            "Unable to load account details. Try Reload account."
                    );
                }
        );
    }

    private void displayAccount(AccountDetails details) {
        accountDetails.setText(
                details.username() + "  •  " + details.email()
        );

        username.setText(details.username());
        email.setText(details.email());

        accountLoaded = true;
        forms.setDisable(false);
    }

    private void changeUsername() {
        String value = username.getText();

        if (value.isBlank()) {
            feedback.setText("Enter a username.");
            return;
        }

        feedback.setText("Saving username…");

        runTask(
                () -> {
                    backend.getUserController().changeUsername(value);
                    return new AccountDetails(
                            backend.getCurrentUsername(),
                            backend.getCurrentEmail()
                    );
                },
                details -> {
                    displayAccount(details);
                    feedback.setText("Username updated.");
                },
                error -> showError(
                        error,
                        "We couldn't confirm the update. "
                                + "Sign in again to reload your account."
                )
        );
    }

    private void changeEmail() {
        String value = email.getText();

        if (value.isBlank()) {
            feedback.setText("Enter an email address.");
            return;
        }

        feedback.setText("Saving email…");

        runTask(
                () -> {
                    backend.getUserController().changeEmail(value);
                    return new AccountDetails(
                            backend.getCurrentUsername(),
                            backend.getCurrentEmail()
                    );
                },
                details -> {
                    displayAccount(details);
                    feedback.setText("Email updated.");
                },
                error -> showError(
                        error,
                        "We couldn't confirm the update. "
                                + "Sign in again to reload your account."
                )
        );
    }

    private void changePassword() {
        String current = currentPassword.getText();
        String replacement = newPassword.getText();

        if (current.isBlank() || replacement.isBlank()) {
            feedback.setText("Complete all password fields.");
            return;
        }

        if (!replacement.equals(confirmPassword.getText())) {
            feedback.setText("The new passwords do not match.");
            confirmPassword.clear();
            confirmPassword.requestFocus();
            return;
        }

        feedback.setText("Changing password…");

        runTask(
                () -> {
                    backend.getUserController().changePassword(
                            current, replacement
                    );
                    return null;
                },
                ignored -> {
                    clearPasswords();
                    feedback.setText(
                            "Password updated. Use your new password "
                                    + "the next time you sign in."
                    );
                },
                error -> {
                    clearPasswords();
                    showError(
                            error,
                            "We couldn't confirm the password change. "
                                    + "The change may have been saved."
                    );
                }
        );
    }

    private void clearPasswords() {
        currentPassword.clear();
        newPassword.clear();
        confirmPassword.clear();
    }

    private void confirmDeletion() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.initOwner(getScene().getWindow());
        confirmation.setTitle("Delete account");
        confirmation.setHeaderText("Permanently delete your account?");
        confirmation.setContentText(
                "Your account and all personal library entries will be "
                        + "deleted, including statuses and timestamps. "
                        + "This cannot be undone."
        );

        ButtonType delete = new ButtonType(
                "Delete account", ButtonBar.ButtonData.OK_DONE
        );

        confirmation.getButtonTypes().setAll(
                delete, ButtonType.CANCEL
        );

        confirmation.getDialogPane().getStylesheets().addAll(
                getScene().getStylesheets()
        );

        Button deleteButton = (Button) confirmation.getDialogPane()
                .lookupButton(delete);
        Button cancelButton = (Button) confirmation.getDialogPane()
                .lookupButton(ButtonType.CANCEL);

        deleteButton.setDefaultButton(false);
        cancelButton.setDefaultButton(true);

        if (confirmation.showAndWait()
                .orElse(ButtonType.CANCEL) != delete) {
            return;
        }

        feedback.setText("Deleting account…");

        runTask(
                () -> backend.getUserController().deleteCurrentUser(),
                deleted -> {
                    if (deleted) {
                        clearPasswords();
                        onDeleted.run();
                    } else {
                        feedback.setText(
                                "The account was not deleted. Please try again."
                        );
                    }
                },
                error -> showError(
                        error,
                        "We couldn't confirm account deletion. "
                                + "Check the database connection before retrying."
                )
        );
    }

    private void showError(Throwable error, String fallback) {
        if (error instanceof IllegalArgumentException
                || error instanceof AuthorizationException) {
            feedback.setText(error.getMessage());
        } else {
            error.printStackTrace();
            feedback.setText(fallback);
        }
    }

    private <T> void runTask(
            Callable<T> operation,
            Consumer<T> onSuccess,
            Consumer<Throwable> onFailure) {

        setDisable(true);

        Task<T> task = new Task<>() {
            @Override
            protected T call() throws Exception {
                return operation.call();
            }
        };

        task.setOnSucceeded(event -> {
            if (!isViewVisible()) {
                return;
            }

            setDisable(false);
            forms.setDisable(!accountLoaded);
            onSuccess.accept(task.getValue());
        });

        task.setOnFailed(event -> {
            if (!isViewVisible()) {
                return;
            }

            setDisable(false);
            forms.setDisable(!accountLoaded);
            onFailure.accept(task.getException());
        });

        executor.execute(task);
    }

    private boolean isViewVisible() {
        return getScene() != null
                && getScene().getWindow() != null
                && getScene().getWindow().isShowing();
    }
}