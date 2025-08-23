package kotlin;

import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import cw3.C20889j0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R0\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbw3/a0;", "T", "Law3/j;", "downstream", "Lkotlin/coroutines/CoroutineContext;", "emitContext", "<init>", "(Law3/j;Lkotlin/coroutines/CoroutineContext;)V", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Lkotlin/coroutines/CoroutineContext;", "", "e", "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "emitRef", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.a0 */
/* loaded from: classes11.dex */
public final class C7157a0<T> implements InterfaceC5606j<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext emitContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object countOrElement;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, Continuation<? super Unit>, Object> emitRef;

    /* compiled from: ChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, m122960d2 = {"<anonymous>", "", "T", "it"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m123675f = "ChannelFlow.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
    /* renamed from: bw3.a0$a */
    public static final class a extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37297d;

        /* renamed from: e */
        public /* synthetic */ Object f37298e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5606j<T> f37299f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37299f = interfaceC5606j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f37299f, continuation);
            aVar.f37298e = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37297d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Object obj2 = this.f37298e;
                InterfaceC5606j<T> interfaceC5606j = this.f37299f;
                this.f37297d = 1;
                if (interfaceC5606j.emit(obj2, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t14, Continuation<? super Unit> continuation) {
            return ((a) create(t14, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C7157a0(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull CoroutineContext coroutineContext) {
        this.emitContext = coroutineContext;
        this.countOrElement = C20889j0.m61097g(coroutineContext);
        this.emitRef = new a(interfaceC5606j, null);
    }

    @Override // aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        Object objM30389c = C7161e.m30389c(this.emitContext, t14, this.countOrElement, this.emitRef, continuation);
        return objM30389c == C23268a.m68194g() ? objM30389c : Unit.f159932a;
    }
}
