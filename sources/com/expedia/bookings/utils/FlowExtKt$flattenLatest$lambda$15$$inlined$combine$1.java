package com.expedia.bookings.utils;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import java.util.List;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: SafeCollector.common.kt */
@Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 176)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1<T> implements InterfaceC5604i<List<? extends T>> {
    final /* synthetic */ InterfaceC5604i[] $flowArray$inlined;

    /* compiled from: Zip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 176)
    /* renamed from: com.expedia.bookings.utils.FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1$2 */
    public static final class C128652 implements Function0<T[]> {
        final /* synthetic */ InterfaceC5604i[] $flowArray;

        public C128652(InterfaceC5604i[] interfaceC5604iArr) {
            this.$flowArray = interfaceC5604iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T[] invoke() {
            int length = this.$flowArray.length;
            Intrinsics.m123818m(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* compiled from: Zip.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1$3", m123675f = "FlowExt.kt", m123676l = {288}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.utils.FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1$3 */
    public static final class C128663 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends T>>, T[], Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C128663(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super List<? extends T>> interfaceC5606j, T[] tArr, Continuation<? super Unit> continuation) {
            C128663 c128663 = new C128663(continuation);
            c128663.L$0 = interfaceC5606j;
            c128663.L$1 = tArr;
            return c128663.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                List listM123250c1 = ArraysKt___ArraysKt.m123250c1((Object[]) this.L$1);
                this.label = 1;
                if (interfaceC5606j.emit(listM123250c1, this) == objM68194g) {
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
            List listM123250c1 = ArraysKt___ArraysKt.m123250c1((Object[]) this.L$1);
            InlineMarker.m123805c(0);
            interfaceC5606j.emit(listM123250c1, this);
            InlineMarker.m123805c(1);
            return Unit.f159932a;
        }
    }

    public FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1(InterfaceC5604i[] interfaceC5604iArr) {
        this.$flowArray$inlined = interfaceC5604iArr;
    }

    @Override // aw3.InterfaceC5604i
    public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
        InterfaceC5604i[] interfaceC5604iArr = this.$flowArray$inlined;
        Intrinsics.m123817l();
        C128652 c128652 = new C128652(this.$flowArray$inlined);
        Intrinsics.m123817l();
        Object objM30397a = C7166j.m30397a(interfaceC5606j, interfaceC5604iArr, c128652, new C128663(null), continuation);
        return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
    }

    public Object collect$$forInline(InterfaceC5606j interfaceC5606j, Continuation continuation) {
        InlineMarker.m123805c(4);
        new ContinuationImpl(continuation) { // from class: com.expedia.bookings.utils.FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1.this.collect(null, this);
            }
        };
        InlineMarker.m123805c(5);
        InterfaceC5604i[] interfaceC5604iArr = this.$flowArray$inlined;
        Intrinsics.m123817l();
        C128652 c128652 = new C128652(this.$flowArray$inlined);
        Intrinsics.m123817l();
        C128663 c128663 = new C128663(null);
        InlineMarker.m123805c(0);
        C7166j.m30397a(interfaceC5606j, interfaceC5604iArr, c128652, c128663, continuation);
        InlineMarker.m123805c(1);
        return Unit.f159932a;
    }
}
