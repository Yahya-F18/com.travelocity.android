package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;

/* compiled from: AppStartupTimeRecorder.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "", "applicationCreateStartTime", "", "getApplicationCreateStartTime", "()Ljava/lang/Long;", "applicationCreateEndTime", "getApplicationCreateEndTime", "launchActivityStartTime", "getLaunchActivityStartTime", "recordApplicationOnCreateStart", "", "recordApplicationOnCreateEnd", "recordLaunchActivityOnStart", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppStartupTimeRecorder {
    Long getApplicationCreateEndTime();

    Long getApplicationCreateStartTime();

    Long getLaunchActivityStartTime();

    void recordApplicationOnCreateEnd();

    void recordApplicationOnCreateStart();

    void recordLaunchActivityOnStart();
}
