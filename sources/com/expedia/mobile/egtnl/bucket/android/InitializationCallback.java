package com.expedia.mobile.egtnl.bucket.android;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InitializationCallback.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010\b\u001a\u00020\u0003H\u0017J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0003"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/InitializationCallback;", "", "initializationError", "", "reason", "", "throwable", "", "initializationFinished", "onSignal", "signal", "Lcom/expedia/mobile/egtnl/bucket/android/Signal;", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface InitializationCallback {

    /* compiled from: InitializationCallback.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Deprecated
        public static void initializationError(@NotNull InitializationCallback initializationCallback, String str, Throwable th4) {
            InitializationCallback.super.initializationError(str, th4);
        }

        @Deprecated
        @Deprecated
        public static void initializationFinished(@NotNull InitializationCallback initializationCallback) {
            InitializationCallback.super.initializationFinished();
        }

        @Deprecated
        public static void onSignal(@NotNull InitializationCallback initializationCallback, @NotNull Signal signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            InitializationCallback.super.onSignal(signal);
        }
    }

    /* compiled from: InitializationCallback.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Signal.values().length];
            try {
                iArr[Signal.NETWORK_DATA_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Signal.NETWORK_DATA_FETCH_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    default void onSignal(@NotNull Signal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = WhenMappings.$EnumSwitchMapping$0[signal.ordinal()];
        if (i14 == 1) {
            initializationFinished();
        } else {
            if (i14 != 2) {
                return;
            }
            initializationError(signal.name(), signal.getThrowable());
        }
    }

    @Deprecated
    default void initializationFinished() {
    }

    @Deprecated
    default void initializationError(String reason, Throwable throwable) {
    }
}
