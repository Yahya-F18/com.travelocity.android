package kotlin;

import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88759r;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;
import zv3.InterfaceC88763v;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw3/i;", "T", "Lbw3/d;", "", "Law3/i;", "flows", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Ljava/lang/Iterable;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "Lxv3/o0;", "scope", "Lzv3/v;", "m", "(Lxv3/o0;)Lzv3/v;", "Lzv3/t;", "", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Ljava/lang/Iterable;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.i */
/* loaded from: classes11.dex */
public final class C7165i<T> extends AbstractC7160d<T> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Iterable<InterfaceC5604i<T>> flows;

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", m123675f = "Merge.kt", m123676l = {92}, m123677m = "invokeSuspend")
    /* renamed from: bw3.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37335d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i<T> f37336e;

        /* renamed from: f */
        public final /* synthetic */ C7180x<T> f37337f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends T> interfaceC5604i, C7180x<T> c7180x, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37336e = interfaceC5604i;
            this.f37337f = c7180x;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37336e, this.f37337f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37335d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<T> interfaceC5604i = this.f37336e;
                C7180x<T> c7180x = this.f37337f;
                this.f37335d = 1;
                if (interfaceC5604i.collect(c7180x, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C7165i(Iterable iterable, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i15 & 2) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 4) != 0 ? -2 : i14, (i15 & 8) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    @Override // kotlin.AbstractC7160d
    /* renamed from: e */
    public Object mo25587e(@NotNull InterfaceC88761t<? super T> interfaceC88761t, @NotNull Continuation<? super Unit> continuation) {
        C7180x c7180x = new C7180x(interfaceC88761t);
        Iterator<InterfaceC5604i<T>> it = this.flows.iterator();
        while (it.hasNext()) {
            C84086k.m264625d(interfaceC88761t, null, null, new a(it.next(), c7180x, null), 3, null);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C7165i(this.flows, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: m */
    public InterfaceC88763v<T> mo25606m(@NotNull InterfaceC84103o0 scope) {
        return C88759r.m278962b(scope, this.context, this.capacity, m30385k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7165i(@NotNull Iterable<? extends InterfaceC5604i<? extends T>> iterable, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(coroutineContext, i14, enumC88742a);
        this.flows = iterable;
    }
}
