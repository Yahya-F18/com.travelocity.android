package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view;

import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm.CancelHeadsUpVm;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import re.BookingServicingClientActionFragment;

/* compiled from: CancelHeadsUpScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class CancelHeadsUpScreenKt$CancelHeadsUpScreen$2$1$1$1$1 extends FunctionReferenceImpl implements Function1<BookingServicingClientActionFragment, BookingServicingAction> {
    public CancelHeadsUpScreenKt$CancelHeadsUpScreen$2$1$1$1$1(Object obj) {
        super(1, obj, CancelHeadsUpVm.class, "handleAction", "handleAction(Lcom/bex/graphqlmodels/fragment/BookingServicingClientActionFragment;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BookingServicingAction invoke(BookingServicingClientActionFragment p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        return ((CancelHeadsUpVm) this.receiver).handleAction(p04);
    }
}
