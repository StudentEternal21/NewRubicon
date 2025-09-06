package com.apacible.draw.controller;

import com.apacible.draw.model.Ellipse;
import com.apacible.draw.model.Line;
import com.apacible.draw.model.Rectangle;
import com.apacible.drawfx.DrawMode;
import com.apacible.draw.view.DrawingView;
import com.apacible.drawfx.service.AppService;
import com.apacible.drawfx.model.Shape;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController  implements MouseListener, MouseMotionListener {
    private Point end;
    final private DrawingView drawingView;

    Shape currentShape;
    AppService appService;
     public DrawingController(AppService appService, DrawingView drawingView){
       this.appService = appService;
         this.drawingView = drawingView;
         drawingView.addMouseListener(this);
         drawingView.addMouseMotionListener(this);
     }
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point start;
        if(appService.getDrawMode() == DrawMode.Idle) {
            start = e.getPoint();
            switch (appService.getShapeMode()){
                case Line:  currentShape = new Line(start, start);
                    break;
                case Rectangle:
                    currentShape = new Rectangle(start, start);
                    break;
                case  Ellipse:
                    currentShape = new Ellipse(start, start);
                    break;
            }
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape,false );
            appService.setDrawMode(DrawMode.MousePressed);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
         if(appService.getDrawMode() == DrawMode.MousePressed){
             end = e.getPoint();
             /* The commented code kept getting the red color from the shapes*/
             //appService.setColor(currentShape.getColor());
             currentShape.setColor(appService.getColor());
             currentShape.setFill(appService.getFill());
             appService.create(currentShape);
             appService.setDrawMode(DrawMode.Idle);
             drawingView.repaint();
           }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if(appService.getDrawMode() == DrawMode.MousePressed) {
                end = e.getPoint();
                currentShape.getRendererService().render(drawingView.getGraphics(), currentShape,true );
                appService.scale(currentShape,end);
                currentShape.getRendererService().render(drawingView.getGraphics(), currentShape,true );
           }
    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }
}
