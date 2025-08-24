package cs3500.pokerpolygons;

import java.io.IOException;
import java.nio.CharBuffer;

/**
 * Represents a FailingRedable class that throws an IOException.
 */
public class FailingReadable implements Readable {
  @Override
  public int read(CharBuffer cb) throws IOException {
    throw new IOException("Failing Readable IOException!");
  }
}
