package com.expedia.bookings.itin.common.tripassist;

import androidx.appcompat.app.AppCompatActivity;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripAssistToaster_Factory implements InterfaceC86007c<TripAssistToaster> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;

    public TripAssistToaster_Factory(InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.activityProvider = interfaceC83974a;
    }

    public static TripAssistToaster_Factory create(InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new TripAssistToaster_Factory(interfaceC83974a);
    }

    public static TripAssistToaster newInstance(AppCompatActivity appCompatActivity) {
        return new TripAssistToaster(appCompatActivity);
    }

    @Override // xt3.InterfaceC83974a
    public TripAssistToaster get() {
        return newInstance(this.activityProvider.get());
    }
}
