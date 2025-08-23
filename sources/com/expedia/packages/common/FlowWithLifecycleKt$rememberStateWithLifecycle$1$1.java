package com.expedia.packages.common;

import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import kotlin.InterfaceC53492s1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: FlowWithLifecycle.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ln0/s1;", "", "<anonymous>", "(Ln0/s1;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.common.FlowWithLifecycleKt$rememberStateWithLifecycle$1$1", m123675f = "FlowWithLifecycle.kt", m123676l = {57}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class FlowWithLifecycleKt$rememberStateWithLifecycle$1$1<T> extends SuspendLambda implements Function2<InterfaceC53492s1<T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC4126q $lifecycle;
    final /* synthetic */ AbstractC4126q.b $minActiveState;
    final /* synthetic */ InterfaceC5625s0<T> $stateFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: FlowWithLifecycle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.FlowWithLifecycleKt$rememberStateWithLifecycle$1$1$1", m123675f = "FlowWithLifecycle.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.common.FlowWithLifecycleKt$rememberStateWithLifecycle$1$1$1 */
    public static final class C164661 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC53492s1<T> $$this$produceState;
        final /* synthetic */ InterfaceC5625s0<T> $stateFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C164661(InterfaceC5625s0<? extends T> interfaceC5625s0, InterfaceC53492s1<T> interfaceC53492s1, Continuation<? super C164661> continuation) {
            super(2, continuation);
            this.$stateFlow = interfaceC5625s0;
            this.$$this$produceState = interfaceC53492s1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C164661(this.$stateFlow, this.$$this$produceState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<T> interfaceC5625s0 = this.$stateFlow;
                final InterfaceC53492s1<T> interfaceC53492s1 = this.$$this$produceState;
                InterfaceC5606j<? super T> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.common.FlowWithLifecycleKt.rememberStateWithLifecycle.1.1.1.1
                    @Override // aw3.InterfaceC5606j
                    public final Object emit(T t14, Continuation<? super Unit> continuation) {
                        interfaceC53492s1.setValue(t14);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164661) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowWithLifecycleKt$rememberStateWithLifecycle$1$1(AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, InterfaceC5625s0<? extends T> interfaceC5625s0, Continuation<? super FlowWithLifecycleKt$rememberStateWithLifecycle$1$1> continuation) {
        super(2, continuation);
        this.$lifecycle = abstractC4126q;
        this.$minActiveState = bVar;
        this.$stateFlow = interfaceC5625s0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowWithLifecycleKt$rememberStateWithLifecycle$1$1 flowWithLifecycleKt$rememberStateWithLifecycle$1$1 = new FlowWithLifecycleKt$rememberStateWithLifecycle$1$1(this.$lifecycle, this.$minActiveState, this.$stateFlow, continuation);
        flowWithLifecycleKt$rememberStateWithLifecycle$1$1.L$0 = obj;
        return flowWithLifecycleKt$rememberStateWithLifecycle$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC53492s1 interfaceC53492s1 = (InterfaceC53492s1) this.L$0;
            AbstractC4126q abstractC4126q = this.$lifecycle;
            AbstractC4126q.b bVar = this.$minActiveState;
            C164661 c164661 = new C164661(this.$stateFlow, interfaceC53492s1, null);
            this.label = 1;
            if (C4124p0.m18741a(abstractC4126q, bVar, c164661, this) == objM68194g) {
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
    public final Object invoke(InterfaceC53492s1<T> interfaceC53492s1, Continuation<? super Unit> continuation) {
        return ((FlowWithLifecycleKt$rememberStateWithLifecycle$1$1) create(interfaceC53492s1, continuation)).invokeSuspend(Unit.f159932a);
    }
}
