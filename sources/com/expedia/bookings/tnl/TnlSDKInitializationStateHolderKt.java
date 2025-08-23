package com.expedia.bookings.tnl;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnlSDKInitializationStateHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0002*\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Law3/s0;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationData;", "", "isReady", "(Law3/s0;)Z", "Lcom/expedia/bookings/tnl/InitializedState;", "shouldUpdateCacheStatus", "(Lcom/expedia/bookings/tnl/InitializedState;)Z", "shouldUpdateNetworkStatus", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TnlSDKInitializationStateHolderKt {

    /* compiled from: TnlSDKInitializationStateHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializedState.values().length];
            try {
                iArr[InitializedState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializedState.DEFAULT_VALUES_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializedState.CACHE_INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitializedState.CACHE_INITIALIZATION_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InitializedState.NETWORK_DATA_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InitializedState.NETWORK_DATA_FETCH_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isReady(@NotNull InterfaceC5625s0<TnlSDKInitializationData> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<this>");
        return interfaceC5625s0.getValue().isReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUpdateCacheStatus(InitializedState initializedState) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[initializedState.ordinal()];
        return i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUpdateNetworkStatus(InitializedState initializedState) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[initializedState.ordinal()];
        return i14 == 1 || i14 == 5 || i14 == 6;
    }
}
