package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinFolderDetailsResponseStorageUtilImpl_Factory implements InterfaceC86007c<ItinFolderDetailsResponseStorageUtilImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripDetailsFileUtilProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripFolderFileUtilsProvider;

    public ItinFolderDetailsResponseStorageUtilImpl_Factory(InterfaceC83974a<DateTimeSource> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a3, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a4) {
        this.dateTimeSourceProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
        this.tripDetailsFileUtilProvider = interfaceC83974a3;
        this.tripFolderFileUtilsProvider = interfaceC83974a4;
    }

    public static ItinFolderDetailsResponseStorageUtilImpl_Factory create(InterfaceC83974a<DateTimeSource> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a3, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a4) {
        return new ItinFolderDetailsResponseStorageUtilImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ItinFolderDetailsResponseStorageUtilImpl newInstance(DateTimeSource dateTimeSource, C19427e c19427e, ITripsJsonFileUtils iTripsJsonFileUtils, ITripsJsonFileUtils iTripsJsonFileUtils2) {
        return new ItinFolderDetailsResponseStorageUtilImpl(dateTimeSource, c19427e, iTripsJsonFileUtils, iTripsJsonFileUtils2);
    }

    @Override // xt3.InterfaceC83974a
    public ItinFolderDetailsResponseStorageUtilImpl get() {
        return newInstance(this.dateTimeSourceProvider.get(), this.gsonProvider.get(), this.tripDetailsFileUtilProvider.get(), this.tripFolderFileUtilsProvider.get());
    }
}
