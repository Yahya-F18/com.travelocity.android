package com.expedia.bookings.sharedui;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BEXExperienceApiProvider_Factory implements InterfaceC86007c<BEXExperienceApiProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public BEXExperienceApiProvider_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        this.endpointProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static BEXExperienceApiProvider_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        return new BEXExperienceApiProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BEXExperienceApiProvider newInstance(EndpointProviderInterface endpointProviderInterface, Context context) {
        return new BEXExperienceApiProvider(endpointProviderInterface, context);
    }

    @Override // xt3.InterfaceC83974a
    public BEXExperienceApiProvider get() {
        return newInstance(this.endpointProvider.get(), this.contextProvider.get());
    }
}
