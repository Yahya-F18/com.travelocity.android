package com.p063eg.clickstream;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.schema_v4.Event;
import com.p063eg.clickstream.schema_v4.android_application.PageProductLine;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamTracker.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'¨\u0006\r"}, m122960d2 = {"Lcom/eg/clickstream/Tracker;", "", "track", "", "event", "Lcom/eg/clickstream/Event;", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", "Lcom/eg/clickstream/schema_v4/Event;", "pageProductLine", "Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;", "Lcom/eg/clickstream/schema_v5/Event;", "Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface Tracker {

    /* compiled from: ClickstreamTracker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void track$default(Tracker tracker, Event event, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            tracker.track(event, str);
        }

        public static /* synthetic */ void track$default(Tracker tracker, Event event, PageProductLine pageProductLine, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            tracker.track(event, pageProductLine, str);
        }

        public static /* synthetic */ void track$default(Tracker tracker, com.p063eg.clickstream.schema_v5.Event event, com.p063eg.clickstream.schema_v5.android_application.PageProductLine pageProductLine, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            tracker.track(event, pageProductLine, str);
        }
    }

    void track(@NotNull Event event, String serverPayload);

    @Deprecated
    void track(@NotNull Event event, PageProductLine pageProductLine, String serverPayload);

    @Deprecated
    void track(@NotNull com.p063eg.clickstream.schema_v5.Event event, com.p063eg.clickstream.schema_v5.android_application.PageProductLine pageProductLine, String serverPayload);
}
