package com.expedia.creditcard.application.presentation;

import cu1.InterfaceC20688b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreditCardApplicationActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class CreditCardApplicationActivity$Content$2$1 extends FunctionReferenceImpl implements Function1<InterfaceC20688b, Unit> {
    public CreditCardApplicationActivity$Content$2$1(Object obj) {
        super(1, obj, CreditCardApplicationViewModel.class, "onNavigationEvent", "onNavigationEvent$credit_card_release(Lcom/eg/shareduicomponents/creditcard/models/actions/CreditCardApplicationNavigationEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC20688b interfaceC20688b) {
        invoke2(interfaceC20688b);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC20688b p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((CreditCardApplicationViewModel) this.receiver).onNavigationEvent$credit_card_release(p04);
    }
}
