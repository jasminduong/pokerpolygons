package cs3500.pokerpolygons;

import java.io.IOException;

/**
 * Represents a FailingAppendable that throws an IOException.
 */
public class FailingAppendable implements Appendable {
  @Override
  public Appendable append(CharSequence csq) throws IOException {
    throw new IOException("Failing appendable IOException!");
  }

  @Override
  public Appendable append(CharSequence csq, int start, int end) throws IOException {
    throw new IOException("Failing appendable IOException!");
  }

  @Override
  public Appendable append(char c) throws IOException {
    throw new IOException("Failing appendable IOException!");
  }
}
