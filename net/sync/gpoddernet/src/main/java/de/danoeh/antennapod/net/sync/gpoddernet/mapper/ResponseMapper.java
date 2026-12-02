package de.danoeh.antennapod.net.sync.gpoddernet.mapper;

import androidx.annotation.NonNull;

import de.danoeh.antennapod.net.sync.serviceinterface.EpisodeAction;
import de.danoeh.antennapod.net.sync.serviceinterface.EpisodeActionChanges;
import de.danoeh.antennapod.net.sync.serviceinterface.SubscriptionChanges;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ResponseMapper {

    public static SubscriptionChanges readSubscriptionChangesFromJsonObject(@NonNull JSONObject object)
            throws JSONException {

        // gpodder escapes colons unnecessarily
        List<String> added = readSubscriptionUrls(object.getJSONArray("add"));

        // gpodder escapes colons unnecessarily
        List<String> removed = readSubscriptionUrls(object.getJSONArray("remove"));

        long timestamp = object.getLong("timestamp");
        return new SubscriptionChanges(added, removed, timestamp);
    }

    private static List<String> readSubscriptionUrls(JSONArray array) throws JSONException {
        List<String> urls = new LinkedList<>();
        for (int i = 0; i < array.length(); i++) {
            urls.add(array.getString(i).replace("%3A", ":"));
        }
        return urls;
    }

    public static EpisodeActionChanges readEpisodeActionsFromJsonObject(@NonNull JSONObject object)
            throws JSONException {

        List<EpisodeAction> episodeActions = new ArrayList<>();

        long timestamp = object.getLong("timestamp");
        JSONArray jsonActions = object.getJSONArray("actions");
        for (int i = 0; i < jsonActions.length(); i++) {
            JSONObject jsonAction = jsonActions.getJSONObject(i);
            EpisodeAction episodeAction = EpisodeAction.readFromJsonObject(jsonAction);
            if (episodeAction != null) {
                episodeActions.add(episodeAction);
            }
        }
        return new EpisodeActionChanges(episodeActions, timestamp);
    }
}
