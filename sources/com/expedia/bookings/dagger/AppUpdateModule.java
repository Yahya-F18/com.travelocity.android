package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.appupdate.AppUpdater;
import com.expedia.bookings.appupdate.AppUpdaterImpl;
import com.google.android.play.core.appupdate.C19120c;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpdateModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/AppUpdateModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/android/play/core/appupdate/b;", "provideAppUpdateManager", "(Landroid/content/Context;)Lcom/google/android/play/core/appupdate/b;", "Lcom/expedia/bookings/appupdate/AppUpdaterImpl;", "impl", "Lcom/expedia/bookings/appupdate/AppUpdater;", "provideAppUpdater", "(Lcom/expedia/bookings/appupdate/AppUpdaterImpl;)Lcom/expedia/bookings/appupdate/AppUpdater;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppUpdateModule {
    public static final int $stable = 0;

    @NotNull
    public final InterfaceC19118b provideAppUpdateManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC19118b interfaceC19118bM52128a = C19120c.m52128a(context);
        Intrinsics.checkNotNullExpressionValue(interfaceC19118bM52128a, "create(...)");
        return interfaceC19118bM52128a;
    }

    @NotNull
    public final AppUpdater provideAppUpdater(@NotNull AppUpdaterImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
