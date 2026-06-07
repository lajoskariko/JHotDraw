package org.jhotdraw.samples.svg.figures;

import org.junit.Test;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import static org.junit.Assert.assertEquals;

public class SVGRectFigureTest {

    private static final double DELTA = 0.0001;

    @Test
    public void setBoundsShouldUseAnchorAndLeadAsRectangleBounds() {
        SVGRectFigure rectangle = new SVGRectFigure();

        rectangle.setBounds(
                new Point2D.Double(10, 20),
                new Point2D.Double(110, 70)
        );

        Rectangle2D.Double bounds = rectangle.getBounds();

        assertEquals(10.0, bounds.x, DELTA);
        assertEquals(20.0, bounds.y, DELTA);
        assertEquals(100.0, bounds.width, DELTA);
        assertEquals(50.0, bounds.height, DELTA);
    }

    @Test
    public void setBoundsShouldWorkWhenDraggingFromBottomRightToTopLeft() {
        SVGRectFigure rectangle = new SVGRectFigure();

        rectangle.setBounds(
                new Point2D.Double(110, 70),
                new Point2D.Double(10, 20)
        );

        Rectangle2D.Double bounds = rectangle.getBounds();

        assertEquals(10.0, bounds.x, DELTA);
        assertEquals(20.0, bounds.y, DELTA);
        assertEquals(100.0, bounds.width, DELTA);
        assertEquals(50.0, bounds.height, DELTA);
    }

    @Test
    public void setBoundsShouldKeepMinimalSizeWhenAnchorAndLeadAreEqual() {
        SVGRectFigure rectangle = new SVGRectFigure();

        rectangle.setBounds(
                new Point2D.Double(10, 20),
                new Point2D.Double(10, 20)
        );

        Rectangle2D.Double bounds = rectangle.getBounds();

        assertEquals(10.0, bounds.x, DELTA);
        assertEquals(20.0, bounds.y, DELTA);
        assertEquals(0.1, bounds.width, DELTA);
        assertEquals(0.1, bounds.height, DELTA);
    }
}