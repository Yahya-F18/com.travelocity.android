package com.expedia.bookings.tnl;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnlSDKInitializationStateHolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "", "<init>", "()V", "Lcom/expedia/bookings/tnl/InitializedState;", "stateSignal", "", "updateState", "(Lcom/expedia/bookings/tnl/InitializedState;)V", "Law3/e0;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationData;", "_state", "Law3/e0;", "Law3/s0;", "state", "Law3/s0;", "getState", "()Law3/s0;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TnlSDKInitializationStateHolder {

    @NotNull
    private static final TnlSDKInitializationData defaultSDKInitData;

    @NotNull
    private final InterfaceC5597e0<TnlSDKInitializationData> _state;

    @NotNull
    private final InterfaceC5625s0<TnlSDKInitializationData> state;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TnlSDKInitializationStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder$Companion;", "", "<init>", "()V", "defaultSDKInitData", "Lcom/expedia/bookings/tnl/TnlSDKInitializationData;", "getDefaultSDKInitData", "()Lcom/expedia/bookings/tnl/TnlSDKInitializationData;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TnlSDKInitializationData getDefaultSDKInitData() {
            return TnlSDKInitializationStateHolder.defaultSDKInitData;
        }

        private Companion() {
        }
    }

    static {
        InitializedState initializedState = InitializedState.LOADING;
        defaultSDKInitData = new TnlSDKInitializationData(initializedState, initializedState);
    }

    public TnlSDKInitializationStateHolder() {
        InterfaceC5597e0<TnlSDKInitializationData> interfaceC5597e0M25784a = C5629u0.m25784a(defaultSDKInitData);
        this._state = interfaceC5597e0M25784a;
        this.state = interfaceC5597e0M25784a;
    }

    @NotNull
    public final InterfaceC5625s0<TnlSDKInitializationData> getState() {
        return this.state;
    }

    public final void updateState(@NotNull InitializedState stateSignal) {
        Intrinsics.checkNotNullParameter(stateSignal, "stateSignal");
        synchronized (this) {
            try {
                TnlSDKInitializationData value = this.state.getValue();
                if (TnlSDKInitializationStateHolderKt.shouldUpdateCacheStatus(stateSignal) && value.getCacheStatus() != stateSignal) {
                    value = TnlSDKInitializationData.copy$default(value, stateSignal, null, 2, null);
                }
                if (TnlSDKInitializationStateHolderKt.shouldUpdateNetworkStatus(stateSignal) && value.getNetworkStatus() != stateSignal) {
                    value = TnlSDKInitializationData.copy$default(value, null, stateSignal, 1, null);
                }
                if (!Intrinsics.m123810e(value, this.state.getValue())) {
                    this._state.setValue(value);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
