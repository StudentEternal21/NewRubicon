package com.apacible.draw.service;

import com.apacible.draw.model.Rectangle;
import com.apacible.drawfx.model.Shape;
import com.apacible.drawfx.service.RendererService;

import java.awt.*;

public class RectangleRendererService implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle line = (Rectangle) shape;
        if(xor) {
            g.setXORMode(Color.red);
        }
        else {
            g.setColor(shape.getColor());
        }
        int x = shape.getLocation().x;
        int y = shape.getLocation().y;
        int width = shape.getEnd().x-shape.getLocation().x;
        int height = shape.getEnd().y-shape.getLocation().y;
        if(width < 0) {
            x = shape.getEnd().x;
            width = -width;
        }
        if(height < 0) {
            y = shape.getEnd().y ;
            height = -height;
        }
        Color fillColor = shape.getFill();
        if (fillColor != null) {
            g.setColor(fillColor);
            g.fillRect(x, y, width, height);
        }
        else {
            g.drawRect(x, y, width, height);
        }


    }
}
