package tr.unvercanunlu.rate_limiter.service.impl;

import java.time.Instant;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import lombok.extern.slf4j.Slf4j;
import tr.unvercanunlu.rate_limiter.config.AppConfig;
import tr.unvercanunlu.rate_limiter.service.RateLimiter;

@Slf4j
public abstract class BaseRateLimiterImpl<T> implements RateLimiter<T> {

  private final ConcurrentMap<T, Queue<Instant>> userMap = new ConcurrentHashMap<>();

  @Override
  public boolean allowRequest(T userId) {
    Instant now = Instant.now();
    Instant start = now.minusSeconds(AppConfig.WINDOW_DURATION_SECOND);

    log.debug("Window is preparing for userID={} between start={} and end={}", userId, start, now);

    Queue<Instant> timestamps = userMap.computeIfAbsent(userId, key -> new ConcurrentLinkedQueue<>());

    // critical block per user for thread-safety
    synchronized (timestamps) {
      // remove old requests
      timestamps.removeIf(timestamp -> timestamp.isBefore(start) || timestamp.isAfter(now));

      timestamps.add(now);

      log.info("Window contains {} requests for userID={} between start={} and end={}", timestamps.size(), userId, start, now);

      return (timestamps.size() <= AppConfig.WINDOW_SIZE);
    }
  }

}
