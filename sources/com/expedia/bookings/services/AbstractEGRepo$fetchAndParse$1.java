package com.expedia.bookings.services;

import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.AbstractEGRepo", m123675f = "EGRepo.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "fetchAndParse-gIAlu-s")
/* loaded from: classes5.dex */
public final class AbstractEGRepo$fetchAndParse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractEGRepo<P, R, T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEGRepo$fetchAndParse$1(AbstractEGRepo<P, R, T> abstractEGRepo, Continuation<? super AbstractEGRepo$fetchAndParse$1> continuation) {
        super(continuation);
        this.this$0 = abstractEGRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM279908fetchAndParsegIAlus = this.this$0.m279908fetchAndParsegIAlus(null, this);
        return objM279908fetchAndParsegIAlus == C23268a.m68194g() ? objM279908fetchAndParsegIAlus : Result.m122973a(objM279908fetchAndParsegIAlus);
    }
}
