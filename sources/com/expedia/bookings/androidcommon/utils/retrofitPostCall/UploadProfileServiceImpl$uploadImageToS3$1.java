package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadProfileServiceImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl", m123675f = "UploadProfileServiceImpl.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "uploadImageToS3-yxL6bBk")
/* loaded from: classes3.dex */
public final class UploadProfileServiceImpl$uploadImageToS3$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UploadProfileServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadProfileServiceImpl$uploadImageToS3$1(UploadProfileServiceImpl uploadProfileServiceImpl, Continuation<? super UploadProfileServiceImpl$uploadImageToS3$1> continuation) {
        super(continuation);
        this.this$0 = uploadProfileServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279875uploadImageToS3yxL6bBk = this.this$0.mo279875uploadImageToS3yxL6bBk(null, null, null, null, this);
        return objMo279875uploadImageToS3yxL6bBk == C23268a.m68194g() ? objMo279875uploadImageToS3yxL6bBk : Result.m122973a(objMo279875uploadImageToS3yxL6bBk);
    }
}
