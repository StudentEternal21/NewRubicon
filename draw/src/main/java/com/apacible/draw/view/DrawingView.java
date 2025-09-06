package com.apacible.draw.view;

import com.apacible.drawfx.model.Drawing;
import com.apacible.drawfx.model.Shape;
import com.apacible.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingView extends JPanel {
    AppService appService;

    public DrawingView(AppService appService){

        this.appService = appService;
        appService.setView(this);

    }

    @Override
    /* The paint component was the issue because the paint functon
     paints all of the gui not just the components used in painting*/
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Drawing drawing = (Drawing) appService.getModel();
        for(Shape shape : drawing.getShapes()){
            /*  I didn't realize that the setXOR mode kept being set to
            true kaya nagiging cyan ang color */
            shape.getRendererService().render(g, shape, false);
            appService.setView(this);
        }
    }
}
