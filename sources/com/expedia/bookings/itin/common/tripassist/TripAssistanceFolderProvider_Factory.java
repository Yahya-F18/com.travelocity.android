package com.expedia.bookings.itin.common.tripassist;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripAssistanceFolderProvider_Factory implements InterfaceC86007c<TripAssistanceFolderProvider> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<FindTripFolderHelper> finderProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;

    public TripAssistanceFolderProvider_Factory(InterfaceC83974a<FindTripFolderHelper> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.finderProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static TripAssistanceFolderProvider_Factory create(InterfaceC83974a<FindTripFolderHelper> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new TripAssistanceFolderProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripAssistanceFolderProvider newInstance(FindTripFolderHelper findTripFolderHelper, ItinIdentifier itinIdentifier, DateTimeSource dateTimeSource) {
        return new TripAssistanceFolderProvider(findTripFolderHelper, itinIdentifier, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripAssistanceFolderProvider get() {
        return newInstance(this.finderProvider.get(), this.itinIdentifierProvider.get(), this.dateTimeSourceProvider.get());
    }
}
