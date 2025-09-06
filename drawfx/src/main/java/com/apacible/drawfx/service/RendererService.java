package com.apacible.drawfx.service;

import com.apacible.drawfx.model.Shape;
import java.awt.*;

public interface RendererService {
    void render(Graphics g, Shape shape, boolean xor);
}
