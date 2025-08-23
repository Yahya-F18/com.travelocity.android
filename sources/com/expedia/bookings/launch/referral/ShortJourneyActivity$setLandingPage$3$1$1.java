package com.expedia.bookings.launch.referral;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ShortJourneyActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ShortJourneyActivity$setLandingPage$3$1$1 extends FunctionReferenceImpl implements Function1<NextPageType, Unit> {
    public ShortJourneyActivity$setLandingPage$3$1$1(Object obj) {
        super(1, obj, ShortJourneyActivity.class, "handleNextPageNavigation", "handleNextPageNavigation(Lcom/expedia/bookings/launch/referral/NextPageType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NextPageType nextPageType) {
        invoke2(nextPageType);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NextPageType nextPageType) {
        ((ShortJourneyActivity) this.receiver).handleNextPageNavigation(nextPageType);
    }
}
