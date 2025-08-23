package com.expedia.bookings.itin.common.overlay;

import androidx.appcompat.app.AppCompatActivity;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsLoadingOverlayLauncherImpl_Factory implements InterfaceC86007c<TripsLoadingOverlayLauncherImpl> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;

    public TripsLoadingOverlayLauncherImpl_Factory(InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.activityProvider = interfaceC83974a;
    }

    public static TripsLoadingOverlayLauncherImpl_Factory create(InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new TripsLoadingOverlayLauncherImpl_Factory(interfaceC83974a);
    }

    public static TripsLoadingOverlayLauncherImpl newInstance(AppCompatActivity appCompatActivity) {
        return new TripsLoadingOverlayLauncherImpl(appCompatActivity);
    }

    @Override // xt3.InterfaceC83974a
    public TripsLoadingOverlayLauncherImpl get() {
        return newInstance(this.activityProvider.get());
    }
}
