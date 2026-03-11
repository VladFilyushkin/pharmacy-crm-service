package com.vladislav.audit;

import java.util.Optional;

import lombok.Setter;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

@Component
@Setter
public class AuditorAwareImpl implements AuditorAware<String> {

  private String currentUserName;

  @Override
  public Optional<String> getCurrentAuditor() {
    return Optional.ofNullable(currentUserName);
  }
}
