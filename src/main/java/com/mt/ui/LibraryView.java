package com.mt.ui;

import com.mt.MTApplication;
import com.mt.auth.AuthorizationException;
import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;
import com.mt.model.UserMedia;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Function;

public class LibraryView extends BorderPane {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern(
                    "dd MMM yyyy HH:mm", Locale.ENGLISH
            );

    private final MTApplication backend;
    private final ExecutorService executor;

    private final TableView<LibraryRow> table = new TableView<>();
    private final TextField searchField = new TextField();
    private final ComboBox<String> typeFilter = new ComboBox<>();
    private final ComboBox<String> statusFilter = new ComboBox<>();

    private final Label resultCount = new Label();
    private final Label feedback = new Label();

    private final Button start = new Button("Start");
    private final Button pause = new Button("Pause");
    private final Button resume = new Button("Resume");
    private final Button drop = new Button("Drop");
    private final Button complete = new Button("Complete");
    private final Button replay = new Button("Replay");
    private final Button remove = new Button("Remove from library");

    // This record belongs to the UI and combines data for one table row.
    private record LibraryRow(UserMedia entry, Media media) {

        String title() {
            return media == null
                    ? "Unavailable catalog entry"
                    : media.getTitle();
        }
    }

    public LibraryView(
            MTApplication backend,
            ExecutorService executor,
            Runnable onCatalog,
            Runnable onAccount,
            Runnable onLogout) {

        this.backend = backend;
        this.executor = executor;

        setPadding(new Insets(8));

        setTop(buildHeader(onCatalog, onAccount, onLogout));
        setCenter(buildContent());

        wireActions();
        updateButtons();
    }

    private VBox buildHeader(
            Runnable onCatalog,
            Runnable onAccount,
            Runnable onLogout) {
        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Button catalog = new Button("Explore catalog");
        catalog.getStyleClass().add("secondary-button");
        catalog.setOnAction(event -> onCatalog.run());

        Button logout = new Button("Log out");
        logout.getStyleClass().add("secondary-button");
        logout.setOnAction(event -> onLogout.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button account = new Button("Account");
        account.getStyleClass().add("secondary-button");
        account.setOnAction(event -> onAccount.run());

        HBox navigation = new HBox(
                12, brand, spacer, catalog, account, logout
        );
        navigation.setAlignment(Pos.CENTER_LEFT);

        Label heading = new Label("My library");
        heading.getStyleClass().add("heading");

        Label description = new Label(
                "Track what you're enjoying, taking a break from, "
                        + "and finishing."
        );
        description.getStyleClass().add("subtitle");
        description.setWrapText(true);

        VBox header = new VBox(
                12, navigation, heading, description
        );
        header.setPadding(new Insets(0, 0, 24, 0));

        return header;
    }

    private VBox buildContent() {
        searchField.setPromptText("Search your library");
        searchField.setPrefColumnCount(20);
        searchField.setOnAction(event -> refresh());

        typeFilter.getItems().add("All types");
        for (MediaType type : MediaType.values()) {
            typeFilter.getItems().add(displayName(type));
        }
        typeFilter.getSelectionModel().selectFirst();
        typeFilter.setPrefWidth(145);

        statusFilter.getItems().add("All statuses");
        for (MediaStatus status : MediaStatus.values()) {
            statusFilter.getItems().add(displayName(status));
        }
        statusFilter.getSelectionModel().selectFirst();
        statusFilter.setPrefWidth(165);

        Button search = new Button("Search");
        search.getStyleClass().add("primary-button");
        search.setOnAction(event -> refresh());

        Button reset = new Button("Reset");
        reset.getStyleClass().add("secondary-button");
        reset.setOnAction(event -> {
            searchField.clear();
            typeFilter.getSelectionModel().selectFirst();
            statusFilter.getSelectionModel().selectFirst();
            refresh();
        });

        FlowPane filters = new FlowPane(
                10, 10,
                searchField, typeFilter, statusFilter, search, reset
        );

        configureTable();

        resultCount.getStyleClass().add("subtitle");

        for (Button button : List.of(start, pause, resume, drop, replay)) {
            button.getStyleClass().add("secondary-button");
        }

        complete.getStyleClass().add("primary-button");
        remove.getStyleClass().add("danger-button");

        FlowPane actions = new FlowPane(
                10, 10, start, pause, resume, drop, complete, replay
        );

        FlowPane footer = new FlowPane(
                18, 10, remove, resultCount
        );
        footer.setAlignment(Pos.CENTER_LEFT);

        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(48);

        VBox content = new VBox(
                16, filters, table, actions, footer, feedback
        );
        VBox.setVgrow(table, Priority.ALWAYS);

        return content;
    }

    private void configureTable() {
        addColumn("Title", LibraryRow::title, 330);

        addColumn(
                "Type",
                row -> row.media() == null
                        ? "—"
                        : displayName(row.media().getMediaType()),
                110
        );

        addColumn(
                "Status",
                row -> displayName(row.entry().getMediaStatus()),
                140
        );

        addColumn(
                "Added",
                row -> formatDate(row.entry().getAddedAt()),
                180
        );

        addColumn(
                "Completed",
                row -> formatDate(row.entry().getCompletedAt()),
                180
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );
        table.setMinHeight(220);
        table.setPlaceholder(new Label("Loading your library…"));

        table.getSelectionModel().selectedItemProperty().addListener(
                (observable, previous, selected) -> updateButtons()
        );
    }

    private void addColumn(
            String heading,
            Function<LibraryRow, String> value,
            double width) {

        TableColumn<LibraryRow, String> column =
                new TableColumn<>(heading);

        column.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(
                        value.apply(cell.getValue())
                )
        );

        column.setPrefWidth(width);
        table.getColumns().add(column);
    }

