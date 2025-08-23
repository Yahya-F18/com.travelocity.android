package com.expedia.bookings.androidcommon.dagger;

import android.app.DownloadManager;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.net.ConnectivityManager;
import android.os.PowerManager;
import android.view.accessibility.AccessibilityManager;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.utils.AppStateManager;
import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import com.expedia.bookings.androidcommon.utils.SystemClipboardManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.network.NetworkConnectionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemServicesModule.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/SystemServicesModule;", "", "<init>", "()V", "provideNetworkConnectivity", "Landroid/net/ConnectivityManager;", "context", "Landroid/content/Context;", "providePermissionSource", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "impl", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;", "provideObserveAppState", "Lcom/expedia/bookings/androidcommon/app/ObserveAppState;", "appStateManager", "Lcom/expedia/bookings/androidcommon/utils/AppStateManager;", "provideClipboardManager", "Lcom/expedia/bookings/androidcommon/utils/ClipboardManager;", "provideAccessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "provideDownloadManager", "Landroid/app/DownloadManager;", "provideShortcutManager", "Landroid/content/pm/ShortcutManager;", "provideNetworkConnectionManager", "Lcom/expedia/bookings/utils/network/NetworkConnectionManager;", "connectivityManager", "providePowerManager", "Landroid/os/PowerManager;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SystemServicesModule {
    public static final int $stable = 0;

    @NotNull
    public static final SystemServicesModule INSTANCE = new SystemServicesModule();

    private SystemServicesModule() {
    }

    @NotNull
    public final AccessibilityManager provideAccessibilityManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return (AccessibilityManager) systemService;
    }

    @NotNull
    public final ClipboardManager provideClipboardManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        return new SystemClipboardManager((android.content.ClipboardManager) systemService);
    }

    @NotNull
    public final DownloadManager provideDownloadManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("download");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        return (DownloadManager) systemService;
    }

    @NotNull
    public final NetworkConnectionManager provideNetworkConnectionManager(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        return new NetworkConnectionManager(connectivityManager);
    }

    @NotNull
    public final ConnectivityManager provideNetworkConnectivity(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    @NotNull
    public final ObserveAppState provideObserveAppState(@NotNull AppStateManager appStateManager) {
        Intrinsics.checkNotNullParameter(appStateManager, "appStateManager");
        return appStateManager;
    }

    @NotNull
    public final PermissionsCheckSource providePermissionSource(@NotNull PermissionsCheckProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PowerManager providePowerManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return (PowerManager) systemService;
    }

    @NotNull
    public final ShortcutManager provideShortcutManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) ShortcutManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        return (ShortcutManager) systemService;
    }
}
