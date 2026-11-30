package org.jrebirth.af.component.behavior.swipable.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import javafx.scene.input.SwipeEvent;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@DisplayName("Swipable — redo/undo event pairing")
class SwipableRegressionTest {

    @ParameterizedTest
    @EnumSource(value = Swipable.SwipableKind.class, names = { "Left", "Top", "Right", "Bottom" })
    @DisplayName("Each swipable kind maps redo and undo to opposite swipe directions")
    void redoUndoOpposite(Swipable.SwipableKind kind) {
        // Given
        final Swipable swipable = Swipable.create().swipableKind(kind);
        // When
        final var redo = swipable.redo();
        final var undo = swipable.undo();
        // Then
        assertNotEquals(redo, undo, kind + " redo and undo must differ");
        if (kind == Swipable.SwipableKind.Right) {
            assertEquals(SwipeEvent.SWIPE_LEFT, redo);
            assertEquals(SwipeEvent.SWIPE_RIGHT, undo);
        }
    }
}