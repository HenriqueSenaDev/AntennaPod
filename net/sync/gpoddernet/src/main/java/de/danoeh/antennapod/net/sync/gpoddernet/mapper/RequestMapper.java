package de.danoeh.antennapod.net.sync.gpoddernet.mapper;

import androidx.annotation.Nullable;
import de.danoeh.antennapod.net.sync.serviceinterface.EpisodeAction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public final class RequestMapper {
    private RequestMapper() {
    }

    public static JSONObject writeSubscriptionChanges(List<String> added, List<String> removed) throws JSONException {
        JSONObject object = new JSONObject();
        object.put("add", new JSONArray(added));
        object.put("remove", new JSONArray(removed));
        return object;
    }

    public static JSONArray writeEpisodeActions(List<EpisodeAction> actions, int from, int to,
                                               @Nullable String deviceId) throws JSONException {
        JSONArray list = new JSONArray();
        for (int i = from; i < to; i++) {
            JSONObject object = actions.get(i).writeToJsonObject();
            if (object != null) {
                if (deviceId != null) {
                    object.put("device", deviceId);
                }
                list.put(object);
            }
        }
        return list;
    }
}
