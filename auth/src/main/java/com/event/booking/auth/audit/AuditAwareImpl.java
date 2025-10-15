package com.event.booking.auth.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {
    /**
     * Returns the current auditor. In a real application, this would typically be the currently authenticated user.
     * Here, we return a fixed value "AUTH_MS" for demonstration purposes.
     *
     * @return an Optional containing the current auditor's identifier
     */
    @NonNull
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("AUTH_MS");
    }
}
