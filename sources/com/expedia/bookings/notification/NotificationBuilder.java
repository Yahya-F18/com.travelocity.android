package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.utils.Log;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NotificationBuilder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationBuilder;", "", "<init>", "()V", "getInstanceFromJsonString", "Lcom/expedia/bookings/notification/Notification;", TypeaheadConstants.RESPONSE_FORMAT, "", "build", "notificationId", "uniqueId", "triggerTimeMillis", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationBuilder {
    public static final int $stable = 0;

    @NotNull
    public static final NotificationBuilder INSTANCE = new NotificationBuilder();

    private NotificationBuilder() {
    }

    @NotNull
    public final Notification build(@NotNull String notificationId, @NotNull String uniqueId, long triggerTimeMillis) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return new Notification(notificationId, uniqueId, triggerTimeMillis);
    }

    public final Notification getInstanceFromJsonString(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Notification notification = new Notification();
            notification.fromJson(new JSONObject(json));
            return notification;
        } catch (JSONException e14) {
            Log.m40558e("Unable to parse notification.", e14);
            return null;
        }
    }
}
