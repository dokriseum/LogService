package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class FormattingPatternConverter implements PatternConverter {

  private final PatternConverter delegate;
  private final FormattingInfo formattingInfo;

  public FormattingPatternConverter(PatternConverter delegate,
                                    FormattingInfo formattingInfo) {
    this.delegate = delegate;
    this.formattingInfo = formattingInfo;
  }

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    formattingInfo.format(delegate, event, buffer);
  }

  @Override
  public String getName() {
    return delegate.getName();
  }
}
