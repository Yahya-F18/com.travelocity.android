package com.expedia.bookings.affiliate.affiliateshop;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AffiliateShopActivity_MembersInjector implements InterfaceC53110b<AffiliateShopActivity> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<ShopQualtricsSurveyImpl> shopQualtricsSurveyImplProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AffiliateShopActivity_MembersInjector(InterfaceC83974a<ShopQualtricsSurveyImpl> interfaceC83974a, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.shopQualtricsSurveyImplProvider = interfaceC83974a;
        this.affiliateTokenSourceProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<AffiliateShopActivity> create(InterfaceC83974a<ShopQualtricsSurveyImpl> interfaceC83974a, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new AffiliateShopActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectAffiliateTokenSource(AffiliateShopActivity affiliateShopActivity, AffiliateTokenSource affiliateTokenSource) {
        affiliateShopActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public static void injectShopQualtricsSurveyImpl(AffiliateShopActivity affiliateShopActivity, ShopQualtricsSurveyImpl shopQualtricsSurveyImpl) {
        affiliateShopActivity.shopQualtricsSurveyImpl = shopQualtricsSurveyImpl;
    }

    public static void injectTnLEvaluator(AffiliateShopActivity affiliateShopActivity, TnLEvaluator tnLEvaluator) {
        affiliateShopActivity.tnLEvaluator = tnLEvaluator;
    }

    public void injectMembers(AffiliateShopActivity affiliateShopActivity) {
        injectShopQualtricsSurveyImpl(affiliateShopActivity, this.shopQualtricsSurveyImplProvider.get());
        injectAffiliateTokenSource(affiliateShopActivity, this.affiliateTokenSourceProvider.get());
        injectTnLEvaluator(affiliateShopActivity, this.tnLEvaluatorProvider.get());
    }
}
