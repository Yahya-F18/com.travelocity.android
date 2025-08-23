package com.expedia.bookings.itin.hotel.pricingRewards;

import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.scopes.HotelPricingAdditionalInfoScope;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class HotelItinPricingAdditionalInfoActivity_MembersInjector implements InterfaceC53110b<HotelItinPricingAdditionalInfoActivity> {
    private final InterfaceC83974a<HotelPricingAdditionalInfoScope> p0Provider;
    private final InterfaceC83974a<TaxesLabelProvider> p0Provider2;

    public HotelItinPricingAdditionalInfoActivity_MembersInjector(InterfaceC83974a<HotelPricingAdditionalInfoScope> interfaceC83974a, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a2) {
        this.p0Provider = interfaceC83974a;
        this.p0Provider2 = interfaceC83974a2;
    }

    public static InterfaceC53110b<HotelItinPricingAdditionalInfoActivity> create(InterfaceC83974a<HotelPricingAdditionalInfoScope> interfaceC83974a, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a2) {
        return new HotelItinPricingAdditionalInfoActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectSetScope(HotelItinPricingAdditionalInfoActivity hotelItinPricingAdditionalInfoActivity, HotelPricingAdditionalInfoScope hotelPricingAdditionalInfoScope) {
        hotelItinPricingAdditionalInfoActivity.setScope(hotelPricingAdditionalInfoScope);
    }

    public static void injectSetTaxesLabelProvider(HotelItinPricingAdditionalInfoActivity hotelItinPricingAdditionalInfoActivity, TaxesLabelProvider taxesLabelProvider) {
        hotelItinPricingAdditionalInfoActivity.setTaxesLabelProvider(taxesLabelProvider);
    }

    public void injectMembers(HotelItinPricingAdditionalInfoActivity hotelItinPricingAdditionalInfoActivity) {
        injectSetScope(hotelItinPricingAdditionalInfoActivity, this.p0Provider.get());
        injectSetTaxesLabelProvider(hotelItinPricingAdditionalInfoActivity, this.p0Provider2.get());
    }
}
