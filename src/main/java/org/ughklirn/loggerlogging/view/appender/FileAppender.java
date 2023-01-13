package org.ughklirn.loggerlogging.view.appender;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.AppenderBase;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.Layout;
import org.ughklirn.loggerlogging.view.layout.PatternLayout;

public class FileAppender extends AppenderBase implements Closeable {

  private final Path file;
  private final boolean append;
  private final boolean immediateFlush;

  private final Object outputLock = new Object();

  private volatile OutputStream outputStream;

  public FileAppender(String name, Path file) {
    this(name, file, new PatternLayout(), null, true, true, true);
  }

  public FileAppender(String name, Path file, Layout layout, Filter filter,
                      boolean ignoreExceptions, boolean append,
                      boolean immediateFlush) {
    super(name, layout, filter, ignoreExceptions);
    this.file = Objects.requireNonNull(file, "file");
    this.append = append;
    this.immediateFlush = immediateFlush;
  }

  public Path getFile() { return file; }

  @Override
  public void start() {
    synchronized (outputLock) {
      try {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) {
          Files.createDirectories(parent);
        }

        if (append) {
          outputStream = new BufferedOutputStream(Files.newOutputStream(
              file, StandardOpenOption.CREATE, StandardOpenOption.WRITE,
              StandardOpenOption.APPEND));
        } else {
          outputStream = new BufferedOutputStream(Files.newOutputStream(
              file, StandardOpenOption.CREATE, StandardOpenOption.WRITE,
              StandardOpenOption.TRUNCATE_EXISTING));
        }

        Layout layout = getLayout();
        if (layout != null && layout.getHeader() != null) {
          outputStream.write(layout.getHeader());
        }
      } catch (IOException e) {
        throw new IllegalStateException("Could not open log file: " + file, e);
      }
    }
    super.start();
  }

  @Override
  protected void doAppend(LogEvent event) {
    byte[] data;
    Layout layout = getLayout();
    if (layout != null) {
      data = layout.toByteArray(event);
    } else {
      String line = event.getMessage() != null
                        ? event.getMessage().getFormattedMessage()
                        : "";
      data = (line + System.lineSeparator())
                 .getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    synchronized (outputLock) {
      OutputStream out = outputStream;
      if (out == null) {
        return;
      }

      try {
        out.write(data);
        if (immediateFlush) {
          out.flush();
        }
      } catch (IOException e) {
        getErrorHandler().error("Could not write event to file " + file, event,
                                e);
      }
    }
  }

  @Override
  public void stop() {
    synchronized (outputLock) {
      OutputStream out = outputStream;
      if (out != null) {
        try {
          Layout layout = getLayout();
          if (layout != null && layout.getFooter() != null) {
            out.write(layout.getFooter());
          }
          out.flush();
        } catch (IOException e) {
          getErrorHandler().error("Could not flush/close log file " + file, e);
        } finally {
          try {
            out.close();
          } catch (IOException e) {
            getErrorHandler().error("Could not close log file " + file, e);
          }
          outputStream = null;
        }
      }
    }
    super.stop();
  }

  @Override
  public void close() {
    stop();
  }
}
