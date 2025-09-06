package com.apacible.drawfx.model;

import com.apacible.drawfx.DrawMode;
import com.apacible.drawfx.ShapeMode;
import lombok.Data;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
@Data
public class Drawing {

    private Color color;
    private Color fill;
    private ShapeMode shapeMode = ShapeMode.Rectangle;
    private DrawMode drawMode = DrawMode.Idle;
    List<Shape> shapes;
    public Drawing(){
        shapes = new ArrayList<>();
    }
}
