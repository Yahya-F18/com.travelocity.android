package com.expedia.appstatus;

import androidx.work.AbstractC4905h0;
import androidx.work.C4903g0;
import com.expedia.bookings.androidcommon.app.AppState;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: AppStatusProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/appstatus/AppStatusProviderImpl;", "Lcom/expedia/appstatus/AppStatusProvider;", "Landroidx/work/h0;", "workManager", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "networkUtil", "Lcom/expedia/bookings/androidcommon/app/ObserveAppState;", "observeAppState", "<init>", "(Landroidx/work/h0;Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;Lcom/expedia/bookings/androidcommon/app/ObserveAppState;)V", "", "isAppInBackground", "()Z", "isOffline", "Landroidx/work/h0;", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AppStatusProviderImpl implements AppStatusProvider {
    public static final int $stable = 8;
    private boolean isAppInBackground;

    @NotNull
    private final NetworkUtil networkUtil;

    @NotNull
    private final AbstractC4905h0 workManager;

    public AppStatusProviderImpl(@NotNull AbstractC4905h0 workManager, @NotNull NetworkUtil networkUtil, @NotNull ObserveAppState observeAppState) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(observeAppState, "observeAppState");
        this.workManager = workManager;
        this.networkUtil = networkUtil;
        this.isAppInBackground = true;
        observeAppState.invoke().subscribe(new InterfaceC88517g() { // from class: com.expedia.appstatus.AppStatusProviderImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(AppState appState) {
                Intrinsics.checkNotNullParameter(appState, "appState");
                if (appState == AppState.STARTED || appState == AppState.RESUMED || appState == AppState.CREATED) {
                    AppStatusProviderImpl.this.isAppInBackground = false;
                }
                if (appState == AppState.STOPPED) {
                    AppStatusProviderImpl.this.isAppInBackground = true;
                }
            }
        });
    }

    @Override // com.expedia.appstatus.AppStatusProvider
    public boolean isAppInBackground() throws ExecutionException, InterruptedException {
        if (!this.isAppInBackground) {
            return false;
        }
        List<C4903g0> list = this.workManager.mo23418l("TRIPS_OFFLINE_DATA_FETCH_WORK").get();
        Intrinsics.checkNotNullExpressionValue(list, "get(...)");
        List<C4903g0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((C4903g0) it.next()).getState() == C4903g0.c.RUNNING) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.appstatus.AppStatusProvider
    public boolean isOffline() {
        return !this.networkUtil.isOnline();
    }
}
