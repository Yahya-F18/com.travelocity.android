package com.expedia.hotels.infosite.pricebreakdown;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class PriceBreakDownActivity_MembersInjector implements InterfaceC53110b<PriceBreakDownActivity> {
    private final InterfaceC83974a<PriceBreakDownActivityVM> activityVMProvider;

    public PriceBreakDownActivity_MembersInjector(InterfaceC83974a<PriceBreakDownActivityVM> interfaceC83974a) {
        this.activityVMProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<PriceBreakDownActivity> create(InterfaceC83974a<PriceBreakDownActivityVM> interfaceC83974a) {
        return new PriceBreakDownActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectActivityVM(PriceBreakDownActivity priceBreakDownActivity, PriceBreakDownActivityVM priceBreakDownActivityVM) {
        priceBreakDownActivity.activityVM = priceBreakDownActivityVM;
    }

    public void injectMembers(PriceBreakDownActivity priceBreakDownActivity) {
        injectActivityVM(priceBreakDownActivity, this.activityVMProvider.get());
    }
}
