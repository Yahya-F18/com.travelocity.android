package com.expedia.bookingservicing;

import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.shared.p104vm.BookingServicingVm;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BookingServicingFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class BookingServicingFragment$onCreateView$1$1$1$1$1$4 extends FunctionReferenceImpl implements Function2<String, BookingServicingInputs, Unit> {
    public BookingServicingFragment$onCreateView$1$1$1$1$1$4(Object obj) {
        super(2, obj, BookingServicingVm.class, "updateScreenQueryData", "updateScreenQueryData(Ljava/lang/String;Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, BookingServicingInputs bookingServicingInputs) {
        invoke2(str, bookingServicingInputs);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04, BookingServicingInputs bookingServicingInputs) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((BookingServicingVm) this.receiver).updateScreenQueryData(p04, bookingServicingInputs);
    }
}
