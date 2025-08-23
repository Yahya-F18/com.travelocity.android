package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.repo.CouponActiveStateRepo;
import com.expedia.bookings.services.CustomerSpinnerService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideCouponActiveStateRepoFactory implements InterfaceC86007c<CouponActiveStateRepo> {
    private final InterfaceC83974a<CustomerSpinnerService> customerSpinnerServiceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public RepoModule_ProvideCouponActiveStateRepoFactory(InterfaceC83974a<CustomerSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.customerSpinnerServiceProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideCouponActiveStateRepoFactory create(InterfaceC83974a<CustomerSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new RepoModule_ProvideCouponActiveStateRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static CouponActiveStateRepo provideCouponActiveStateRepo(CustomerSpinnerService customerSpinnerService, UserState userState) {
        return (CouponActiveStateRepo) C86010f.m270122e(RepoModule.INSTANCE.provideCouponActiveStateRepo(customerSpinnerService, userState));
    }

    @Override // xt3.InterfaceC83974a
    public CouponActiveStateRepo get() {
        return provideCouponActiveStateRepo(this.customerSpinnerServiceProvider.get(), this.userStateProvider.get());
    }
}
