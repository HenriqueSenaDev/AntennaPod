package de.danoeh.antennapod.net.discovery;

import io.reactivex.rxjava3.core.Single;
import java.util.List;

public interface PodcastSearcher {
    Single<List<PodcastSearchResult>> search(String query);

    default Single<String> lookupUrl(String resultUrl) {
        return Single.just(resultUrl);
    }

    default boolean urlNeedsLookup(String resultUrl) {
        return false;
    }

    String getName();
}
