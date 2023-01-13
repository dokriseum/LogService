package org.ughklirn.loggerlogging.util;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class CachedClock implements Clock {

  private static final long DEFAULT_UPDATE_INTERVAL_MILLIS = 1L;

  private static volatile CachedClock instance;

  private final AtomicLong cachedMillis;
  private final AtomicReference<Instant> cachedInstant;
  private final Thread updaterThread;

  public static CachedClock instance() {
    return instance(DEFAULT_UPDATE_INTERVAL_MILLIS);
  }

  public static CachedClock instance(final long updateIntervalMillis) {
    if (instance == null) {
      synchronized (CachedClock.class) {
        if (instance == null) {
          instance = new CachedClock(updateIntervalMillis);
        }
      }
    }
    return instance;
  }

  private CachedClock(final long updateIntervalMillis) {
    this.cachedMillis = new AtomicLong(System.currentTimeMillis());
    this.cachedInstant = new AtomicReference<>(Instant.now());

    this.updaterThread = new Thread(new TimeUpdater(updateIntervalMillis),
                                    "LoggerLogging-CachedClock");
    this.updaterThread.setDaemon(true);
    this.updaterThread.start();
  }

  @Override
  public long currentTimeMillis() {
    return cachedMillis.get();
  }

  @Override
  public Instant now() {
    return cachedInstant.get();
  }

  private final class TimeUpdater implements Runnable {

    private final long intervalMillis;

    TimeUpdater(final long intervalMillis) {
      this.intervalMillis = Math.max(1L, intervalMillis);
    }

    @Override
    public void run() {
      while (!Thread.currentThread().isInterrupted()) {
        cachedMillis.set(System.currentTimeMillis());
        cachedInstant.set(Instant.now());
        try {
          Thread.sleep(intervalMillis);
        } catch (final InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }
  }
}
