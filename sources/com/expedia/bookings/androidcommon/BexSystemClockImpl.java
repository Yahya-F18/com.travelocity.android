package com.expedia.bookings.androidcommon;

import android.os.SystemClock;
import com.google.firebase.AbstractC19333m;
import com.google.firebase.provider.FirebaseInitProvider;
import kotlin.Metadata;

/* compiled from: BexSystemClock.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/BexSystemClockImpl;", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "<init>", "()V", "", "uptimeMillis", "()J", "elapsedRealtime", "Lcom/google/firebase/m;", "startupTime", "()Lcom/google/firebase/m;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BexSystemClockImpl implements BexSystemClock {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.BexSystemClock
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.expedia.bookings.androidcommon.BexSystemClock
    public AbstractC19333m startupTime() {
        return FirebaseInitProvider.getStartupTime();
    }

    @Override // com.expedia.bookings.androidcommon.BexSystemClock
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
