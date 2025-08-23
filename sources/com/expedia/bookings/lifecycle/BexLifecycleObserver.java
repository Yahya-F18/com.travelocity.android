package com.expedia.bookings.lifecycle;

import android.content.Context;
import androidx.core.app.C3747q;
import androidx.view.C4151y;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.appstartup.AppInitializer;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0.NativeAppBackground;
import com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0.Notification;
import com.p063eg.clickstream.schema_v5.native_app_closed_v2_9_0.Event;
import com.p063eg.clickstream.schema_v5.native_app_closed_v2_9_0.Experience;
import com.p063eg.clickstream.schema_v5.native_app_closed_v2_9_0.Identifiers;
import com.p063eg.clickstream.schema_v5.native_app_closed_v2_9_0.NativeAppClosed;
import com.p063eg.clickstream.schema_v5.native_app_foreground_v2_9_0.NativeAppForeground;
import com.p063eg.clickstream.schema_v5.native_app_opened_v2_9_0.NativeAppOpened;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: BexLifecycleObserver.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/lifecycle/BexLifecycleObserver;", "Landroidx/lifecycle/h;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/appstartup/AppInitializer;", "appInitializer", "Lmr3/a;", "Lcom/expedia/analytics/legacy/LoggingProvider;", "logger", "Landroidx/core/app/q;", "notificationManager", "Ltz2/v;", "bexTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/appstartup/AppInitializer;Lmr3/a;Landroidx/core/app/q;Ltz2/v;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "isNativeDarkModeTrackingEGTnL", "()Z", "", "getAppThemeSettingText", "()Ljava/lang/String;", "Landroidx/lifecycle/x;", "owner", "", "onCreate", "(Landroidx/lifecycle/x;)V", "onStart", "onStop", "onDestroy", "Landroid/content/Context;", "Lcom/expedia/bookings/appstartup/AppInitializer;", "Lmr3/a;", "Landroidx/core/app/q;", "Ltz2/v;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "appOnCreateSent", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BexLifecycleObserver implements InterfaceC4096h {
    public static final int $stable = 8;

    @NotNull
    private final AppInitializer appInitializer;
    private boolean appOnCreateSent;

    @NotNull
    private final InterfaceC74590v bexTracking;

    @NotNull
    private final Context context;

    @NotNull
    private final InterfaceC53109a<LoggingProvider> logger;

    @NotNull
    private final C3747q notificationManager;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public BexLifecycleObserver(@NotNull Context context, @NotNull AppInitializer appInitializer, @NotNull InterfaceC53109a<LoggingProvider> logger, @NotNull C3747q notificationManager, @NotNull InterfaceC74590v bexTracking, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appInitializer, "appInitializer");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.context = context;
        this.appInitializer = appInitializer;
        this.logger = logger;
        this.notificationManager = notificationManager;
        this.bexTracking = bexTracking;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final String getAppThemeSettingText() {
        return UtilsExtensionsKt.isDarkModeOn(this.context) ? "Dark" : "Light";
    }

    private final boolean isNativeDarkModeTrackingEGTnL() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.UISPRIME_NATIVE_DARK_MODE_TRACKING, false, 2, null);
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // androidx.view.InterfaceC4096h
    public void onCreate(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appInitializer.initialize(C4151y.m18797a(owner));
    }

    @Override // androidx.view.InterfaceC4096h
    public void onDestroy(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        InterfaceC74590v.a.m234668b(this.bexTracking, new NativeAppClosed(new Event(null, null, null, null, null, null, null, 127, null), new Identifiers(null, 1, null), new Experience("Unknown", null, 2, null)), null, 2, null);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onPause(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onResume(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStart(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.appOnCreateSent) {
            this.appOnCreateSent = true;
            InterfaceC74590v.a.m234668b(this.bexTracking, new NativeAppOpened(new com.p063eg.clickstream.schema_v5.native_app_opened_v2_9_0.Event(null, null, null, null, null, null, null, 127, null), new com.p063eg.clickstream.schema_v5.native_app_opened_v2_9_0.Identifiers(null, 1, null), new com.p063eg.clickstream.schema_v5.native_app_opened_v2_9_0.Experience("Home", null, 2, null)), null, 2, null);
            if (isNativeDarkModeTrackingEGTnL()) {
                InterfaceC74590v.a.m234672f(this.bexTracking, "App.Account.Theme." + getAppThemeSettingText(), null, "outcome", null, 8, null);
            }
        }
        InterfaceC74590v.a.m234668b(this.bexTracking, new NativeAppForeground(new com.p063eg.clickstream.schema_v5.native_app_foreground_v2_9_0.Event(null, null, null, null, null, null, null, 127, null), new com.p063eg.clickstream.schema_v5.native_app_foreground_v2_9_0.Identifiers(null, 1, null), new com.p063eg.clickstream.schema_v5.native_app_foreground_v2_9_0.Experience("Unknown", null, 2, null)), null, 2, null);
        this.logger.get().log("APP CAME INTO FOREGROUND");
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStop(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        InterfaceC74590v.a.m234668b(this.bexTracking, new NativeAppBackground(new com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0.Event(null, null, null, null, null, null, null, 127, null), new com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0.Identifiers(null, 1, null), new com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0.Experience("Unknown", null, 2, null), new Notification(Boolean.valueOf(this.notificationManager.m16421a()))), null, 2, null);
        this.logger.get().log("APP WENT TO BACKGROUND");
    }
}
