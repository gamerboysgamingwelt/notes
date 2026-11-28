package de.ichbingamerboy.notes.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class NotesStorage {

  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private static final Type LIST_TYPE = new TypeToken<List<Note>>() {}.getType();

  private final File file;
  private final List<Note> notes = new ArrayList<>();

  public NotesStorage(File dataFolder) {
    if (!dataFolder.exists()) {
      dataFolder.mkdirs();
    }
    this.file = new File(dataFolder, "notes.json");
    this.load();
  }

  public void load() {
    this.notes.clear();
    if (!this.file.exists()) {
      return;
    }

    try (FileReader reader = new FileReader(this.file)) {
      List<Note> loaded = GSON.fromJson(reader, LIST_TYPE);
      if (loaded != null) {
        this.notes.addAll(loaded);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public void save() {
    try (FileWriter writer = new FileWriter(this.file)) {
      GSON.toJson(this.notes, writer);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public List<Note> getNotes() {
    return this.notes;
  }

  public void addNote(Note note) {
    this.notes.add(0, note);
    this.save();
  }

  public void removeNote(String id) {
    this.notes.removeIf(n -> n.getId().equals(id));
    this.save();
  }

  public Note findById(String id) {
    for (Note note : this.notes) {
      if (note.getId().equals(id)) {
        return note;
      }
    }
    return null;
  }
}
