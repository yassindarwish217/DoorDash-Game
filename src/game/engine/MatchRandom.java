package game.engine;

import java.util.Collections;
import java.util.List;
import java.util.random.RandomGenerator;

/** Copyable SplitMix64 stream. RandomGenerator supplies unbiased bounded draws. */
final class MatchRandom implements RandomGenerator {
    private long state;

    MatchRandom(long seed) { state = seed; }
    MatchRandom copy() { return new MatchRandom(state); }
    long state() { return state; }

    @Override public long nextLong() {
        long z = (state += 0x9e3779b97f4a7c15L);
        z = (z ^ (z >>> 30)) * 0xbf58476d1ce4e5b9L;
        z = (z ^ (z >>> 27)) * 0x94d049bb133111ebL;
        return z ^ (z >>> 31);
    }

    void shuffle(List<?> items) {
        for (int i = items.size(); i > 1; i--) Collections.swap(items, i - 1, nextInt(i));
    }
}
