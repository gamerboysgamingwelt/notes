package de.ichbingamerboy.notes.activity;

import de.ichbingamerboy.notes.NotesAddon;
import de.ichbingamerboy.notes.model.Note;
import net.labymod.api.client.gui.screen.Parent;
import net.labymod.api.client.gui.screen.activity.Activity;
import net.labymod.api.client.gui.screen.activity.AutoActivity;
import net.labymod.api.client.gui.screen.activity.Link;
import net.labymod.api.client.gui.screen.widget.Widget;
import net.labymod.api.client.gui.screen.widget.widgets.ComponentWidget;
import net.labymod.api.client.gui.screen.widget.widgets.input.ButtonWidget;
import net.labymod.api.client.gui.screen.widget.widgets.input.TextFieldWidget;
import net.labymod.api.client.gui.screen.widget.widgets.layout.FlexibleContentWidget;
import net.labymod.api.client.gui.screen.widget.widgets.layout.ScrollWidget;
import net.labymod.api.client.gui.screen.widget.widgets.layout.list.VerticalListWidget;
import net.labymod.api.client.component.Component;
import net.labymod.api.client.component.format.NamedTextColor;
import java.util.List;

@AutoActivity
@Link("activity.lss")
public class NotesActivity extends Activity {

  private final NotesAddon addon;
  private VerticalListWidget<Widget> listWidget;
  private TextFieldWidget titleInput;
  private TextFieldWidget contentInput;

  public NotesActivity(NotesAddon addon) {
    this.addon = addon;
  }

  @Override
  public void initialize(Parent parent) {
    super.initialize(parent);

    FlexibleContentWidget container = new FlexibleContentWidget();
    container.addId("notes-container");

    ComponentWidget header = ComponentWidget.component(
        Component.text("Notizen", NamedTextColor.YELLOW)
    );
    header.addId("notes-header");
    container.addContent(header);

    FlexibleContentWidget inputRow = new FlexibleContentWidget();
    inputRow.addId("input-row");

    this.titleInput = new TextFieldWidget();
    this.titleInput.placeholder(Component.text("Titel (z.B. Kaktus Upgrade #4)"));
    this.titleInput.addId("title-input");

    this.contentInput = new TextFieldWidget();
    this.contentInput.placeholder(Component.text("Was brauchst du? (z.B. 500k Kakteen, 5k Gold)"));
    this.contentInput.addId("content-input");

    ButtonWidget addButton = ButtonWidget.text("Hinzufügen", () -> {
      String title = this.titleInput.getText().trim();
      String content = this.contentInput.getText().trim();
      if (title.isEmpty() && content.isEmpty()) {
        return;
      }
      if (title.isEmpty()) {
        title = "Notiz";
      }

      String server = "";
      if (this.labyAPI.serverController().isConnected()) {
        server = this.labyAPI.serverController().getCurrentServerData().address().getHost();
      }

      this.addon.getStorage().addNote(new Note(title, content, server));
      this.titleInput.setText("");
      this.contentInput.setText("");
      this.reloadNotes();
    });
    addButton.addId("add-button");

    inputRow.addContent(this.titleInput);
    inputRow.addContent(this.contentInput);
    inputRow.addContent(addButton);
    container.addContent(inputRow);

    this.listWidget = new VerticalListWidget<>();
    this.listWidget.addId("notes-list");

    ScrollWidget scrollWidget = new ScrollWidget(this.listWidget);
    scrollWidget.addId("notes-scroll");
    container.addContent(scrollWidget);

    this.document.addChild(container);
    this.reloadNotes();
  }

  private void reloadNotes() {
    this.listWidget.removeChildIf(widget -> true);
    List<Note> notes = this.addon.getStorage().getNotes();

    for (Note note : notes) {
      FlexibleContentWidget noteEntry = new FlexibleContentWidget();
      noteEntry.addId("note-card");

      String serverTag = note.getServer().isEmpty() ? "" : " [" + note.getServer() + "]";
      ComponentWidget titleWidget = ComponentWidget.component(
          Component.text(note.getTitle() + serverTag, NamedTextColor.GOLD)
      );
      titleWidget.addId("card-title");

      ComponentWidget contentWidget = ComponentWidget.component(
          Component.text(note.getContent(), NamedTextColor.WHITE)
      );
      contentWidget.addId("card-content");

      ButtonWidget deleteButton = ButtonWidget.text("X", () -> {
        this.addon.getStorage().removeNote(note.getId());
        this.reloadNotes();
      });
      deleteButton.addId("delete-button");

      noteEntry.addContent(titleWidget);
      noteEntry.addContent(contentWidget);
      noteEntry.addContent(deleteButton);

      this.listWidget.addChild(noteEntry);
    }
  }
}
