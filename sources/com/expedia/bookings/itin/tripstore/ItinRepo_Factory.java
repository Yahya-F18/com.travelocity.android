package com.expedia.bookings.itin.tripstore;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Unit;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinRepo_Factory implements InterfaceC86007c<ItinRepo> {
    private final InterfaceC83974a<TripSyncCompletionProvider> completionProvider;
    private final InterfaceC83974a<C78332b<Unit>> invalidDataSubjectProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<ItinSyncUtil> itinSyncUtilProvider;
    private final InterfaceC83974a<C4103j0<Itin>> liveDataItinProvider;
    private final InterfaceC83974a<C78332b<Unit>> refreshItinSubjectProvider;

    public ItinRepo_Factory(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<ItinSyncUtil> interfaceC83974a2, InterfaceC83974a<TripSyncCompletionProvider> interfaceC83974a3, InterfaceC83974a<C4103j0<Itin>> interfaceC83974a4, InterfaceC83974a<C78332b<Unit>> interfaceC83974a5, InterfaceC83974a<C78332b<Unit>> interfaceC83974a6) {
        this.itinIdentifierProvider = interfaceC83974a;
        this.itinSyncUtilProvider = interfaceC83974a2;
        this.completionProvider = interfaceC83974a3;
        this.liveDataItinProvider = interfaceC83974a4;
        this.invalidDataSubjectProvider = interfaceC83974a5;
        this.refreshItinSubjectProvider = interfaceC83974a6;
    }

    public static ItinRepo_Factory create(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<ItinSyncUtil> interfaceC83974a2, InterfaceC83974a<TripSyncCompletionProvider> interfaceC83974a3, InterfaceC83974a<C4103j0<Itin>> interfaceC83974a4, InterfaceC83974a<C78332b<Unit>> interfaceC83974a5, InterfaceC83974a<C78332b<Unit>> interfaceC83974a6) {
        return new ItinRepo_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ItinRepo newInstance(ItinIdentifier itinIdentifier, ItinSyncUtil itinSyncUtil, TripSyncCompletionProvider tripSyncCompletionProvider, C4103j0<Itin> c4103j0, C78332b<Unit> c78332b, C78332b<Unit> c78332b2) {
        return new ItinRepo(itinIdentifier, itinSyncUtil, tripSyncCompletionProvider, c4103j0, c78332b, c78332b2);
    }

    @Override // xt3.InterfaceC83974a
    public ItinRepo get() {
        return newInstance(this.itinIdentifierProvider.get(), this.itinSyncUtilProvider.get(), this.completionProvider.get(), this.liveDataItinProvider.get(), this.invalidDataSubjectProvider.get(), this.refreshItinSubjectProvider.get());
    }
}
