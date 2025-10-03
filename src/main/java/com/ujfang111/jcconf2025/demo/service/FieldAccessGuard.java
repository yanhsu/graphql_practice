package com.ujfang111.jcconf2025.demo.service;

import com.ujfang111.jcconf2025.demo.config.security.UserSecurityContextHolder;
import graphql.schema.DataFetchingFieldSelectionSet;
import graphql.schema.SelectedField;
import lombok.SneakyThrows;

import java.nio.file.AccessDeniedException;
import java.util.List;

public final class FieldAccessGuard {

    private FieldAccessGuard() {
    }
    /**
     * Extract the concrete field paths requested by the client
     * and perform field-level authorization checks.
     */
    @SneakyThrows
    public static void assertAllowed(DataFetchingFieldSelectionSet sel) {
        // Collect all selected leaf and intermediate fields.
        // Spring for GraphQL provides their fully-qualified names relative to the current resolver.
        List<String> requested = sel.getFields().stream()
                .map(SelectedField::getFullyQualifiedName).toList(); // e.g. "PaginatedWizard.content/Wizard.wizardName"

        // Filter out fields that the current user is not allowed to access
        List<String> denied = requested.stream().filter(field -> !isAllowed(field)).toList();

        if (!denied.isEmpty()) {
            throw new AccessDeniedException("Field-level access denied: " + denied);
        }
    }

    /**
     * Check if a given field path is allowed for the current user.
     * In a real application, this should verify against the user's permissions
     * derived from OAuth2 principal claims or role-based rules.
     *
     * Demo-only: always returns true.
     */
    private static boolean isAllowed(String path) {
        UserSecurityContextHolder userSecurityContextHolder = UserSecurityContextHolder.getContext();
        // TODO Demo placeholder: implement actual field-level security checks
        if(path.contains("status")) {
           return false;
        }
        return true;
    }
}
