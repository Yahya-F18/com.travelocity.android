package com.expedia.bookings.androidcommon.utils;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AsynchronousPersistenceSource_Factory implements InterfaceC86007c<AsynchronousPersistenceSource> {
    private final InterfaceC83974a<SharedPreferences> prefsProvider;

    public AsynchronousPersistenceSource_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        this.prefsProvider = interfaceC83974a;
    }

    public static AsynchronousPersistenceSource_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        return new AsynchronousPersistenceSource_Factory(interfaceC83974a);
    }

    public static AsynchronousPersistenceSource newInstance(SharedPreferences sharedPreferences) {
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public AsynchronousPersistenceSource get() {
        return newInstance(this.prefsProvider.get());
    }
}
