package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGAccountIDProvider_Factory implements InterfaceC86007c<EGAccountIDProvider> {
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public EGAccountIDProvider_Factory(InterfaceC83974a<IBaseUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static EGAccountIDProvider_Factory create(InterfaceC83974a<IBaseUserStateManager> interfaceC83974a) {
        return new EGAccountIDProvider_Factory(interfaceC83974a);
    }

    public static EGAccountIDProvider newInstance(IBaseUserStateManager iBaseUserStateManager) {
        return new EGAccountIDProvider(iBaseUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public EGAccountIDProvider get() {
        return newInstance(this.userStateManagerProvider.get());
    }
}
