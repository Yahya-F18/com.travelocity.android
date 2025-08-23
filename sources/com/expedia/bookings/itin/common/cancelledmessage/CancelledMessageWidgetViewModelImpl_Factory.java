package com.expedia.bookings.itin.common.cancelledmessage;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CancelledMessageWidgetViewModelImpl_Factory implements InterfaceC86007c<CancelledMessageWidgetViewModelImpl> {
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<String> typeProvider;

    public CancelledMessageWidgetViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        this.itinSubjectProvider = interfaceC83974a;
        this.identifierProvider = interfaceC83974a2;
        this.typeProvider = interfaceC83974a3;
    }

    public static CancelledMessageWidgetViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        return new CancelledMessageWidgetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CancelledMessageWidgetViewModelImpl newInstance(C78331a<Itin> c78331a, ItinIdentifier itinIdentifier, String str) {
        return new CancelledMessageWidgetViewModelImpl(c78331a, itinIdentifier, str);
    }

    @Override // xt3.InterfaceC83974a
    public CancelledMessageWidgetViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.identifierProvider.get(), this.typeProvider.get());
    }
}
