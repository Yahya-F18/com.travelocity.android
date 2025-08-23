package com.expedia.bookings.affiliate.managecollection;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class CollectionListActivity_MembersInjector implements InterfaceC53110b<CollectionListActivity> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;

    public CollectionListActivity_MembersInjector(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        this.affiliateTokenSourceProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CollectionListActivity> create(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        return new CollectionListActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectAffiliateTokenSource(CollectionListActivity collectionListActivity, AffiliateTokenSource affiliateTokenSource) {
        collectionListActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public void injectMembers(CollectionListActivity collectionListActivity) {
        injectAffiliateTokenSource(collectionListActivity, this.affiliateTokenSourceProvider.get());
    }
}
