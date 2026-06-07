package org.jhotdraw.samples.svg.figures;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ExpectedScenarioState;
import com.tngtech.jgiven.annotation.ProvidedScenarioState;
import com.tngtech.jgiven.junit.ScenarioTest;
import org.junit.Test;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.data.Offset.offset;

public class SVGRectFigureBDDTest
        extends ScenarioTest<
        SVGRectFigureBDDTest.GivenRectangle,
        SVGRectFigureBDDTest.WhenRectangleBoundsAreSet,
        SVGRectFigureBDDTest.ThenRectangleBounds> {

    private static final double DELTA = 0.0001;

    @Test
    public void rectangle_can_be_created_by_dragging_from_top_left_to_bottom_right() {
        given().a_new_rectangle();

        when().the_rectangle_bounds_are_set_from_$_$_to_$_$(10, 20, 110, 70);

        then().the_rectangle_should_have_bounds_$_$_$_$(10, 20, 100, 50);
    }

    @Test
    public void rectangle_can_be_created_by_dragging_from_bottom_right_to_top_left() {
        given().a_new_rectangle();

        when().the_rectangle_bounds_are_set_from_$_$_to_$_$(110, 70, 10, 20);

        then().the_rectangle_should_have_bounds_$_$_$_$(10, 20, 100, 50);
    }

    @Test
    public void rectangle_keeps_minimum_size_when_user_clicks_without_dragging() {
        given().a_new_rectangle();

        when().the_rectangle_bounds_are_set_from_$_$_to_$_$(10, 20, 10, 20);

        then().the_rectangle_should_have_bounds_$_$_$_$(10, 20, 0.1, 0.1);
    }

    public static class GivenRectangle extends Stage<GivenRectangle> {

        @ProvidedScenarioState
        SVGRectFigure rectangle;

        public GivenRectangle a_new_rectangle() {
            rectangle = new SVGRectFigure();
            return self();
        }
    }

    public static class WhenRectangleBoundsAreSet extends Stage<WhenRectangleBoundsAreSet> {

        @ExpectedScenarioState
        SVGRectFigure rectangle;

        public WhenRectangleBoundsAreSet the_rectangle_bounds_are_set_from_$_$_to_$$_(
                double anchorX,
                double anchorY,
                double leadX,
                double leadY
        ) {
            rectangle.setBounds(
                    new Point2D.Double(anchorX, anchorY),
                    new Point2D.Double(leadX, leadY)
            );
            return self();
        }

        public WhenRectangleBoundsAreSet the_rectangle_bounds_are_set_from_$_$_to_$_$(
                double anchorX,
                double anchorY,
                double leadX,
                double leadY
        ) {
            return the_rectangle_bounds_are_set_from_$_$_to_$$_(
                    anchorX, anchorY, leadX, leadY
            );
        }
    }

    public static class ThenRectangleBounds extends Stage<ThenRectangleBounds> {

        @ExpectedScenarioState
        SVGRectFigure rectangle;

        public ThenRectangleBounds the_rectangle_should_have_bounds_$_$_$$_(
                double expectedX,
                double expectedY,
                double expectedWidth,
                double expectedHeight
        ) {
            Rectangle2D.Double bounds = rectangle.getBounds();

            assertThat(bounds.x).isCloseTo(expectedX, offset(DELTA));
            assertThat(bounds.y).isCloseTo(expectedY, offset(DELTA));
            assertThat(bounds.width).isCloseTo(expectedWidth, offset(DELTA));
            assertThat(bounds.height).isCloseTo(expectedHeight, offset(DELTA));

            return self();
        }

        public ThenRectangleBounds the_rectangle_should_have_bounds_$_$_$_$(
                double expectedX,
                double expectedY,
                double expectedWidth,
                double expectedHeight
        ) {
            return the_rectangle_should_have_bounds_$_$_$$_(
                    expectedX, expectedY, expectedWidth, expectedHeight
            );
        }
    }
}