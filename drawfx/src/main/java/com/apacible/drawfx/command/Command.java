package com.apacible.drawfx.command;

public interface Command {
    void execute();
    void undo();
    void redo();
}
