package de.ichbingamerboy.notes;

import de.ichbingamerboy.notes.activity.NotesNavigationElement;
import de.ichbingamerboy.notes.model.NotesStorage;
import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;
import java.io.File;

@AddonMain
public class NotesAddon extends LabyAddon<NotesConfiguration> {

  private NotesStorage storage;

  @Override
  protected void enable() {
    this.registerSettingCategory();

    File addonFolder = new File(this.labyAPI().labyModLoader().getGameDirectory().toFile(), "labymod-neo/notes");
    this.storage = new NotesStorage(addonFolder);

    this.labyAPI().navigationService().register(new NotesNavigationElement(this));
  }

  public NotesStorage getStorage() {
    return this.storage;
  }

  @Override
  protected Class<NotesConfiguration> configurationClass() {
    return NotesConfiguration.class;
  }
}
