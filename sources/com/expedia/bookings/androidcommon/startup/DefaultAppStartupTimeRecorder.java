package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupTimeRecorder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/DefaultAppStartupTimeRecorder;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "<init>", "()V", "delegate", "applicationCreateStartTime", "", "getApplicationCreateStartTime", "()Ljava/lang/Long;", "applicationCreateEndTime", "getApplicationCreateEndTime", "launchActivityStartTime", "getLaunchActivityStartTime", "recordApplicationOnCreateStart", "", "recordApplicationOnCreateEnd", "recordLaunchActivityOnStart", "setDelegate", "recorder", "setDelegate$AndroidCommon_release", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultAppStartupTimeRecorder implements AppStartupTimeRecorder {

    @NotNull
    public static final DefaultAppStartupTimeRecorder INSTANCE = new DefaultAppStartupTimeRecorder();

    @NotNull
    private static AppStartupTimeRecorder delegate = new AppStartupTimeRecorderImpl();
    public static final int $stable = 8;

    private DefaultAppStartupTimeRecorder() {
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getApplicationCreateEndTime() {
        return delegate.getApplicationCreateEndTime();
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getApplicationCreateStartTime() {
        return delegate.getApplicationCreateStartTime();
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public Long getLaunchActivityStartTime() {
        return delegate.getLaunchActivityStartTime();
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordApplicationOnCreateEnd() {
        delegate.recordApplicationOnCreateEnd();
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordApplicationOnCreateStart() {
        delegate.recordApplicationOnCreateStart();
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder
    public void recordLaunchActivityOnStart() {
        delegate.recordLaunchActivityOnStart();
    }

    public final void setDelegate$AndroidCommon_release(@NotNull AppStartupTimeRecorder recorder) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        delegate = recorder;
    }
}
