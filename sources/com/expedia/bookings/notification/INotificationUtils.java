package com.expedia.bookings.notification;

import android.net.Uri;
import android.os.Bundle;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: INotificationUtils.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/notification/INotificationUtils;", "", "monitorNotificationPermission", "", "trackPushReceived", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "trackSFMCPushClick", "deeplink", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface INotificationUtils {
    void monitorNotificationPermission();

    void trackPushReceived(@NotNull RemoteMessage message);

    void trackSFMCPushClick(@NotNull Uri deeplink, @NotNull Bundle bundle);
}
