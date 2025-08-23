package com.expedia.bookings.affiliate;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import kotlin.C36723b4;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AffiliateActivity_MembersInjector implements InterfaceC53110b<AffiliateActivity> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<C36723b4> affiliateViewModelProvider;

    public AffiliateActivity_MembersInjector(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a, InterfaceC83974a<C36723b4> interfaceC83974a2) {
        this.affiliateTokenSourceProvider = interfaceC83974a;
        this.affiliateViewModelProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<AffiliateActivity> create(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a, InterfaceC83974a<C36723b4> interfaceC83974a2) {
        return new AffiliateActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectAffiliateTokenSource(AffiliateActivity affiliateActivity, AffiliateTokenSource affiliateTokenSource) {
        affiliateActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public static void injectAffiliateViewModel(AffiliateActivity affiliateActivity, C36723b4 c36723b4) {
        affiliateActivity.affiliateViewModel = c36723b4;
    }

    public void injectMembers(AffiliateActivity affiliateActivity) {
        injectAffiliateTokenSource(affiliateActivity, this.affiliateTokenSourceProvider.get());
        injectAffiliateViewModel(affiliateActivity, this.affiliateViewModelProvider.get());
    }
}
