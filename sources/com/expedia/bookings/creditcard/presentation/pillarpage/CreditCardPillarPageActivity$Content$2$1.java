package com.expedia.bookings.creditcard.presentation.pillarpage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import md0.pa0;

/* compiled from: CreditCardPillarPageActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CreditCardPillarPageActivity$Content$2$1 extends FunctionReferenceImpl implements Function2<String, pa0, Unit> {
    public CreditCardPillarPageActivity$Content$2$1(Object obj) {
        super(2, obj, CreditCardPillarPageViewModel.class, "onCheckNow", "onCheckNow(Ljava/lang/String;Lcom/bex/graphqlmodels/type/CreditCardType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, pa0 pa0Var) {
        invoke2(str, pa0Var);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04, pa0 p14) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        Intrinsics.checkNotNullParameter(p14, "p1");
        ((CreditCardPillarPageViewModel) this.receiver).onCheckNow(p04, p14);
    }
}
