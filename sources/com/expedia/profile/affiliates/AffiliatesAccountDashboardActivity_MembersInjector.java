package com.expedia.profile.affiliates;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class AffiliatesAccountDashboardActivity_MembersInjector implements InterfaceC53110b<AffiliatesAccountDashboardActivity> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;

    public AffiliatesAccountDashboardActivity_MembersInjector(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        this.affiliateTokenSourceProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<AffiliatesAccountDashboardActivity> create(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        return new AffiliatesAccountDashboardActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectAffiliateTokenSource(AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity, AffiliateTokenSource affiliateTokenSource) {
        affiliatesAccountDashboardActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public void injectMembers(AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity) {
        injectAffiliateTokenSource(affiliatesAccountDashboardActivity, this.affiliateTokenSourceProvider.get());
    }
}
