package com.expedia.bookings.androidcommon.startup;

import android.app.Application;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupStateTracker.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "Landroidx/lifecycle/h;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupState;", "lastAppStartupState", "()Lcom/expedia/bookings/androidcommon/startup/AppStartupState;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppStartupStateTracker extends InterfaceC4096h, Application.ActivityLifecycleCallbacks {
    @NotNull
    /* renamed from: lastAppStartupState */
    AppStartupState getAppStartupState();

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onCreate(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onCreate(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onDestroy(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onDestroy(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onPause(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onResume(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onStart(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onStart(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    /* bridge */ /* synthetic */ default void onStop(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onStop(interfaceC4149x);
    }
}
