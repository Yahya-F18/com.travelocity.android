package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppLaunchTypeEvaluator.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "", "registerLaunch", "", "currentLaunchType", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchType;", "getCurrentLaunchType", "()Lcom/expedia/bookings/androidcommon/startup/AppLaunchType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppLaunchTypeEvaluator {
    @NotNull
    AppLaunchType getCurrentLaunchType();

    void registerLaunch();
}
