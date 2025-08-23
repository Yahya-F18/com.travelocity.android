package com.expedia.bookings.lodging;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LodgingPriceAlertsDataPersistenceImpl_Factory implements InterfaceC86007c<LodgingPriceAlertsDataPersistenceImpl> {
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public LodgingPriceAlertsDataPersistenceImpl_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        this.sharedPreferencesProvider = interfaceC83974a;
    }

    public static LodgingPriceAlertsDataPersistenceImpl_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        return new LodgingPriceAlertsDataPersistenceImpl_Factory(interfaceC83974a);
    }

    public static LodgingPriceAlertsDataPersistenceImpl newInstance(SharedPreferences sharedPreferences) {
        return new LodgingPriceAlertsDataPersistenceImpl(sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingPriceAlertsDataPersistenceImpl get() {
        return newInstance(this.sharedPreferencesProvider.get());
    }
}