    private void wireActions() {
        var controller = backend.getUserMediaController();

        start.setOnAction(event ->
                changeStatus(controller::startMedia, "Started"));

        pause.setOnAction(event ->
                changeStatus(controller::pauseMedia, "Paused"));

        resume.setOnAction(event ->
                changeStatus(controller::resumeMedia, "Resumed"));

        drop.setOnAction(event ->
                changeStatus(controller::dropMedia, "Dropped"));

        complete.setOnAction(event ->
                changeStatus(controller::completeMedia, "Completed"));

        replay.setOnAction(event ->
                changeStatus(controller::replayMedia, "Restarted"));

        remove.setOnAction(event -> removeSelected());
    }

    private void updateButtons() {
        LibraryRow selected =
                table.getSelectionModel().getSelectedItem();

        MediaStatus status = selected == null
                ? null
                : selected.entry().getMediaStatus();

        start.setDisable(status != MediaStatus.TODO);

        pause.setDisable(status != MediaStatus.IN_PROGRESS);

        resume.setDisable(
                status != MediaStatus.PAUSED
                        && status != MediaStatus.DROPPED
        );

        drop.setDisable(
                status != MediaStatus.IN_PROGRESS
                        && status != MediaStatus.PAUSED
        );

        complete.setDisable(status != MediaStatus.IN_PROGRESS);
        replay.setDisable(status != MediaStatus.COMPLETED);
        remove.setDisable(selected == null);
    }

    public void refresh() {
        loadLibrary("");
    }

    private void loadLibrary(String notice) {
        String text = searchField.getText().strip();
        String title = text.isEmpty() ? null : text;

        int typeIndex = typeFilter.getSelectionModel().getSelectedIndex();
        MediaType type = typeIndex <= 0
                ? null
                : MediaType.values()[typeIndex - 1];

        int statusIndex =
                statusFilter.getSelectionModel().getSelectedIndex();

        MediaStatus status = statusIndex <= 0
                ? null
                : MediaStatus.values()[statusIndex - 1];

        LibraryRow selected =
                table.getSelectionModel().getSelectedItem();

        Long selectedId = selected == null
                ? null
                : selected.entry().getUserMediaId();

        feedback.setText(
                notice.isEmpty() ? "Loading your library…" : notice
        );

        runTask(
                () -> fetchRows(title, type, status),
                rows -> {
                    table.getItems().setAll(rows);
                    table.sort();

                    table.setPlaceholder(new Label(
                            "No entries match. Explore the catalog "
                                    + "to add media, or reset your filters."
                    ));

                    resultCount.setText(
                            rows.size()
                                    + (rows.size() == 1 ? " entry" : " entries")
                    );

                    if (selectedId != null) {
                        for (LibraryRow row : table.getItems()) {
                            if (selectedId.equals(
                                    row.entry().getUserMediaId())) {

                                table.getSelectionModel().select(row);
                                table.scrollTo(row);
                                break;
                            }
                        }
                    }

                    updateButtons();
                    feedback.setText(notice);
                },
                error -> {
                    table.getItems().clear();
                    updateButtons();

                    resultCount.setText("Library unavailable");
                    table.setPlaceholder(
                            new Label("Unable to load your library.")
                    );

                    showError(
                            error,
                            notice.isEmpty()
                                    ? "Unable to load your library. "
                                    + "Use Search to try again."
                                    : notice + " Refresh failed. "
                                    + "Use Search to reload your library."
                    );
                }
        );
    }

