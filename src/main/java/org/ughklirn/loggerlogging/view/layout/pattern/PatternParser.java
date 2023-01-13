package org.ughklirn.loggerlogging.view.layout.pattern;

import java.util.ArrayList;
import java.util.List;

public class PatternParser {

  public static List<PatternConverter> parse(String pattern) {
    List<PatternConverter> converters = new ArrayList<>();

    if (pattern == null || pattern.isEmpty()) {
      return converters;
    }

    int i = 0;
    int len = pattern.length();
    StringBuilder literalBuf = new StringBuilder();

    while (i < len) {
      char c = pattern.charAt(i);

      if (c == '%') {
        // Check for end of string
        if (i + 1 >= len) {
          literalBuf.append('%');
          i++;
          continue;
        }

        // Check for escaped percent %%
        if (pattern.charAt(i + 1) == '%') {
          literalBuf.append('%');
          i += 2;
          continue;
        }

        // Flush any accumulated literal text
        if (literalBuf.length() > 0) {
          converters.add(new LiteralPatternConverter(literalBuf.toString()));
          literalBuf.setLength(0);
        }

        i++; // skip past '%'

        // Parse optional formatting modifiers: [-][minWidth][.maxWidth]
        boolean leftAlign = false;
        int minWidth = 0;
        int maxWidth = 0;

        if (i < len && pattern.charAt(i) == '-') {
          leftAlign = true;
          i++;
        }

        // Parse min width digits
        int minWidthStart = i;
        while (i < len && Character.isDigit(pattern.charAt(i))) {
          i++;
        }
        if (i > minWidthStart) {
          minWidth = Integer.parseInt(pattern.substring(minWidthStart, i));
        }

        // Parse .maxWidth
        if (i < len && pattern.charAt(i) == '.') {
          i++; // skip '.'
          int maxWidthStart = i;
          while (i < len && Character.isDigit(pattern.charAt(i))) {
            i++;
          }
          if (i > maxWidthStart) {
            maxWidth = Integer.parseInt(pattern.substring(maxWidthStart, i));
          }
        }

        boolean hasFormattingInfo = leftAlign || minWidth > 0 || maxWidth > 0;

        if (i >= len) {
          // Dangling % with only modifiers, treat as literal
          literalBuf.append('%');
          if (leftAlign)
            literalBuf.append('-');
          if (minWidth > 0)
            literalBuf.append(minWidth);
          if (maxWidth > 0)
            literalBuf.append('.').append(maxWidth);
          continue;
        }

        // Now parse the conversion character(s) or word
        char convChar = pattern.charAt(i);
        String option = null;
        PatternConverter converter = null;

        if (Character.isLetter(convChar)) {
          // Try to read a word (for multi-char names like "level", "logger",
          // etc.)
          int wordStart = i;
          while (i < len && Character.isLetter(pattern.charAt(i))) {
            i++;
          }
          String word = pattern.substring(wordStart, i);

          // Check for options in braces {option}
          if (i < len && pattern.charAt(i) == '{') {
            int braceStart = i + 1;
            int braceEnd = pattern.indexOf('}', braceStart);
            if (braceEnd != -1) {
              option = pattern.substring(braceStart, braceEnd);
              i = braceEnd + 1;
            }
          }

          converter = resolveConverter(word, option);

          if (converter == null) {
            // Unknown conversion, output as literal
            literalBuf.append('%');
            if (leftAlign)
              literalBuf.append('-');
            if (minWidth > 0)
              literalBuf.append(minWidth);
            if (maxWidth > 0)
              literalBuf.append('.').append(maxWidth);
            literalBuf.append(word);
            if (option != null) {
              literalBuf.append('{').append(option).append('}');
            }
            continue;
          }
        } else {
          // Non-letter after %, treat as literal
          literalBuf.append('%');
          literalBuf.append(convChar);
          i++;
          continue;
        }

        // Apply formatting wrapper if needed
        if (hasFormattingInfo) {
          FormattingInfo info =
              new FormattingInfo(leftAlign, minWidth, maxWidth);
          converter = new FormattingPatternConverter(converter, info);
        }

        converters.add(converter);

      } else {
        literalBuf.append(c);
        i++;
      }
    }

    // Flush remaining literal
    if (literalBuf.length() > 0) {
      converters.add(new LiteralPatternConverter(literalBuf.toString()));
    }

    return converters;
  }

  private static PatternConverter resolveConverter(String word, String option) {
    // First try single-character matches (when word is length 1)
    if (word.length() == 1) {
      switch (word.charAt(0)) {
      case 'd':
        return new DatePatternConverter(option);
      case 'p':
        return new LevelPatternConverter();
      case 'c':
        return new LoggerPatternConverter(option);
      case 'C':
        return new ClassPatternConverter();
      case 'm':
        return new MessagePatternConverter();
      case 'M':
        return new MethodPatternConverter();
      case 'n':
        return new LineSeparatorPatternConverter();
      case 't':
        return new ThreadPatternConverter();
      case 'T':
        return new ThreadIdPatternConverter();
      case 'L':
        return new LinePatternConverter();
      case 'l':
        return new LocationPatternConverter();
      case 'x':
        return new NdcPatternConverter();
      case 'X':
        return new MdcPatternConverter(option);
      default:
        return null;
      }
    }

    // Multi-character / word-form aliases
    String normalized = word.toLowerCase();
    switch (normalized) {
    case "date":
      return new DatePatternConverter(option);
    case "level":
      return new LevelPatternConverter();
    case "logger":
      return new LoggerPatternConverter(option);
    case "class":
      return new ClassPatternConverter();
    case "msg":
      return new MessagePatternConverter();
    case "message":
      return new MessagePatternConverter();
    case "method":
      return new MethodPatternConverter();
    case "thread":
      return new ThreadPatternConverter();
    case "tid":
      return new ThreadIdPatternConverter();
    case "line":
      return new LinePatternConverter();
    case "location":
      return new LocationPatternConverter();
    case "ndc":
      return new NdcPatternConverter();
    case "mdc":
      return new MdcPatternConverter(option);
    case "marker":
      return new MarkerPatternConverter();
    case "ex":
      return new ThrowablePatternConverter();
    case "throwable":
      return new ThrowablePatternConverter();
    case "rex":
      return new RootExceptionPatternConverter();
    case "rootexception":
      return new RootExceptionPatternConverter();
    default:
      return null;
    }
  }
}
