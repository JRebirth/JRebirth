package org.jrebirth.af.component.behavior.dockable.data;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Dockable — null-safe metadata")
class DockableRegressionTest {

    @Test
    @DisplayName("toString survives when modelKey is unset")
    void toStringWithoutModelKey() {
        // Given
        final Dockable dockable = Dockable.create().name("tab-a");
        // When / Then
        assertDoesNotThrow(dockable::toString);
    }
}