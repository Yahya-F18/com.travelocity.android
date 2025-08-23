package com.expedia.productdetails.presentation.components;

import vb2.InterfaceC77553f;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;
import zk2.InterfaceC87968d;

/* loaded from: classes6.dex */
public final class RangeIndicatorComponent_Factory implements InterfaceC86007c<RangeIndicatorComponent> {
    private final InterfaceC83974a<InterfaceC77553f> lodgingPriceAlertsActionHandlerProvider;
    private final InterfaceC83974a<InterfaceC87968d> permissionRequesterHandlerProvider;

    public RangeIndicatorComponent_Factory(InterfaceC83974a<InterfaceC77553f> interfaceC83974a, InterfaceC83974a<InterfaceC87968d> interfaceC83974a2) {
        this.lodgingPriceAlertsActionHandlerProvider = interfaceC83974a;
        this.permissionRequesterHandlerProvider = interfaceC83974a2;
    }

    public static RangeIndicatorComponent_Factory create(InterfaceC83974a<InterfaceC77553f> interfaceC83974a, InterfaceC83974a<InterfaceC87968d> interfaceC83974a2) {
        return new RangeIndicatorComponent_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RangeIndicatorComponent newInstance(InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d) {
        return new RangeIndicatorComponent(interfaceC77553f, interfaceC87968d);
    }

    @Override // xt3.InterfaceC83974a
    public RangeIndicatorComponent get() {
        return newInstance(this.lodgingPriceAlertsActionHandlerProvider.get(), this.permissionRequesterHandlerProvider.get());
    }
}
