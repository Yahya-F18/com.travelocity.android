package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84079i0;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001c\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbw3/f;", "S", "T", "Lbw3/d;", "Law3/i;", CancelUrlParams.flow, "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Law3/i;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", "Law3/j;", "collector", "", "q", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/t;", "scope", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "newContext", "p", "(Law3/j;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Law3/i;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.f */
/* loaded from: classes11.dex */
public abstract class AbstractC7162f<S, T> extends AbstractC7160d<T> {

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC5604i<S> flow;

    /* compiled from: ChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Law3/j;", "it", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m123675f = "ChannelFlow.kt", m123676l = {148}, m123677m = "invokeSuspend")
    /* renamed from: bw3.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37312d;

        /* renamed from: e */
        public /* synthetic */ Object f37313e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7162f<S, T> f37314f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7162f<S, T> abstractC7162f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37314f = abstractC7162f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f37314f, continuation);
            aVar.f37313e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37312d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j<? super T> interfaceC5606j = (InterfaceC5606j) this.f37313e;
                AbstractC7162f<S, T> abstractC7162f = this.f37314f;
                this.f37312d = 1;
                if (abstractC7162f.mo30395q(interfaceC5606j, this) == objM68194g) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC7162f(@NotNull InterfaceC5604i<? extends S> interfaceC5604i, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(coroutineContext, i14, enumC88742a);
        this.flow = interfaceC5604i;
    }

    /* renamed from: n */
    public static /* synthetic */ <S, T> Object m30392n(AbstractC7162f<S, T> abstractC7162f, InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
        if (abstractC7162f.capacity == -3) {
            CoroutineContext context = continuation.getContext();
            CoroutineContext coroutineContextM264616j = C84079i0.m264616j(context, abstractC7162f.context);
            if (Intrinsics.m123810e(coroutineContextM264616j, context)) {
                Object objMo30395q = abstractC7162f.mo30395q(interfaceC5606j, continuation);
                return objMo30395q == C23268a.m68194g() ? objMo30395q : Unit.f159932a;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.m123810e(coroutineContextM264616j.get(companion), context.get(companion))) {
                Object objM30394p = abstractC7162f.m30394p(interfaceC5606j, coroutineContextM264616j, continuation);
                return objM30394p == C23268a.m68194g() ? objM30394p : Unit.f159932a;
            }
        }
        Object objCollect = super.collect(interfaceC5606j, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: o */
    public static /* synthetic */ <S, T> Object m30393o(AbstractC7162f<S, T> abstractC7162f, InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
        Object objMo30395q = abstractC7162f.mo30395q(new C7180x(interfaceC88761t), continuation);
        return objMo30395q == C23268a.m68194g() ? objMo30395q : Unit.f159932a;
    }

    @Override // kotlin.AbstractC7160d, aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        return m30392n(this, interfaceC5606j, continuation);
    }

    @Override // kotlin.AbstractC7160d
    /* renamed from: e */
    public Object mo25587e(@NotNull InterfaceC88761t<? super T> interfaceC88761t, @NotNull Continuation<? super Unit> continuation) {
        return m30393o(this, interfaceC88761t, continuation);
    }

    /* renamed from: p */
    public final Object m30394p(InterfaceC5606j<? super T> interfaceC5606j, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
        return C7161e.m30390d(coroutineContext, C7161e.m30391e(interfaceC5606j, continuation.getContext()), null, new a(this, null), continuation, 4, null);
    }

    /* renamed from: q */
    public abstract Object mo30395q(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation);

    @Override // kotlin.AbstractC7160d
    @NotNull
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
