package com.expedia.bookings.itin.tripstore;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Unit;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripSyncCompletionProvider_Factory implements InterfaceC86007c<TripSyncCompletionProvider> {
    private final InterfaceC83974a<C78332b<Unit>> invalidDataSubjectProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<C4103j0<Itin>> liveDataItinProvider;

    public TripSyncCompletionProvider_Factory(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<C4103j0<Itin>> interfaceC83974a2, InterfaceC83974a<C78332b<Unit>> interfaceC83974a3) {
        this.itinIdentifierProvider = interfaceC83974a;
        this.liveDataItinProvider = interfaceC83974a2;
        this.invalidDataSubjectProvider = interfaceC83974a3;
    }

    public static TripSyncCompletionProvider_Factory create(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<C4103j0<Itin>> interfaceC83974a2, InterfaceC83974a<C78332b<Unit>> interfaceC83974a3) {
        return new TripSyncCompletionProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripSyncCompletionProvider newInstance(ItinIdentifier itinIdentifier, C4103j0<Itin> c4103j0, C78332b<Unit> c78332b) {
        return new TripSyncCompletionProvider(itinIdentifier, c4103j0, c78332b);
    }

    @Override // xt3.InterfaceC83974a
    public TripSyncCompletionProvider get() {
        return newInstance(this.itinIdentifierProvider.get(), this.liveDataItinProvider.get(), this.invalidDataSubjectProvider.get());
    }
}
