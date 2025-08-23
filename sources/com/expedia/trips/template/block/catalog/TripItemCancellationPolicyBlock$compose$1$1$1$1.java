package com.expedia.trips.template.block.catalog;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;

/* compiled from: TripItemCancellationPolicyBlock.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class TripItemCancellationPolicyBlock$compose$1$1$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC80868c, Unit> {
    public TripItemCancellationPolicyBlock$compose$1$1$1$1(Object obj) {
        super(1, obj, InterfaceC80867b.class, "navigate", "navigate(Lcom/eg/shareduicomponents/trips/common/navigation/TripsNavigationAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC80868c interfaceC80868c) {
        invoke2(interfaceC80868c);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC80868c p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((InterfaceC80867b) this.receiver).navigate(p04);
    }
}
