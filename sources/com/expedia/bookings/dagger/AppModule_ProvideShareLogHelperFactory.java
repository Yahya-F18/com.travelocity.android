package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideShareLogHelperFactory implements InterfaceC86007c<ShareLogHelper> {
    private final InterfaceC83974a<ShareLogHelperImpl> implProvider;

    public AppModule_ProvideShareLogHelperFactory(InterfaceC83974a<ShareLogHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideShareLogHelperFactory create(InterfaceC83974a<ShareLogHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideShareLogHelperFactory(interfaceC83974a);
    }

    public static ShareLogHelper provideShareLogHelper(ShareLogHelperImpl shareLogHelperImpl) {
        return (ShareLogHelper) C86010f.m270122e(AppModule.INSTANCE.provideShareLogHelper(shareLogHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ShareLogHelper get() {
        return provideShareLogHelper(this.implProvider.get());
    }
}
