package com.expedia.bookings.androidcommon.utils;

import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.app.AppState;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import ws3.AbstractC80849q;

/* compiled from: AppStateManager.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rR\u001f\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AppStateManager;", "Lcom/expedia/bookings/androidcommon/app/ObserveAppState;", "Landroidx/lifecycle/h;", "<init>", "()V", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/app/AppState;", "invoke", "()Lws3/q;", "Landroidx/lifecycle/x;", "owner", "", "onResume", "(Landroidx/lifecycle/x;)V", "onStart", "onPause", "onStop", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "appState", "Lvt3/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppStateManager implements ObserveAppState, InterfaceC4096h {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<AppState> appState;

    public AppStateManager() {
        C78331a<AppState> c78331aM246047d = C78331a.m246047d(AppState.STOPPED);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.appState = c78331aM246047d;
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onCreate(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onCreate(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onDestroy(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onPause(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appState.onNext(AppState.PAUSED);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onResume(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appState.onNext(AppState.RESUMED);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStart(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appState.onNext(AppState.STARTED);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStop(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appState.onNext(AppState.STOPPED);
    }

    @Override // com.expedia.bookings.androidcommon.app.ObserveAppState, kotlin.jvm.functions.Function0
    @NotNull
    public AbstractC80849q<AppState> invoke() {
        AbstractC80849q<AppState> abstractC80849qDistinctUntilChanged = this.appState.distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        return abstractC80849qDistinctUntilChanged;
    }
}
