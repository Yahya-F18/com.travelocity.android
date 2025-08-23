package com.expedia.android.foundation.remotelogger.internal.dispatch;

import kotlin.Metadata;

/* compiled from: DispatchDelayProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/DispatchDelayProvider;", "", "dispatchDelayInMillis", "", "(J)V", "backOffDelayInMillis", "backOffEnabled", "", "getBackOffEnabled", "()Z", "setBackOffEnabled", "(Z)V", "getDispatchDelay", "Companion", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DispatchDelayProvider {
    private static final long DEFAULT_BACKOFF_DELAY_MILLIS = 60000;
    private final long backOffDelayInMillis;
    private boolean backOffEnabled;
    private final long dispatchDelayInMillis;

    public DispatchDelayProvider(long j14) {
        this.dispatchDelayInMillis = j14;
        this.backOffDelayInMillis = j14 <= DEFAULT_BACKOFF_DELAY_MILLIS ? 60000L : j14;
    }

    public final boolean getBackOffEnabled() {
        return this.backOffEnabled;
    }

    public final long getDispatchDelay() {
        return this.backOffEnabled ? this.backOffDelayInMillis : this.dispatchDelayInMillis;
    }

    public final void setBackOffEnabled(boolean z14) {
        this.backOffEnabled = z14;
    }
}
