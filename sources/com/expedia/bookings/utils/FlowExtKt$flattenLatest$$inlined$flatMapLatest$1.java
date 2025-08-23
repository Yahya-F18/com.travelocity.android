package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.utils.FlowExtKt$flattenLatest$$inlined$flatMapLatest$1", m123675f = "FlowExt.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlowExtKt$flattenLatest$$inlined$flatMapLatest$1<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends T>>, Iterable<? extends InterfaceC5604i<? extends T>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public FlowExtKt$flattenLatest$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super List<? extends T>> interfaceC5606j, Iterable<? extends InterfaceC5604i<? extends T>> iterable, Continuation<? super Unit> continuation) {
        FlowExtKt$flattenLatest$$inlined$flatMapLatest$1 flowExtKt$flattenLatest$$inlined$flatMapLatest$1 = new FlowExtKt$flattenLatest$$inlined$flatMapLatest$1(continuation);
        flowExtKt$flattenLatest$$inlined$flatMapLatest$1.L$0 = interfaceC5606j;
        flowExtKt$flattenLatest$$inlined$flatMapLatest$1.L$1 = iterable;
        return flowExtKt$flattenLatest$$inlined$flatMapLatest$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            InterfaceC5604i[] interfaceC5604iArr = (InterfaceC5604i[]) CollectionsKt.m123352q1((Iterable) this.L$1).toArray(new InterfaceC5604i[0]);
            Intrinsics.m123817l();
            FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1 flowExtKt$flattenLatest$lambda$15$$inlined$combine$1 = new FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1(interfaceC5604iArr);
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, flowExtKt$flattenLatest$lambda$15$$inlined$combine$1, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
        InterfaceC5604i[] interfaceC5604iArr = (InterfaceC5604i[]) CollectionsKt.m123352q1((Iterable) this.L$1).toArray(new InterfaceC5604i[0]);
        Intrinsics.m123817l();
        FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1 flowExtKt$flattenLatest$lambda$15$$inlined$combine$1 = new FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1(interfaceC5604iArr);
        InlineMarker.m123805c(0);
        C5608k.m25712y(interfaceC5606j, flowExtKt$flattenLatest$lambda$15$$inlined$combine$1, this);
        InlineMarker.m123805c(1);
        return Unit.f159932a;
    }
}
