package de.danoeh.antennapod.net.discovery;

import androidx.annotation.Nullable;
import org.json.JSONObject;

public class PodcastSearchResult {

    /**
     * The name of the podcast
     */
    public final String title;

    /**
     * URL of the podcast image
     */
    @Nullable
    public final String imageUrl;
    /**
     * URL of the podcast feed
     */
    @Nullable
    public final String feedUrl;

    /**
     * artistName of the podcast feed
     */
    @Nullable
    public final String author;


    public PodcastSearchResult(String title, @Nullable String imageUrl, @Nullable String feedUrl, @Nullable String author) {
        this.title = title;
        this.imageUrl = imageUrl;
        this.feedUrl = feedUrl;
        this.author = author;
    }

    static PodcastSearchResult fromJson(JSONObject json, String titleKey, String imageKey,
                                        String feedKey, String authorKey) {
        return new PodcastSearchResult(json.optString(titleKey, "Unknown"), json.optString(imageKey, ""),
                json.optString(feedKey, ""), json.optString(authorKey, "Unknown"));
    }

    public static PodcastSearchResult dummy() {
        return new PodcastSearchResult("", "", "", "");
    }
}
