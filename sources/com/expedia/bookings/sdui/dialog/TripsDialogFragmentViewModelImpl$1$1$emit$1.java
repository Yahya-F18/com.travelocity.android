package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: TripsDialogFragmentViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1", m123675f = "TripsDialogFragmentViewModel.kt", m123676l = {69, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 71, 72, 73, 76}, m123677m = "emit")
/* loaded from: classes3.dex */
public final class TripsDialogFragmentViewModelImpl$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TripsDialogFragmentViewModelImpl.C122831.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripsDialogFragmentViewModelImpl$1$1$emit$1(TripsDialogFragmentViewModelImpl.C122831.AnonymousClass1<? super T> anonymousClass1, Continuation<? super TripsDialogFragmentViewModelImpl$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((TripsDialogButtonAction) null, (Continuation<? super Unit>) this);
    }
}
