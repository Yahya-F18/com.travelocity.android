package com.expedia.bookings.sharedui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import tz2.InterfaceC74586r;

/* compiled from: SharedUIPermissionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIPermissionProvider;", "Ltz2/r;", "Lsz2/a;", "notificationPermissionRequester", "<init>", "(Lsz2/a;)V", "getNotificationPermissionRequester", "()Lsz2/a;", "Lsz2/a;", "getNotificationPermissionRequester$project_travelocityRelease", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SharedUIPermissionProvider implements InterfaceC74586r {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC71247a notificationPermissionRequester;

    public SharedUIPermissionProvider(@NotNull InterfaceC71247a notificationPermissionRequester) {
        Intrinsics.checkNotNullParameter(notificationPermissionRequester, "notificationPermissionRequester");
        this.notificationPermissionRequester = notificationPermissionRequester;
    }

    @NotNull
    public InterfaceC71247a getNotificationPermissionRequester() {
        return this.notificationPermissionRequester;
    }

    @NotNull
    public final InterfaceC71247a getNotificationPermissionRequester$project_travelocityRelease() {
        return this.notificationPermissionRequester;
    }
}
