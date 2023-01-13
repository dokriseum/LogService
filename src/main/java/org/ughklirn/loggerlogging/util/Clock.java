package org.ughklirn.loggerlogging.util;

import java.time.Instant;

public interface Clock {

  long currentTimeMillis();

  Instant now();
}
