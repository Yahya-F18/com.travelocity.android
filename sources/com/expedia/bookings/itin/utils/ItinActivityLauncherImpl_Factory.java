package com.expedia.bookings.itin.utils;

import android.content.Context;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinActivityLauncherImpl_Factory implements InterfaceC86007c<ItinActivityLauncherImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<ItinIdentifierGsonParserInterface> itinIdentifierGsonParserProvider;

    public ItinActivityLauncherImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.itinIdentifierGsonParserProvider = interfaceC83974a2;
    }

    public static ItinActivityLauncherImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a2) {
        return new ItinActivityLauncherImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinActivityLauncherImpl newInstance(Context context, ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface) {
        return new ItinActivityLauncherImpl(context, itinIdentifierGsonParserInterface);
    }

    @Override // xt3.InterfaceC83974a
    public ItinActivityLauncherImpl get() {
        return newInstance(this.contextProvider.get(), this.itinIdentifierGsonParserProvider.get());
    }
}
