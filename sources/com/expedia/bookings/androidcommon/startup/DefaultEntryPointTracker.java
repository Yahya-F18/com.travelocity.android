package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EntryPointTracker.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/DefaultEntryPointTracker;", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "<init>", "()V", "delegate", "launchMethod", "Lcom/expedia/bookings/androidcommon/startup/LaunchMethodData;", "getLaunchMethod", "()Lcom/expedia/bookings/androidcommon/startup/LaunchMethodData;", "entryPoint", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "getEntryPoint", "()Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "record", "", "setDelegate", "tracker", "setDelegate$AndroidCommon_release", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEntryPointTracker implements EntryPointTracker {

    @NotNull
    public static final DefaultEntryPointTracker INSTANCE = new DefaultEntryPointTracker();

    @NotNull
    private static EntryPointTracker delegate = new EntryPointTrackerImpl();
    public static final int $stable = 8;

    private DefaultEntryPointTracker() {
    }

    @Override // com.expedia.bookings.androidcommon.startup.EntryPointTracker
    public EntryPoint getEntryPoint() {
        return delegate.getEntryPoint();
    }

    @Override // com.expedia.bookings.androidcommon.startup.EntryPointTracker
    @NotNull
    public LaunchMethodData getLaunchMethod() {
        return delegate.getLaunchMethod();
    }

    @Override // com.expedia.bookings.androidcommon.startup.EntryPointTracker
    public void record(@NotNull EntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        delegate.record(entryPoint);
    }

    public final void setDelegate$AndroidCommon_release(@NotNull EntryPointTracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        delegate = tracker;
    }
}
