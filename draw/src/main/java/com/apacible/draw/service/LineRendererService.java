package com.apacible.draw.service;

import com.apacible.draw.model.Line;
import com.apacible.drawfx.service.RendererService;
import com.apacible.drawfx.model.Shape;

import java.awt.*;


public class LineRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line line = (Line) shape;
        if(xor) {
            g.setXORMode(Color.red);
        }
        else {
            g.setColor(shape.getColor());
        }
        g.drawLine(line.getLocation().x, line.getLocation().y, line.getEnd().x, line.getEnd().y);
    }
}