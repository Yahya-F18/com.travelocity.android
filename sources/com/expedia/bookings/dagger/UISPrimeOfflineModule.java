package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UISPrimeServiceImpl;
import com.expedia.analytics.uisprime.UISPrimeEventStorage;
import com.expedia.analytics.uisprime.UISPrimeEventStorageImpl;
import com.expedia.analytics.uisprime.UISPrimeStreamProvider;
import com.expedia.analytics.uisprime.UISPrimeWorkScheduler;
import com.expedia.bookings.utils.network.NetworkConnectionManager;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;
import xv3.C84060e1;

/* compiled from: UISPrimeOfflineModule.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\r2\b\b\u0001\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/UISPrimeOfflineModule;", "", "<init>", "()V", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "api", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "uisPrimeEventStorageLogger", "Lcom/expedia/bookings/utils/network/NetworkConnectionManager;", "networkConnectionManager", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "provideUISPrimeLogger", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;Lcom/expedia/bookings/utils/network/NetworkConnectionManager;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;", "streamProvider", "Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;", "workScheduler", "provideUISPrimeEventStorage", "(Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;)Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "Landroidx/work/h0;", "workManager", "provideWorkScheduler", "(Landroidx/work/h0;)Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;", "Landroid/content/Context;", "context", "provideUISPrimeStreamProvider", "(Landroid/content/Context;)Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UISPrimeOfflineModule {
    public static final int $stable = 0;

    @NotNull
    public final UISPrimeEventStorage provideUISPrimeEventStorage(@NotNull UISPrimeStreamProvider streamProvider, @NotNull UISPrimeWorkScheduler workScheduler) {
        Intrinsics.checkNotNullParameter(streamProvider, "streamProvider");
        Intrinsics.checkNotNullParameter(workScheduler, "workScheduler");
        return new UISPrimeEventStorageImpl(streamProvider, new C19427e(), C84060e1.m264495b(), workScheduler);
    }

    @NotNull
    public final UISPrimeService provideUISPrimeLogger(@NotNull UISPrimeAPI api, @NotNull UISPrimeEventStorage uisPrimeEventStorageLogger, @NotNull NetworkConnectionManager networkConnectionManager) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(uisPrimeEventStorageLogger, "uisPrimeEventStorageLogger");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new UISPrimeServiceImpl(api, "android.com.travelocity.android", abstractC80857yM245982b, abstractC80857yM239500d, uisPrimeEventStorageLogger, networkConnectionManager);
    }

    @NotNull
    public final UISPrimeStreamProvider provideUISPrimeStreamProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UISPrimeStreamProvider(context);
    }

    @NotNull
    public final UISPrimeWorkScheduler provideWorkScheduler(@NotNull AbstractC4905h0 workManager) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        return new UISPrimeWorkScheduler(workManager);
    }
}
