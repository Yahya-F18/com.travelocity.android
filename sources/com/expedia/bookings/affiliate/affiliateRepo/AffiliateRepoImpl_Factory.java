package com.expedia.bookings.affiliate.affiliateRepo;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.C36723b4;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AffiliateRepoImpl_Factory implements InterfaceC86007c<AffiliateRepoImpl> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<C36723b4> affiliateViewModelProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;

    public AffiliateRepoImpl_Factory(InterfaceC83974a<C36723b4> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.affiliateViewModelProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.affiliateTokenSourceProvider = interfaceC83974a3;
        this.tnlTestEvaluatorProvider = interfaceC83974a4;
    }

    public static AffiliateRepoImpl_Factory create(InterfaceC83974a<C36723b4> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new AffiliateRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AffiliateRepoImpl newInstance(C36723b4 c36723b4, BexApiContextInputProvider bexApiContextInputProvider, AffiliateTokenSource affiliateTokenSource, TnLEvaluator tnLEvaluator) {
        return new AffiliateRepoImpl(c36723b4, bexApiContextInputProvider, affiliateTokenSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateRepoImpl get() {
        return newInstance(this.affiliateViewModelProvider.get(), this.contextInputProvider.get(), this.affiliateTokenSourceProvider.get(), this.tnlTestEvaluatorProvider.get());
    }
}
