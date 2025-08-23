package com.expedia.bookings.itin.car.pricingRewards;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CarItinPricingAdditionalInfoActivity_MembersInjector implements InterfaceC53110b<CarItinPricingAdditionalInfoActivity> {
    private final InterfaceC83974a<CarItinPricingAdditionInfoViewModel> p0Provider;

    public CarItinPricingAdditionalInfoActivity_MembersInjector(InterfaceC83974a<CarItinPricingAdditionInfoViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<CarItinPricingAdditionalInfoActivity> create(InterfaceC83974a<CarItinPricingAdditionInfoViewModel> interfaceC83974a) {
        return new CarItinPricingAdditionalInfoActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetVm(CarItinPricingAdditionalInfoActivity carItinPricingAdditionalInfoActivity, CarItinPricingAdditionInfoViewModel carItinPricingAdditionInfoViewModel) {
        carItinPricingAdditionalInfoActivity.setVm(carItinPricingAdditionInfoViewModel);
    }

    public void injectMembers(CarItinPricingAdditionalInfoActivity carItinPricingAdditionalInfoActivity) {
        injectSetVm(carItinPricingAdditionalInfoActivity, this.p0Provider.get());
    }
}
