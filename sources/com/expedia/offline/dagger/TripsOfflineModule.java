package com.expedia.offline.dagger;

import android.os.PowerManager;
import com.expedia.offline.BackgroundRefreshErrorHandler;
import com.expedia.offline.TripsOfflineDataFetchHandler;
import com.expedia.offline.sdui.TripsOfflineDataFetchHandlerImpl;
import com.expedia.offline.template.OfflineTripsTemplateManager;
import com.expedia.offline.template.OfflineTripsTemplateManagerImpl;
import com.expedia.offline.util.DeviceStateProvider;
import com.expedia.offline.util.DeviceStateProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: TripsOfflineModule.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/offline/dagger/TripsOfflineModule;", "", "<init>", "()V", "Lcom/expedia/offline/sdui/TripsOfflineDataFetchHandlerImpl;", "impl", "Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "provideSDUIDataFetchHandler", "(Lcom/expedia/offline/sdui/TripsOfflineDataFetchHandlerImpl;)Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "Lcom/expedia/offline/template/OfflineTripsTemplateManagerImpl;", "Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "provideOfflineTripsTemplateManager", "(Lcom/expedia/offline/template/OfflineTripsTemplateManagerImpl;)Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "Landroid/os/PowerManager;", "powerManager", "Lcom/expedia/offline/util/DeviceStateProvider;", "provideDeviceStateProvider", "(Landroid/os/PowerManager;)Lcom/expedia/offline/util/DeviceStateProvider;", "Lxv3/k0;", "coroutineDispatcher", "Lcom/expedia/offline/BackgroundRefreshErrorHandler;", "exceptionHandler", "Lxv3/o0;", "provideOfflineAppBackgroundRefreshScope", "(Lxv3/k0;Lcom/expedia/offline/BackgroundRefreshErrorHandler;)Lxv3/o0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsOfflineModule {
    public static final int $stable = 0;

    @NotNull
    public final DeviceStateProvider provideDeviceStateProvider(@NotNull PowerManager powerManager) {
        Intrinsics.checkNotNullParameter(powerManager, "powerManager");
        return new DeviceStateProviderImpl(powerManager);
    }

    @NotNull
    public final InterfaceC84103o0 provideOfflineAppBackgroundRefreshScope(@NotNull AbstractC84087k0 coroutineDispatcher, @NotNull BackgroundRefreshErrorHandler exceptionHandler) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        return C84107p0.m264714a(C84137w2.m264752b(null, 1, null).plus(coroutineDispatcher).plus(exceptionHandler));
    }

    @NotNull
    public final OfflineTripsTemplateManager provideOfflineTripsTemplateManager(@NotNull OfflineTripsTemplateManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsOfflineDataFetchHandler provideSDUIDataFetchHandler(@NotNull TripsOfflineDataFetchHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
