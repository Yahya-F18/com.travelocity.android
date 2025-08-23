package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.storefront.signin.SignInPromptItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesSignInItemFactoryFactory implements InterfaceC86007c<SignInPromptItemFactory> {
    private final InterfaceC83974a<SignInPromptItemFactoryImpl> implProvider;

    public AppModule_ProvidesSignInItemFactoryFactory(InterfaceC83974a<SignInPromptItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesSignInItemFactoryFactory create(InterfaceC83974a<SignInPromptItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesSignInItemFactoryFactory(interfaceC83974a);
    }

    public static SignInPromptItemFactory providesSignInItemFactory(SignInPromptItemFactoryImpl signInPromptItemFactoryImpl) {
        return (SignInPromptItemFactory) C86010f.m270122e(AppModule.INSTANCE.providesSignInItemFactory(signInPromptItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SignInPromptItemFactory get() {
        return providesSignInItemFactory(this.implProvider.get());
    }
}
