package com.expedia.bookings.dagger;

import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.services.EGRepo;
import com.expedia.bookings.services.couponcredits.CouponAndCreditsRemoteDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesCouponAndCreditsRepoFactory implements InterfaceC86007c<EGRepo<String, SDUICouponAndCredits>> {
    private final InterfaceC83974a<CouponAndCreditsRemoteDataSourceImpl> remoteDateSourceProvider;

    public RepoModule_ProvidesCouponAndCreditsRepoFactory(InterfaceC83974a<CouponAndCreditsRemoteDataSourceImpl> interfaceC83974a) {
        this.remoteDateSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesCouponAndCreditsRepoFactory create(InterfaceC83974a<CouponAndCreditsRemoteDataSourceImpl> interfaceC83974a) {
        return new RepoModule_ProvidesCouponAndCreditsRepoFactory(interfaceC83974a);
    }

    public static EGRepo<String, SDUICouponAndCredits> providesCouponAndCreditsRepo(CouponAndCreditsRemoteDataSourceImpl couponAndCreditsRemoteDataSourceImpl) {
        return (EGRepo) C86010f.m270122e(RepoModule.INSTANCE.providesCouponAndCreditsRepo(couponAndCreditsRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EGRepo<String, SDUICouponAndCredits> get() {
        return providesCouponAndCreditsRepo(this.remoteDateSourceProvider.get());
    }
}
