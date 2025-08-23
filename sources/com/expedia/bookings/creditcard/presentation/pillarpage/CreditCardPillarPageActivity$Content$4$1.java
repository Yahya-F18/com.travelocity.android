package com.expedia.bookings.creditcard.presentation.pillarpage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreditCardPillarPageActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CreditCardPillarPageActivity$Content$4$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CreditCardPillarPageActivity$Content$4$1(Object obj) {
        super(1, obj, CreditCardPillarPageActivity.class, "handleIneligibleBannerInternalLink", "handleIneligibleBannerInternalLink(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((CreditCardPillarPageActivity) this.receiver).handleIneligibleBannerInternalLink(p04);
    }
}
