package com.expedia.bookings.dagger;

import com.expedia.bookings.services.SDUIInlineNotificationRepo;
import com.expedia.bookings.services.SDUIInlineNotificationRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideInlineNotificationRepoFactory implements InterfaceC86007c<SDUIInlineNotificationRepo> {
    private final InterfaceC83974a<SDUIInlineNotificationRepoImpl> implProvider;

    public RepoModule_ProvideInlineNotificationRepoFactory(InterfaceC83974a<SDUIInlineNotificationRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideInlineNotificationRepoFactory create(InterfaceC83974a<SDUIInlineNotificationRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideInlineNotificationRepoFactory(interfaceC83974a);
    }

    public static SDUIInlineNotificationRepo provideInlineNotificationRepo(SDUIInlineNotificationRepoImpl sDUIInlineNotificationRepoImpl) {
        return (SDUIInlineNotificationRepo) C86010f.m270122e(RepoModule.INSTANCE.provideInlineNotificationRepo(sDUIInlineNotificationRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUIInlineNotificationRepo get() {
        return provideInlineNotificationRepo(this.implProvider.get());
    }
}
