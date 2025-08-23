package com.expedia.bookings.creditcard.presentation.pillarpage;

import com.expedia.bookings.creditcard.utils.OKCCApplicationRouter;
import com.expedia.creditcard.utils.CreditCardInternalLinkRouter;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CreditCardPillarPageActivity_MembersInjector implements InterfaceC53110b<CreditCardPillarPageActivity> {
    private final InterfaceC83974a<OKCCApplicationRouter> applicationRouterProvider;
    private final InterfaceC83974a<CreditCardInternalLinkRouter> internalLinkRouterProvider;

    public CreditCardPillarPageActivity_MembersInjector(InterfaceC83974a<CreditCardInternalLinkRouter> interfaceC83974a, InterfaceC83974a<OKCCApplicationRouter> interfaceC83974a2) {
        this.internalLinkRouterProvider = interfaceC83974a;
        this.applicationRouterProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<CreditCardPillarPageActivity> create(InterfaceC83974a<CreditCardInternalLinkRouter> interfaceC83974a, InterfaceC83974a<OKCCApplicationRouter> interfaceC83974a2) {
        return new CreditCardPillarPageActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectApplicationRouter(CreditCardPillarPageActivity creditCardPillarPageActivity, OKCCApplicationRouter oKCCApplicationRouter) {
        creditCardPillarPageActivity.applicationRouter = oKCCApplicationRouter;
    }

    public static void injectInternalLinkRouter(CreditCardPillarPageActivity creditCardPillarPageActivity, CreditCardInternalLinkRouter creditCardInternalLinkRouter) {
        creditCardPillarPageActivity.internalLinkRouter = creditCardInternalLinkRouter;
    }

    public void injectMembers(CreditCardPillarPageActivity creditCardPillarPageActivity) {
        injectInternalLinkRouter(creditCardPillarPageActivity, this.internalLinkRouterProvider.get());
        injectApplicationRouter(creditCardPillarPageActivity, this.applicationRouterProvider.get());
    }
}