    private List<LibraryRow> fetchRows(
            String title,
            MediaType type,
            MediaStatus status) {

        List<UserMedia> entries = backend.getUserMediaController()
                .searchAndFilterUserMedia(title, type, status);

        if (entries.isEmpty()) {
            return List.of();
        }

        Map<Long, Media> catalog = new HashMap<>();

        for (Media media : backend.getMediaController().getAllMedia()) {
            catalog.put(media.getMediaId(), media);
        }

        List<LibraryRow> rows = new ArrayList<>();

        for (UserMedia entry : entries) {
            rows.add(new LibraryRow(
                    entry,
                    catalog.get(entry.getMediaId())
            ));
        }

        return rows;
    }

    private void changeStatus(
            Function<UserMedia, UserMedia> action,
            String successVerb) {

        LibraryRow selected =
                table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        feedback.setText("Updating your library…");

        runTask(
                () -> action.apply(selected.entry()),
                updated -> loadLibrary(
                        successVerb + " \"" + selected.title() + "\"."
                ),
                error -> showError(
                        error,
                        "We couldn't confirm the update. "
                                + "Use Search to reload before trying again."
                )
        );
    }

    private void removeSelected() {
        LibraryRow selected =
                table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        Alert confirmation = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        confirmation.initOwner(getScene().getWindow());
        confirmation.setTitle("Remove from library");
        confirmation.setHeaderText(
                "Remove \"" + selected.title() + "\"?"
        );
        confirmation.setContentText(
                "This removes your library entry and its progress. "
                        + "The shared catalog entry remains available."
        );

        ButtonType removeButton = new ButtonType(
                "Remove", ButtonBar.ButtonData.OK_DONE
        );

        confirmation.getButtonTypes().setAll(
                removeButton, ButtonType.CANCEL
        );

        confirmation.getDialogPane().getStylesheets().addAll(
                getScene().getStylesheets()
        );

        // Make cancellation the default keyboard action.
        Button confirm = (Button) confirmation.getDialogPane()
                .lookupButton(removeButton);

        Button cancel = (Button) confirmation.getDialogPane()
                .lookupButton(ButtonType.CANCEL);

        confirm.setDefaultButton(false);
        cancel.setDefaultButton(true);

        if (confirmation.showAndWait()
                .orElse(ButtonType.CANCEL) != removeButton) {
            return;
        }

        feedback.setText("Removing entry…");

        runTask(
                () -> backend.getUserMediaController()
                        .deleteUserMedia(
                                selected.entry().getUserMediaId()
                        ),
                deleted -> loadLibrary(
                        deleted
                                ? "Removed \"" + selected.title()
                                + "\" from your library."
                                : "No entry was removed. The library was reloaded."
                ),
                error -> showError(
                        error,
                        "We couldn't confirm removal. "
                                + "Use Search to reload before trying again."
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
            onSuccess.accept(task.getValue());
        });

        task.setOnFailed(event -> {
            if (!isViewVisible()) {
                return;
            }

            setDisable(false);
            onFailure.accept(task.getException());
        });

        executor.execute(task);
    }

    private boolean isViewVisible() {
        return getScene() != null
                && getScene().getWindow() != null
                && getScene().getWindow().isShowing();
    }

    private static String formatDate(LocalDateTime date) {
        return date == null ? "—" : date.format(DATE_FORMAT);
    }

    private static String displayName(Enum<?> value) {
        if (value == null) {
            return "Unknown";
        }

        if (value == MediaStatus.TODO) {
            return "To do";
        }

        String text = value.name()
                .toLowerCase(Locale.ROOT)
                .replace('_', ' ');

        return Character.toUpperCase(text.charAt(0))
                + text.substring(1);
    }
}