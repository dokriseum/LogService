package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class FormattingInfo {

  private final boolean leftAlign;
  private final int minWidth;
  private final int maxWidth;

  public FormattingInfo(boolean leftAlign, int minWidth, int maxWidth) {
    this.leftAlign = leftAlign;
    this.minWidth = minWidth;
    this.maxWidth = maxWidth;
  }

  public boolean isLeftAlign() { return leftAlign; }

  public int getMinWidth() { return minWidth; }

  public int getMaxWidth() { return maxWidth; }

  public void format(PatternConverter converter, LogEvent event,
                     StringBuilder buffer) {
    StringBuilder tmp = new StringBuilder();
    converter.format(event, tmp);
    String str = tmp.toString();

    if (maxWidth > 0 && str.length() > maxWidth) {
      str = str.substring(str.length() - maxWidth);
    }

    if (str.length() < minWidth) {
      if (leftAlign) {
        buffer.append(str);
        for (int i = str.length(); i < minWidth; i++) {
          buffer.append(' ');
        }
      } else {
        for (int i = str.length(); i < minWidth; i++) {
          buffer.append(' ');
        }
        buffer.append(str);
      }
    } else {
      buffer.append(str);
    }
  }
}
