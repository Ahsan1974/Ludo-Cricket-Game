package org.example.ludocricket.config;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.component.page.Push;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.theme.Theme;
import org.springframework.context.annotation.Configuration;

/**
 * VaadinConfig
 *
 * This configuration class defines application-level Vaadin settings:
 * - Enables optional server push (for UI auto-refresh)
 * - Sets up Progressive Web App (PWA) metadata
 * - Applies default theme and app shell configuration
 *
 * Note: Since your game runs locally on one device,
 * push and PWA features are optional but useful for future extension.
 */
@Configuration
@Push  // Enables real-time UI updates (you can remove if not needed)
//@Theme(value = "ludo-theme")  // optional custom theme name (see frontend/themes)
@PWA(
        name = "Ludo Cricket",
        shortName = "LudoCricket",
        description = "Single-device Ludo Cricket Game using Vaadin and Spring Boot"
//        enableInstallPrompt = true
)
public class VaadinConfig implements AppShellConfigurator {
    // No explicit bean definitions are needed here.
    // Vaadin auto-configures routing, theming, and frontend resources.

    // You can add additional configuration if required in future, for example:
    // - customizing push mode
    // - adding error handlers
    // - defining resource caching
}
