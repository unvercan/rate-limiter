package tr.unvercanunlu.rate_limiter.service;

public interface RateLimiter<T> {

  boolean allowRequest(T userId);

}
