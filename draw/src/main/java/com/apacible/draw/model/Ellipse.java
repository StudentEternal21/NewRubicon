package com.apacible.draw.model;

import com.apacible.draw.service.EllipseRenderer;
import com.apacible.drawfx.model.Shape;

import java.awt.*;

public class Ellipse extends Shape {
       public Ellipse(Point start, Point end){
        super(start);
        this.setEnd(end);
        this.setColor(Color.BLACK) ;
        this.setRendererService(new EllipseRenderer());
    }
 }