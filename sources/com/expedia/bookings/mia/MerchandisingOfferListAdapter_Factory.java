package com.expedia.bookings.mia;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingOfferListAdapter_Factory implements InterfaceC86007c<MerchandisingOfferListAdapter> {

    public static final class InstanceHolder {
        private static final MerchandisingOfferListAdapter_Factory INSTANCE = new MerchandisingOfferListAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchandisingOfferListAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchandisingOfferListAdapter newInstance() {
        return new MerchandisingOfferListAdapter();
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingOfferListAdapter get() {
        return newInstance();
    }
}
