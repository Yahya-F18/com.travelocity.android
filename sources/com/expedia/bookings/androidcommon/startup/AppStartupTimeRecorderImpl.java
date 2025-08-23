package com.expedia.bookings.androidcommon.startup;

import android.os.SystemClock;
import kotlin.Metadata;

/* compiled from: AppStartupTimeRecorder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@RX\u0096\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@RX\u0096\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@RX\u0096\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\r\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorderImpl;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "<init>", "()V", "value", "", "applicationCreateStartTime", "getApplicationCreateStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "applicationCreateEndTime", "getApplicationCreateEndTime", "launchActivityStartTime", "getLaunchActivityStartTime", "recordApplicationOnCreateStart", "", "recordApplicationOnCreateEnd", "recordLaunchActivityOnStart", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppStartupTimeRecorderImpl implements AppStartupTimeRecorder {
    public static final int $stable = 8;
    private Long applicationCreateEndTime;
    private Long applicationCreateStartTime;
    private Long launchActivityStartTime;

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getApplicationCreateEndTime() {
        return this.applicationCreateEndTime;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getApplicationCreateStartTime() {
        return this.applicationCreateStartTime;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getLaunchActivityStartTime() {
        return this.launchActivityStartTime;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordApplicationOnCreateEnd() {
        this.applicationCreateEndTime = Long.valueOf(SystemClock.uptimeMillis());
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordApplicationOnCreateStart() {
        this.applicationCreateStartTime = Long.valueOf(SystemClock.uptimeMillis());
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordLaunchActivityOnStart() {
        this.launchActivityStartTime = Long.valueOf(SystemClock.uptimeMillis());
    }
}
