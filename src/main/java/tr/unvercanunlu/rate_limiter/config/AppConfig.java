package tr.unvercanunlu.rate_limiter.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AppConfig {

  public static final int WINDOW_SIZE = 10;
  public static final int WINDOW_DURATION_SECOND = 10;

}
