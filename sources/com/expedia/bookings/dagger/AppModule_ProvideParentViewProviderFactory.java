package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.bookings.analytics.tracking.helpers.ParentViewProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideParentViewProviderFactory implements InterfaceC86007c<ParentViewProvider> {
    private final InterfaceC83974a<ParentViewProviderImpl> implProvider;

    public AppModule_ProvideParentViewProviderFactory(InterfaceC83974a<ParentViewProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideParentViewProviderFactory create(InterfaceC83974a<ParentViewProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideParentViewProviderFactory(interfaceC83974a);
    }

    public static ParentViewProvider provideParentViewProvider(ParentViewProviderImpl parentViewProviderImpl) {
        return (ParentViewProvider) C86010f.m270122e(AppModule.INSTANCE.provideParentViewProvider(parentViewProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ParentViewProvider get() {
        return provideParentViewProvider(this.implProvider.get());
    }
}
