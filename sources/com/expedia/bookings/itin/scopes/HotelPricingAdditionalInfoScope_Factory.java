package com.expedia.bookings.itin.scopes;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelPricingAdditionalInfoScope_Factory implements InterfaceC86007c<HotelPricingAdditionalInfoScope> {
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinRepoInterface> itinRepoProvider;
    private final InterfaceC83974a<InterfaceC4149x> lifecycleOwnerProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;

    public HotelPricingAdditionalInfoScope_Factory(InterfaceC83974a<ItinRepoInterface> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<InterfaceC4149x> interfaceC83974a3, InterfaceC83974a<FontProvider> interfaceC83974a4, InterfaceC83974a<ItinIdentifier> interfaceC83974a5) {
        this.itinRepoProvider = interfaceC83974a;
        this.stringsProvider = interfaceC83974a2;
        this.lifecycleOwnerProvider = interfaceC83974a3;
        this.fontProvider = interfaceC83974a4;
        this.identifierProvider = interfaceC83974a5;
    }

    public static HotelPricingAdditionalInfoScope_Factory create(InterfaceC83974a<ItinRepoInterface> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<InterfaceC4149x> interfaceC83974a3, InterfaceC83974a<FontProvider> interfaceC83974a4, InterfaceC83974a<ItinIdentifier> interfaceC83974a5) {
        return new HotelPricingAdditionalInfoScope_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HotelPricingAdditionalInfoScope newInstance(ItinRepoInterface itinRepoInterface, StringSource stringSource, InterfaceC4149x interfaceC4149x, FontProvider fontProvider, ItinIdentifier itinIdentifier) {
        return new HotelPricingAdditionalInfoScope(itinRepoInterface, stringSource, interfaceC4149x, fontProvider, itinIdentifier);
    }

    @Override // xt3.InterfaceC83974a
    public HotelPricingAdditionalInfoScope get() {
        return newInstance(this.itinRepoProvider.get(), this.stringsProvider.get(), this.lifecycleOwnerProvider.get(), this.fontProvider.get(), this.identifierProvider.get());
    }
}
