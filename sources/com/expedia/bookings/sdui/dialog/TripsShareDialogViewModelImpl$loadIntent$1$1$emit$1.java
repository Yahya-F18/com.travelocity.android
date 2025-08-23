package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import s30.TripsCreateInviteResponse;

/* compiled from: TripsShareDialogViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1", m123675f = "TripsShareDialogViewModel.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "emit")
/* loaded from: classes3.dex */
public final class TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TripsShareDialogViewModelImpl.C122891.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1(TripsShareDialogViewModelImpl.C122891.AnonymousClass1<? super T> anonymousClass1, Continuation<? super TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((EGResult<TripsCreateInviteResponse>) null, (Continuation<? super Unit>) this);
    }
}
