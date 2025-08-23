package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: TripsDialogFragmentViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2", m123675f = "TripsDialogFragmentViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "emit")
/* loaded from: classes3.dex */
public final class TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TripsDialogFragmentViewModelImpl.C122872<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1(TripsDialogFragmentViewModelImpl.C122872<? super T> c122872, Continuation<? super TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c122872;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((EGResult<SDUITripsView>) null, (Continuation<? super Unit>) this);
    }
}
