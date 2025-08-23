package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EntryPointTracker.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "", "launchMethod", "Lcom/expedia/bookings/androidcommon/startup/LaunchMethodData;", "getLaunchMethod", "()Lcom/expedia/bookings/androidcommon/startup/LaunchMethodData;", "entryPoint", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "getEntryPoint", "()Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "record", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EntryPointTracker {
    EntryPoint getEntryPoint();

    @NotNull
    LaunchMethodData getLaunchMethod();

    void record(@NotNull EntryPoint entryPoint);
}
