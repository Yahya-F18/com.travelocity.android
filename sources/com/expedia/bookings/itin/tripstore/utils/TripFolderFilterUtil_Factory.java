package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripFolderFilterUtil_Factory implements InterfaceC86007c<TripFolderFilterUtil> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;

    public TripFolderFilterUtil_Factory(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        this.dateTimeSourceProvider = interfaceC83974a;
    }

    public static TripFolderFilterUtil_Factory create(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        return new TripFolderFilterUtil_Factory(interfaceC83974a);
    }

    public static TripFolderFilterUtil newInstance(DateTimeSource dateTimeSource) {
        return new TripFolderFilterUtil(dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderFilterUtil get() {
        return newInstance(this.dateTimeSourceProvider.get());
    }
}
