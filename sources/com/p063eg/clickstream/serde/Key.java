package com.p063eg.clickstream.serde;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/serde/Key;", "", "()V", CookieManagementEvent.KEY_EVENT, "", "EVENTS", "EVENT_DATA", "EVENT_NAME", "EVENT_VERSION", "METADATA", "PACKER_VERSION", "eg-clickstream-event-experience-api-serde"}, m122961k = 1, m122962mv = {1, 7, 1}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class Key {

    @NotNull
    public static final String EVENT = "event";

    @NotNull
    public static final String EVENTS = "events";

    @NotNull
    public static final String EVENT_DATA = "event_data";

    @NotNull
    public static final String EVENT_NAME = "event_name";

    @NotNull
    public static final String EVENT_VERSION = "event_version";

    @NotNull
    public static final Key INSTANCE = new Key();

    @NotNull
    public static final String METADATA = "metadata";

    @NotNull
    public static final String PACKER_VERSION = "packer_version";

    private Key() {
    }
}
