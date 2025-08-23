package com.expedia.bookingservicing.genericBooking.headsUp.view;

import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.genericBooking.headsUp.p101vm.BookingServicingHeadsUpVm;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import re.BookingServicingClientActionFragment;

/* compiled from: BookingServicingHeadsUpScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreenKt$BookingServicingHeadsUpScreen$2$1$5$1$1 */
/* loaded from: classes5.dex */
public /* synthetic */ class C13068x94a222ed extends FunctionReferenceImpl implements Function1<BookingServicingClientActionFragment, BookingServicingAction> {
    public C13068x94a222ed(Object obj) {
        super(1, obj, BookingServicingHeadsUpVm.class, "handleAction", "handleAction(Lcom/bex/graphqlmodels/fragment/BookingServicingClientActionFragment;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BookingServicingAction invoke(BookingServicingClientActionFragment p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        return ((BookingServicingHeadsUpVm) this.receiver).handleAction(p04);
    }
}
