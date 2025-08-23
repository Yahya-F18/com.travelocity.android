package com.expedia.bookings.dagger;

import com.expedia.communications.util.PushNotificationsEnableChecker;
import com.expedia.communications.util.PushNotificationsEnableCheckerImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationPushModule.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NotificationPushModule;", "", "<init>", "()V", "providePushNotificationsEnableChecker", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "push", "Lcom/expedia/communications/util/PushNotificationsEnableCheckerImpl;", "providePushNotificationsEnableChecker$project_travelocityRelease", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class NotificationPushModule {
    public static final int $stable = 0;

    @NotNull
    public abstract PushNotificationsEnableChecker providePushNotificationsEnableChecker$project_travelocityRelease(@NotNull PushNotificationsEnableCheckerImpl push);
}
