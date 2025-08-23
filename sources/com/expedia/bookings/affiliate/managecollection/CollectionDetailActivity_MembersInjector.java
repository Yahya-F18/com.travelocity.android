package com.expedia.bookings.affiliate.managecollection;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class CollectionDetailActivity_MembersInjector implements InterfaceC53110b<CollectionDetailActivity> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;

    public CollectionDetailActivity_MembersInjector(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        this.affiliateTokenSourceProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CollectionDetailActivity> create(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        return new CollectionDetailActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectAffiliateTokenSource(CollectionDetailActivity collectionDetailActivity, AffiliateTokenSource affiliateTokenSource) {
        collectionDetailActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public void injectMembers(CollectionDetailActivity collectionDetailActivity) {
        injectAffiliateTokenSource(collectionDetailActivity, this.affiliateTokenSourceProvider.get());
    }
}
