package com.expedia.profile.navigation;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SDUIProfileUriIntentFactoryImpl_Factory implements InterfaceC86007c<SDUIProfileUriIntentFactoryImpl> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final InterfaceC83974a<ProfileDeeplinkIntentFactory> deeplinkIntentFactoryProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public SDUIProfileUriIntentFactoryImpl_Factory(InterfaceC83974a<ProfileDeeplinkIntentFactory> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2, InterfaceC83974a<UriProvider> interfaceC83974a3) {
        this.deeplinkIntentFactoryProvider = interfaceC83974a;
        this.activityProvider = interfaceC83974a2;
        this.uriProvider = interfaceC83974a3;
    }

    public static SDUIProfileUriIntentFactoryImpl_Factory create(InterfaceC83974a<ProfileDeeplinkIntentFactory> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2, InterfaceC83974a<UriProvider> interfaceC83974a3) {
        return new SDUIProfileUriIntentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUIProfileUriIntentFactoryImpl newInstance(ProfileDeeplinkIntentFactory profileDeeplinkIntentFactory, AppCompatActivity appCompatActivity, UriProvider uriProvider) {
        return new SDUIProfileUriIntentFactoryImpl(profileDeeplinkIntentFactory, appCompatActivity, uriProvider);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIProfileUriIntentFactoryImpl get() {
        return newInstance(this.deeplinkIntentFactoryProvider.get(), this.activityProvider.get(), this.uriProvider.get());
    }
}
