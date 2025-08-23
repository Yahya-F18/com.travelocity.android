package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Add missing generic type declarations: [P, T] */
/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.utils.SubjectInteractor$special$$inlined$flatMapLatest$1", m123675f = "NetworkInteractor.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SubjectInteractor$special$$inlined$flatMapLatest$1<P, T> extends SuspendLambda implements Function3<InterfaceC5606j<? super T>, P, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SubjectInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, SubjectInteractor subjectInteractor) {
        super(3, continuation);
        this.this$0 = subjectInteractor;
    }

    public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, P p14, Continuation<? super Unit> continuation) {
        SubjectInteractor$special$$inlined$flatMapLatest$1 subjectInteractor$special$$inlined$flatMapLatest$1 = new SubjectInteractor$special$$inlined$flatMapLatest$1(continuation, this.this$0);
        subjectInteractor$special$$inlined$flatMapLatest$1.L$0 = interfaceC5606j;
        subjectInteractor$special$$inlined$flatMapLatest$1.L$1 = p14;
        return subjectInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            InterfaceC5604i interfaceC5604iCreateObservable = this.this$0.createObservable(this.L$1);
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, interfaceC5604iCreateObservable, this) == objM68194g) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Continuation<? super Unit> continuation) {
        return invoke((InterfaceC5606j) obj, (InterfaceC5606j<? super T>) obj2, continuation);
    }
}
