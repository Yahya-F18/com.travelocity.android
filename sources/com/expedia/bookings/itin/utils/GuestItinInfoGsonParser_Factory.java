package com.expedia.bookings.itin.utils;

import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GuestItinInfoGsonParser_Factory implements InterfaceC86007c<GuestItinInfoGsonParser> {
    private final InterfaceC83974a<C19427e> gsonProvider;

    public GuestItinInfoGsonParser_Factory(InterfaceC83974a<C19427e> interfaceC83974a) {
        this.gsonProvider = interfaceC83974a;
    }

    public static GuestItinInfoGsonParser_Factory create(InterfaceC83974a<C19427e> interfaceC83974a) {
        return new GuestItinInfoGsonParser_Factory(interfaceC83974a);
    }

    public static GuestItinInfoGsonParser newInstance(C19427e c19427e) {
        return new GuestItinInfoGsonParser(c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public GuestItinInfoGsonParser get() {
        return newInstance(this.gsonProvider.get());
    }
}
