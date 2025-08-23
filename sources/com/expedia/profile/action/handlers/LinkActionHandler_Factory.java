package com.expedia.profile.action.handlers;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.profile.navigation.SDUIProfileUriIntentFactory;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LinkActionHandler_Factory implements InterfaceC86007c<LinkActionHandler> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<SDUIProfileUriIntentFactory> uriIntentFactoryProvider;

    public LinkActionHandler_Factory(InterfaceC83974a<SDUIProfileUriIntentFactory> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.uriIntentFactoryProvider = interfaceC83974a;
        this.activityProvider = interfaceC83974a2;
        this.coroutineHelperProvider = interfaceC83974a3;
        this.mainCoroutineDispatcherProvider = interfaceC83974a4;
    }

    public static LinkActionHandler_Factory create(InterfaceC83974a<SDUIProfileUriIntentFactory> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new LinkActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LinkActionHandler newInstance(SDUIProfileUriIntentFactory sDUIProfileUriIntentFactory, AppCompatActivity appCompatActivity, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return new LinkActionHandler(sDUIProfileUriIntentFactory, appCompatActivity, coroutineHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public LinkActionHandler get() {
        return newInstance(this.uriIntentFactoryProvider.get(), this.activityProvider.get(), this.coroutineHelperProvider.get(), this.mainCoroutineDispatcherProvider.get());
    }
}
