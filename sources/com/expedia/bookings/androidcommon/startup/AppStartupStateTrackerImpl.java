package com.expedia.bookings.androidcommon.startup;

import android.app.Activity;
import android.os.Bundle;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupStateTracker.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0007R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTrackerImpl;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/startup/AppStartupState;", "computeStartupState", "()Lcom/expedia/bookings/androidcommon/startup/AppStartupState;", "Landroidx/lifecycle/x;", "owner", "", "onStart", "(Landroidx/lifecycle/x;)V", "onStop", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "lastAppStartupState", "appStartupState", "Lcom/expedia/bookings/androidcommon/startup/AppStartupState;", "", "wasAppBackgrounded", "Z", "wasLauncherActivityCreated", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppStartupStateTrackerImpl extends NoopActivityLifecycleCallbacks implements AppStartupStateTracker {
    public static final int $stable = 8;

    @NotNull
    private AppStartupState appStartupState = AppStartupState.COLD;
    private boolean wasAppBackgrounded;
    private boolean wasLauncherActivityCreated;

    private final AppStartupState computeStartupState() {
        return !this.wasAppBackgrounded ? AppStartupState.COLD : this.wasLauncherActivityCreated ? AppStartupState.WARM : AppStartupState.HOT;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker
    @NotNull
    /* renamed from: lastAppStartupState, reason: from getter */
    public AppStartupState getAppStartupState() {
        return this.appStartupState;
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof LauncherActivity) {
            this.wasLauncherActivityCreated = true;
        }
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onCreate(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onCreate(interfaceC4149x);
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onDestroy(interfaceC4149x);
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onPause(interfaceC4149x);
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onResume(interfaceC4149x);
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public void onStart(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.appStartupState = computeStartupState();
        this.wasAppBackgrounded = false;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppStartupStateTracker, androidx.view.InterfaceC4096h
    public void onStop(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.wasAppBackgrounded = true;
        this.wasLauncherActivityCreated = false;
    }
}
