package com.expedia.mobile.egtnl.bucket.android;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Signal.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/Signal;", "", "throwable", "", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "DEFAULT_VALUES_INITIALIZED", "CACHE_INITIALIZED", "CACHE_INITIALIZATION_FAILED", "NETWORK_DATA_RECEIVED", "NETWORK_DATA_FETCH_FAILED", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public enum Signal {
    DEFAULT_VALUES_INITIALIZED(null, 1, null),
    CACHE_INITIALIZED(null, 1, null),
    CACHE_INITIALIZATION_FAILED(null, 1, null),
    NETWORK_DATA_RECEIVED(null, 1, null),
    NETWORK_DATA_FETCH_FAILED(null, 1, null);

    private Throwable throwable;

    Signal(Throwable th4) {
        this.throwable = th4;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final void setThrowable(Throwable th4) {
        this.throwable = th4;
    }

    /* synthetic */ Signal(Throwable th4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : th4);
    }
}
