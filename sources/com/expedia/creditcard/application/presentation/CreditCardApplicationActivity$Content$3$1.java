package com.expedia.creditcard.application.presentation;

import bu1.CreditCardApplicationData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreditCardApplicationActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class CreditCardApplicationActivity$Content$3$1 extends FunctionReferenceImpl implements Function1<CreditCardApplicationData, Unit> {
    public CreditCardApplicationActivity$Content$3$1(Object obj) {
        super(1, obj, CreditCardApplicationViewModel.class, "setApplicationData", "setApplicationData$credit_card_release(Lcom/eg/shareduicomponents/creditcard/models/CreditCardApplicationData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CreditCardApplicationData creditCardApplicationData) {
        invoke2(creditCardApplicationData);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CreditCardApplicationData p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((CreditCardApplicationViewModel) this.receiver).setApplicationData$credit_card_release(p04);
    }
}
