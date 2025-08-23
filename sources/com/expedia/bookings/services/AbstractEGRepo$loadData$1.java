package com.expedia.bookings.services;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.AbstractEGRepo", m123675f = "EGRepo.kt", m123676l = {19}, m123677m = "loadData-gIAlu-s$suspendImpl")
/* loaded from: classes5.dex */
public final class AbstractEGRepo$loadData$1<P, R extends InterfaceC46502u0.a, T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractEGRepo<P, R, T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEGRepo$loadData$1(AbstractEGRepo<P, R, T> abstractEGRepo, Continuation<? super AbstractEGRepo$loadData$1> continuation) {
        super(continuation);
        this.this$0 = abstractEGRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM279909loadDatagIAlus$suspendImpl = AbstractEGRepo.m279909loadDatagIAlus$suspendImpl(this.this$0, null, this);
        return objM279909loadDatagIAlus$suspendImpl == C23268a.m68194g() ? objM279909loadDatagIAlus$suspendImpl : Result.m122973a(objM279909loadDatagIAlus$suspendImpl);
    }
}
