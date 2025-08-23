package com.expedia.profile.personalinfo;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import ma.InterfaceC46486m0;
import xv3.InterfaceC84103o0;

/* compiled from: GQLFragmentCollector.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GQLFragmentCollectorImpl$collect$1$1$doCollect$2<T> implements InterfaceC5606j {
    final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> $call;
    final /* synthetic */ Ref.IntRef $retry;
    final /* synthetic */ GQLFragmentCollectorImpl this$0;

    /* compiled from: GQLFragmentCollector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$1", m123675f = "GQLFragmentCollector.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$1 */
    public static final class C177111 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GQLFragmentCollectorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177111(GQLFragmentCollectorImpl gQLFragmentCollectorImpl, Continuation<? super C177111> continuation) {
            super(2, continuation);
            this.this$0 = gQLFragmentCollectorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C177111(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = this.this$0.loadingFlow;
                Boolean boolM123669a = Boxing.m123669a(false);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177111) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GQLFragmentCollector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$2", m123675f = "GQLFragmentCollector.kt", m123676l = {52}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$2 */
    public static final class C177122 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GQLFragmentCollectorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177122(GQLFragmentCollectorImpl gQLFragmentCollectorImpl, Continuation<? super C177122> continuation) {
            super(2, continuation);
            this.this$0 = gQLFragmentCollectorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C177122(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = this.this$0.loadingFlow;
                Boolean boolM123669a = Boxing.m123669a(false);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177122) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GQLFragmentCollectorImpl$collect$1$1$doCollect$2(GQLFragmentCollectorImpl gQLFragmentCollectorImpl, Ref.IntRef intRef, Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> function1) {
        this.this$0 = gQLFragmentCollectorImpl;
        this.$retry = intRef;
        this.$call = function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (xv3.C84078i.m264606g(r9, r10, r0) != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
    
        if (xv3.C84078i.m264606g(r9, r10, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c5, code lost:
    
        if (com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.C177101.AnonymousClass1.invokeSuspend$doCollect(r10, r8, r9, r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(com.expedia.bookings.platformfeatures.result.EGResult<? extends ma.InterfaceC46486m0> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1 r0 = (com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1 r0 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 0
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L4d
            if (r2 == r7) goto L45
            if (r2 == r6) goto L41
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            kotlin.ResultKt.m122984b(r10)
            goto Lc8
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            kotlin.ResultKt.m122984b(r10)
            goto Lb1
        L41:
            kotlin.ResultKt.m122984b(r10)
            goto L81
        L45:
            java.lang.Object r8 = r0.L$0
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2 r8 = (com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2) r8
            kotlin.ResultKt.m122984b(r10)
            goto L69
        L4d:
            kotlin.ResultKt.m122984b(r10)
            boolean r10 = r9 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
            if (r10 == 0) goto L84
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r10 = r8.this$0
            com.expedia.bookings.platformfeatures.result.EGResult$Success r9 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r9
            java.lang.Object r9 = r9.getData()
            ma.m0 r9 = (ma.InterfaceC46486m0) r9
            r0.L$0 = r8
            r0.label = r7
            java.lang.Object r9 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$transformFragment(r10, r9, r0)
            if (r9 != r1) goto L69
            goto Lc7
        L69:
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r9 = r8.this$0
            xv3.k0 r9 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$getMainCoroutineDispatcher$p(r9)
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$1 r10 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$1
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r8 = r8.this$0
            r10.<init>(r8, r5)
            r0.L$0 = r5
            r0.label = r6
            java.lang.Object r8 = xv3.C84078i.m264606g(r9, r10, r0)
            if (r8 != r1) goto L81
            goto Lc7
        L81:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        L84:
            boolean r10 = r9 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
            if (r10 == 0) goto Lb4
            kotlin.jvm.internal.Ref$IntRef r10 = r8.$retry
            int r10 = r10.f160326d
            if (r10 < r6) goto Lb4
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r10 = r8.this$0
            com.expedia.profile.utils.ProfileErrorHandler r10 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$getErrorHandler$p(r10)
            com.expedia.bookings.platformfeatures.result.EGResult$Error r9 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r9
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super aw3.i<? extends com.expedia.bookings.platformfeatures.result.EGResult<? extends ma.m0>>>, java.lang.Object> r2 = r8.$call
            r10.handleError(r9, r2)
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r9 = r8.this$0
            xv3.k0 r9 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$getMainCoroutineDispatcher$p(r9)
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$2 r10 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2$2
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r8 = r8.this$0
            r10.<init>(r8, r5)
            r0.label = r4
            java.lang.Object r8 = xv3.C84078i.m264606g(r9, r10, r0)
            if (r8 != r1) goto Lb1
            goto Lc7
        Lb1:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        Lb4:
            kotlin.jvm.internal.Ref$IntRef r9 = r8.$retry
            int r10 = r9.f160326d
            int r10 = r10 + r7
            r9.f160326d = r10
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super aw3.i<? extends com.expedia.bookings.platformfeatures.result.EGResult<? extends ma.m0>>>, java.lang.Object> r10 = r8.$call
            com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r8 = r8.this$0
            r0.label = r3
            java.lang.Object r8 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.C177101.AnonymousClass1.access$invokeSuspend$doCollect(r10, r8, r9, r0)
            if (r8 != r1) goto Lc8
        Lc7:
            return r1
        Lc8:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2.emit(com.expedia.bookings.platformfeatures.result.EGResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // aw3.InterfaceC5606j
    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return emit((EGResult<? extends InterfaceC46486m0>) obj, (Continuation<? super Unit>) continuation);
    }
}
