package de.danoeh.antennapod.storage.importexport;

import android.content.Context;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;

final class HtmlExportTemplates {
    private HtmlExportTemplates() {
    }

    static String read(Context context, String assetName) throws IOException {
        try (InputStream stream = context.getAssets().open(assetName)) {
            return IOUtils.toString(stream, "UTF-8");
        }
    }

    static String[] documentParts(Context context, String title) throws IOException {
        return read(context, "html-export-template.html")
                .replaceAll("\\{TITLE\\}", title)
                .split("\\{FEEDS\\}");
    }
}
