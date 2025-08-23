package com.expedia.bookings.itin.tripstore.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripFoldersLastUpdatedTimeUtilImpl_Factory implements InterfaceC86007c<TripFoldersLastUpdatedTimeUtilImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public TripFoldersLastUpdatedTimeUtilImpl_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static TripFoldersLastUpdatedTimeUtilImpl_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new TripFoldersLastUpdatedTimeUtilImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripFoldersLastUpdatedTimeUtilImpl newInstance(SharedPreferences sharedPreferences, DateTimeSource dateTimeSource) {
        return new TripFoldersLastUpdatedTimeUtilImpl(sharedPreferences, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripFoldersLastUpdatedTimeUtilImpl get() {
        return newInstance(this.sharedPreferencesProvider.get(), this.dateTimeSourceProvider.get());
    }
}
