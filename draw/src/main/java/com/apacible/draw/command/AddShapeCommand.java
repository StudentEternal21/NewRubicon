package com.apacible.draw.command;

import com.apacible.drawfx.command.Command;
import com.apacible.drawfx.model.Shape;
import com.apacible.drawfx.service.AppService;

public class AddShapeCommand implements Command{
    Shape shape;
    AppService appService;

    public AddShapeCommand(AppService appService, Shape shape){
        this.shape = shape;
        this.appService = appService;
    }
    @Override
    public void execute() {
        appService.create(shape);
    }

    @Override
    public void undo() {
        appService.delete(shape);
    }

    @Override
    public void redo() {
        appService.create(shape);
    }
}