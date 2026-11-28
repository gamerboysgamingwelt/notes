package de.ichbingamerboy.notes.activity;

import de.ichbingamerboy.notes.NotesAddon;
import net.labymod.api.client.component.Component;
import net.labymod.api.client.gui.icon.Icon;
import net.labymod.api.client.gui.navigation.elements.ScreenFactoryNavigationElement;

public class NotesNavigationElement extends ScreenFactoryNavigationElement {

  private final NotesAddon addon;

  public NotesNavigationElement(NotesAddon addon) {
    super(() -> new NotesActivity(addon));
    this.addon = addon;
  }

  @Override
  public String getWidgetId() {
    return "notes";
  }

  @Override
  public Component getDisplayName() {
    return Component.text("Notes");
  }

  @Override
  public Icon getIcon() {
    return Icon.texture(net.labymod.api.client.resources.ResourceLocation.create("notes", "themes/vanilla/textures/settings/icon.png"));
  }

  @Override
  public boolean isVisible() {
    return this.addon.configuration().enabled().get();
  }
}
