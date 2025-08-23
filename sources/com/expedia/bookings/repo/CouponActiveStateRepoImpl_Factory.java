package com.expedia.bookings.repo;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.CustomerSpinnerService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CouponActiveStateRepoImpl_Factory implements InterfaceC86007c<CouponActiveStateRepoImpl> {
    private final InterfaceC83974a<CustomerSpinnerService> customerSpinnerServiceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public CouponActiveStateRepoImpl_Factory(InterfaceC83974a<CustomerSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.customerSpinnerServiceProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static CouponActiveStateRepoImpl_Factory create(InterfaceC83974a<CustomerSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new CouponActiveStateRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CouponActiveStateRepoImpl newInstance(CustomerSpinnerService customerSpinnerService, UserState userState) {
        return new CouponActiveStateRepoImpl(customerSpinnerService, userState);
    }

    @Override // xt3.InterfaceC83974a
    public CouponActiveStateRepoImpl get() {
        return newInstance(this.customerSpinnerServiceProvider.get(), this.userStateProvider.get());
    }
}
