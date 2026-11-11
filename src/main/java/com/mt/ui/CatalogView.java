package com.mt.ui;

import com.mt.MTApplication;
import com.mt.auth.AuthorizationException;
import com.mt.controller.MediaController;
import com.mt.model.Media;
import com.mt.model.MediaType;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;

public class CatalogView extends BorderPane {

    private final MTApplication backend;
    private final ExecutorService executor;

    private final TableView<Media> table = new TableView<>();
    private final TextField searchField = new TextField();
    private final ComboBox<String> searchType = new ComboBox<>();

    private final Label resultCount = new Label();
    private final Label feedback = new Label();

    private final TextField newTitle = new TextField();
    private final ComboBox<String> newType = new ComboBox<>();

    public CatalogView(
            MTApplication backend,
            ExecutorService executor,
            Runnable onLibrary,
            Runnable onAccount,
            Runnable onLogout) {

        this.backend = backend;
        this.executor = executor;

        getStyleClass().add("catalog-view");
        setPadding(new Insets(8));

        setTop(buildHeader(onLibrary, onAccount, onLogout));
        setCenter(buildCatalog());
        setBottom(buildCreationForm());
    }

    private VBox buildHeader(
            Runnable onLibrary,
            Runnable onAccount,
            Runnable onLogout) {
        Label brand = new Label("MEDIA TRACKER");
        brand.getStyleClass().add("brand");

        Label heading = new Label("Explore the catalog");
        heading.getStyleClass().add("heading");

        Label description = new Label(
                "Discover something new and add it to your personal library."
        );
        description.getStyleClass().add("subtitle");
        description.setWrapText(true);

        Button logout = new Button("Log out");
        logout.getStyleClass().add("secondary-button");
        logout.setOnAction(event -> onLogout.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button library = new Button("My library");
        library.getStyleClass().add("secondary-button");
        library.setOnAction(event -> onLibrary.run());

        Button account = new Button("Account");
        account.getStyleClass().add("secondary-button");
        account.setOnAction(event -> onAccount.run());

        HBox topRow = new HBox(
                16, brand, spacer, library, account, logout
        );
        topRow.setAlignment(Pos.CENTER_LEFT);

        VBox header = new VBox(12, topRow, heading, description);
        header.setPadding(new Insets(0, 0, 24, 0));

        return header;
    }

    private VBox buildCatalog() {
        searchField.setPromptText("Search by title");
        searchField.setPrefColumnCount(20);
        searchField.setOnAction(event -> refresh());

        searchType.getItems().add("All types");

        for (MediaType type : MediaType.values()) {
            searchType.getItems().add(displayType(type));
        }

        searchType.getSelectionModel().selectFirst();
        searchType.setPrefWidth(150);

        Button search = new Button("Search");
        search.getStyleClass().add("primary-button");
        search.setOnAction(event -> refresh());

        Button reset = new Button("Reset");
        reset.getStyleClass().add("secondary-button");
        reset.setOnAction(event -> {
            searchField.clear();
            searchType.getSelectionModel().selectFirst();
            refresh();
        });

        FlowPane filters = new FlowPane(
                10, 10, searchField, searchType, search, reset
        );
        filters.setAlignment(Pos.CENTER_LEFT);

        configureTable();

        resultCount.getStyleClass().add("subtitle");

        Button addToLibrary = new Button("Add selected to my library");
        addToLibrary.getStyleClass().add("primary-button");

        addToLibrary.disableProperty().bind(
                table.getSelectionModel()
                        .selectedItemProperty()
                        .isNull()
        );

        addToLibrary.setOnAction(event -> addSelectedToLibrary());

        FlowPane actions = new FlowPane(
                16, 10, addToLibrary, resultCount
        );
        actions.setAlignment(Pos.CENTER_LEFT);

        feedback.getStyleClass().add("feedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(42);

        VBox catalog = new VBox(
                16, filters, table, actions, feedback
        );

        VBox.setVgrow(table, Priority.ALWAYS);

        return catalog;
    }

    private void configureTable() {
        TableColumn<Media, String> titleColumn =
                new TableColumn<>("Title");

        titleColumn.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getTitle())
        );
        titleColumn.setPrefWidth(460);

        TableColumn<Media, String> typeColumn =
                new TableColumn<>("Type");

        typeColumn.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(
                        displayType(cell.getValue().getMediaType())
                )
        );
        typeColumn.setPrefWidth(150);

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

        TableColumn<Media, String> addedColumn =
                new TableColumn<>("Catalog date");

        addedColumn.setCellValueFactory(cell -> {
            Media media = cell.getValue();

            String date = media.getInsertedAt() == null
                    ? "—"
                    : media.getInsertedAt().format(dateFormat);

            return new ReadOnlyStringWrapper(date);
        });
        addedColumn.setPrefWidth(170);

