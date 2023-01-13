package org.ughklirn.loggerlogging.util;

import java.time.Instant;

public final class SystemClock implements Clock {

  public static final SystemClock INSTANCE = new SystemClock();

  public SystemClock() {
    // public constructor for flexibility
  }

  @Override
  public long currentTimeMillis() {
    return System.currentTimeMillis();
  }

  @Override
  public Instant now() {
    return Instant.now();
  }
}
