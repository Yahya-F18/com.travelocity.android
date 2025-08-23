package com.expedia.bookings.dagger;

import com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepo;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideOneKeyLoyaltyC2CRepoFactory implements InterfaceC86007c<OneKeyLoyaltyC2CRepo> {
    private final InterfaceC83974a<OneKeyLoyaltyC2CRepoImpl> implProvider;

    public RepoModule_ProvideOneKeyLoyaltyC2CRepoFactory(InterfaceC83974a<OneKeyLoyaltyC2CRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideOneKeyLoyaltyC2CRepoFactory create(InterfaceC83974a<OneKeyLoyaltyC2CRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideOneKeyLoyaltyC2CRepoFactory(interfaceC83974a);
    }

    public static OneKeyLoyaltyC2CRepo provideOneKeyLoyaltyC2CRepo(OneKeyLoyaltyC2CRepoImpl oneKeyLoyaltyC2CRepoImpl) {
        return (OneKeyLoyaltyC2CRepo) C86010f.m270122e(RepoModule.INSTANCE.provideOneKeyLoyaltyC2CRepo(oneKeyLoyaltyC2CRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyLoyaltyC2CRepo get() {
        return provideOneKeyLoyaltyC2CRepo(this.implProvider.get());
    }
}