        table.getColumns().add(titleColumn);
        table.getColumns().add(typeColumn);
        table.getColumns().add(addedColumn);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPlaceholder(new Label("Search the catalog to get started."));
        table.setMinHeight(180);
        table.getSelectionModel().setSelectionMode(
                SelectionMode.SINGLE
        );
    }

    private VBox buildCreationForm() {
        Label heading = new Label("Can't find your media?");
        heading.getStyleClass().add("section-heading");

        Label description = new Label(
                "Create a shared catalog entry, then add it to your library."
        );
        description.getStyleClass().add("subtitle");
        description.setWrapText(true);

        newTitle.setPromptText("Media title");
        newTitle.setPrefColumnCount(24);

        for (MediaType type : MediaType.values()) {
            newType.getItems().add(displayType(type));
        }

        newType.setPromptText("Choose type");
        newType.setPrefWidth(150);

        Button create = new Button("Create entry");
        create.getStyleClass().add("secondary-button");

        create.disableProperty().bind(
                newTitle.textProperty().isEmpty()
                        .or(newType.valueProperty().isNull())
        );

        create.setOnAction(event -> createEntry());

        FlowPane fields = new FlowPane(
                10, 10, newTitle, newType, create
        );

        VBox panel = new VBox(10, heading, description, fields);
        panel.getStyleClass().add("creation-panel");

        BorderPane.setMargin(panel, new Insets(16, 0, 0, 0));

        return panel;
    }

    public void refresh() {
        loadCatalog(null, "");
    }

    private void loadCatalog(Long preferredSelectionId, String notice) {
        String title = searchField.getText().strip();

        MediaType type = searchType.getSelectionModel()
                .getSelectedIndex() <= 0
                ? null
                : parseType(searchType.getValue());

        Media selected = table.getSelectionModel().getSelectedItem();

        Long selectionId = preferredSelectionId != null
                ? preferredSelectionId
                : selected == null ? null : selected.getMediaId();

        feedback.setText(
                notice.isEmpty() ? "Loading catalog…" : notice
        );

        runTask(
                () -> {
                    MediaController controller = backend.getMediaController();

                    if (title.isEmpty()) {
                        return type == null
                                ? controller.getAllMedia()
                                : controller.findMediaByMediaType(type);
                    }

                    return type == null
                            ? controller.searchMediaByTitle(title)
                            : controller.searchMediaByTitleAndMediaType(
                            title, type
                    );
                },
                results -> {
                    displayResults(results, selectionId);
                    feedback.setText(notice);
                },
                error -> {
                    table.getItems().clear();
                    resultCount.setText("Catalog unavailable");
                    table.setPlaceholder(
                            new Label("Unable to load the catalog.")
                    );

                    showError(error, notice.isEmpty()
                            ? "Unable to load the catalog. Please try again."
                            : notice + " The catalog could not be refreshed. "
                            + "Use Search to retry loading.");
                }
        );
    }

    private void displayResults(List<Media> results, Long selectionId) {
        table.getItems().setAll(results);
        table.sort();

        table.setPlaceholder(new Label("No matching catalog entries."));
        resultCount.setText(
                results.size() + (results.size() == 1 ? " entry" : " entries")
        );

        if (selectionId == null) {
            return;
        }

        for (Media media : table.getItems()) {
            if (selectionId.equals(media.getMediaId())) {
                table.getSelectionModel().select(media);
                table.scrollTo(media);
                break;
            }
        }
    }

    private void addSelectedToLibrary() {
        Media selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            return;
        }

        feedback.setText("Adding to your library…");

        runTask(
                () -> backend.getUserMediaController()
                        .createUserMedia(selected),
                saved -> feedback.setText(
                        "Added \"" + selected.getTitle()
                                + "\" to your library as To do."
                ),
                error -> showError(
                        error,
                        "We couldn't confirm the addition. "
                                + "Check your connection and library before retrying."
                )
        );
    }

    private void createEntry() {
        String title = newTitle.getText().strip();
        String selectedType = newType.getValue();

        if (title.isEmpty() || selectedType == null) {
            feedback.setText("Enter a title and choose a media type.");
            return;
        }

        MediaType type = parseType(selectedType);

        feedback.setText("Creating catalog entry…");

        runTask(
                () -> backend.getMediaController().createMedia(title, type),
                created -> {
                    newTitle.clear();
                    newType.getSelectionModel().clearSelection();

                    searchField.clear();
                    searchType.getSelectionModel().selectFirst();

                    loadCatalog(
                            created.getMediaId(),
                            "Created \"" + created.getTitle()
                                    + "\". Select it to add it to your library."
                    );
                },
                error -> showError(
                        error,
                        "We couldn't confirm creation. "
                                + "Search for the entry before trying again."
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
            if (getScene() == null
                    || !getScene().getWindow().isShowing()) {
                return;
            }

            setDisable(false);
            onSuccess.accept(task.getValue());
        });

        task.setOnFailed(event -> {
            if (getScene() == null
                    || !getScene().getWindow().isShowing()) {
                return;
            }

            setDisable(false);
            onFailure.accept(task.getException());
        });

        executor.execute(task);
    }

    private static String displayType(MediaType type) {
        String text = type.name().toLowerCase(Locale.ROOT);
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    private static MediaType parseType(String text) {
        return MediaType.valueOf(text.toUpperCase(Locale.ROOT));
    }
}