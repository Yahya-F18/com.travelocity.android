package com.expedia.bookings.engagement.google.dagger;

import android.content.Context;
import el3.C25046a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageModule_ProvidesGoogleTravelEngageClientFactory implements InterfaceC86007c<C25046a> {
    private final InterfaceC83974a<Context> contextProvider;

    public GoogleEngageModule_ProvidesGoogleTravelEngageClientFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static GoogleEngageModule_ProvidesGoogleTravelEngageClientFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new GoogleEngageModule_ProvidesGoogleTravelEngageClientFactory(interfaceC83974a);
    }

    public static C25046a providesGoogleTravelEngageClient(Context context) {
        return (C25046a) C86010f.m270122e(GoogleEngageModule.INSTANCE.providesGoogleTravelEngageClient(context));
    }

    @Override // xt3.InterfaceC83974a
    public C25046a get() {
        return providesGoogleTravelEngageClient(this.contextProvider.get());
    }
}
