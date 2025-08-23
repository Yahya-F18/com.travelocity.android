package com.expedia.bookings.mia.activity;

import androidx.view.C4095g1;
import com.expedia.bookings.mia.MerchandisingOfferListAdapter;
import com.expedia.bookings.mia.MerchandisingScreenTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class MerchandisingOffersActivity_MembersInjector implements InterfaceC53110b<MerchandisingOffersActivity> {
    private final InterfaceC83974a<MerchandisingOfferListAdapter> adapterProvider;
    private final InterfaceC83974a<MerchandisingScreenTracking> trackingProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public MerchandisingOffersActivity_MembersInjector(InterfaceC83974a<MerchandisingScreenTracking> interfaceC83974a, InterfaceC83974a<MerchandisingOfferListAdapter> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3) {
        this.trackingProvider = interfaceC83974a;
        this.adapterProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<MerchandisingOffersActivity> create(InterfaceC83974a<MerchandisingScreenTracking> interfaceC83974a, InterfaceC83974a<MerchandisingOfferListAdapter> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3) {
        return new MerchandisingOffersActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectAdapter(MerchandisingOffersActivity merchandisingOffersActivity, MerchandisingOfferListAdapter merchandisingOfferListAdapter) {
        merchandisingOffersActivity.adapter = merchandisingOfferListAdapter;
    }

    public static void injectTracking(MerchandisingOffersActivity merchandisingOffersActivity, MerchandisingScreenTracking merchandisingScreenTracking) {
        merchandisingOffersActivity.tracking = merchandisingScreenTracking;
    }

    public static void injectViewModelFactory(MerchandisingOffersActivity merchandisingOffersActivity, C4095g1.c cVar) {
        merchandisingOffersActivity.viewModelFactory = cVar;
    }

    public void injectMembers(MerchandisingOffersActivity merchandisingOffersActivity) {
        injectTracking(merchandisingOffersActivity, this.trackingProvider.get());
        injectAdapter(merchandisingOffersActivity, this.adapterProvider.get());
        injectViewModelFactory(merchandisingOffersActivity, this.viewModelFactoryProvider.get());
    }
}
