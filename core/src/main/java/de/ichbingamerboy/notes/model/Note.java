package de.ichbingamerboy.notes.model;

import java.util.UUID;

public class Note {

  private final String id;
  private String title;
  private String content;
  private String server;
  private boolean pinned;
  private final long createdAt;

  public Note(String title, String content, String server) {
    this.id = UUID.randomUUID().toString();
    this.title = title;
    this.content = content;
    this.server = server;
    this.pinned = false;
    this.createdAt = System.currentTimeMillis();
  }

  public String getId() {
    return this.id;
  }

  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getContent() {
    return this.content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public String getServer() {
    return this.server;
  }

  public void setServer(String server) {
    this.server = server;
  }

  public boolean isPinned() {
    return this.pinned;
  }

  public void setPinned(boolean pinned) {
    this.pinned = pinned;
  }

  public long getCreatedAt() {
    return this.createdAt;
  }
}
