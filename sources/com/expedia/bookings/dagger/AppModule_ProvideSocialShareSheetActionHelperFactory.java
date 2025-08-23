package com.expedia.bookings.dagger;

import com.expedia.util.SocialShareSheetActionHelper;
import com.expedia.util.SocialShareSheetActionHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSocialShareSheetActionHelperFactory implements InterfaceC86007c<SocialShareSheetActionHelper> {
    private final InterfaceC83974a<SocialShareSheetActionHelperImpl> implProvider;

    public AppModule_ProvideSocialShareSheetActionHelperFactory(InterfaceC83974a<SocialShareSheetActionHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideSocialShareSheetActionHelperFactory create(InterfaceC83974a<SocialShareSheetActionHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideSocialShareSheetActionHelperFactory(interfaceC83974a);
    }

    public static SocialShareSheetActionHelper provideSocialShareSheetActionHelper(SocialShareSheetActionHelperImpl socialShareSheetActionHelperImpl) {
        return (SocialShareSheetActionHelper) C86010f.m270122e(AppModule.INSTANCE.provideSocialShareSheetActionHelper(socialShareSheetActionHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SocialShareSheetActionHelper get() {
        return provideSocialShareSheetActionHelper(this.implProvider.get());
    }
}
