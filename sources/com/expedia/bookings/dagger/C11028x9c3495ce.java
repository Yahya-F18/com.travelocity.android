package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.creditcard.analytics.performance.CreditCardPillarPageKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCreditCardPillarPageKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11028x9c3495ce implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<CreditCardPillarPageKeyComponents> creditCardPillarPageKeyComponentsProvider;

    public C11028x9c3495ce(InterfaceC83974a<CreditCardPillarPageKeyComponents> interfaceC83974a) {
        this.creditCardPillarPageKeyComponentsProvider = interfaceC83974a;
    }

    public static C11028x9c3495ce create(InterfaceC83974a<CreditCardPillarPageKeyComponents> interfaceC83974a) {
        return new C11028x9c3495ce(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideCreditCardPillarPageKeyComponents(CreditCardPillarPageKeyComponents creditCardPillarPageKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCreditCardPillarPageKeyComponents(creditCardPillarPageKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCreditCardPillarPageKeyComponents(this.creditCardPillarPageKeyComponentsProvider.get());
    }
}
