package com.expedia.bookings.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.app.C3731a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: PermissionsUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\n\u0010\u0007\u001a\u00020\b*\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\bH\u0002J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/PermissionsUtils;", "", "<init>", "()V", "requestPostNotificationsPermission", "", "Landroid/app/Activity;", "havePermissionToPostNotifications", "", "Landroid/content/Context;", "requestLocationPermission", "activity", "havePermissionToAccessLocation", "context", "versionReturn", "requestCalendarPermission", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PermissionsUtils {
    public static final int $stable = 0;

    @NotNull
    public static final PermissionsUtils INSTANCE = new PermissionsUtils();

    private PermissionsUtils() {
    }

    private final boolean versionReturn() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public final boolean havePermissionToAccessLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C0149a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || C0149a.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean havePermissionToPostNotifications(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return !versionReturn() || C0149a.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final void requestCalendarPermission(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C3731a.m16208f(activity, new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}, Constants.PERMISSION_REQUEST_CALENDAR);
    }

    public final void requestLocationPermission(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C3731a.m16208f(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 7);
    }

    public final void requestPostNotificationsPermission(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (versionReturn()) {
            C3731a.m16208f(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 308);
        }
    }
}
