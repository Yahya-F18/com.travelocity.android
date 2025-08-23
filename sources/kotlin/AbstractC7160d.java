package kotlin;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.C84119s0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;
import zv3.C88759r;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;
import zv3.InterfaceC88763v;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H¤@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001d\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R6\u0010,\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140(\u0012\u0006\u0012\u0004\u0018\u00010)0'8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lbw3/d;", "T", "Lbw3/o;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", "Law3/i;", "j", "()Law3/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "Lzv3/t;", "scope", "", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/o0;", "Lzv3/v;", "m", "(Lxv3/o0;)Lzv3/v;", "Law3/j;", "collector", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "toString", "d", "Lkotlin/coroutines/CoroutineContext;", "I", "Lzv3/a;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "k", "()Lkotlin/jvm/functions/Function2;", "collectToFun", "l", "()I", "produceCapacity", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.d */
/* loaded from: classes11.dex */
public abstract class AbstractC7160d<T> implements InterfaceC7171o<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final CoroutineContext context;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final int capacity;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final EnumC88742a onBufferOverflow;

    /* compiled from: ChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m123675f = "ChannelFlow.kt", m123676l = {119}, m123677m = "invokeSuspend")
    /* renamed from: bw3.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37304d;

        /* renamed from: e */
        public /* synthetic */ Object f37305e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5606j<T> f37306f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7160d<T> f37307g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5606j<? super T> interfaceC5606j, AbstractC7160d<T> abstractC7160d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37306f = interfaceC5606j;
            this.f37307g = abstractC7160d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f37306f, this.f37307g, continuation);
            aVar.f37305e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37304d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f37305e;
                InterfaceC5606j<T> interfaceC5606j = this.f37306f;
                InterfaceC88763v<T> interfaceC88763vMo25606m = this.f37307g.mo25606m(interfaceC84103o0);
                this.f37304d = 1;
                if (C5608k.m25713z(interfaceC5606j, interfaceC88763vMo25606m, this) == objM68194g) {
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

    /* compiled from: ChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lzv3/t;", "it", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m123675f = "ChannelFlow.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: bw3.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37308d;

        /* renamed from: e */
        public /* synthetic */ Object f37309e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7160d<T> f37310f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7160d<T> abstractC7160d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f37310f = abstractC7160d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f37310f, continuation);
            bVar.f37309e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37308d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t<? super T> interfaceC88761t = (InterfaceC88761t) this.f37309e;
                AbstractC7160d<T> abstractC7160d = this.f37310f;
                this.f37308d = 1;
                if (abstractC7160d.mo25587e(interfaceC88761t, this) == objM68194g) {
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
        public final Object invoke(InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractC7160d(@NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        this.context = coroutineContext;
        this.capacity = i14;
        this.onBufferOverflow = enumC88742a;
    }

    /* renamed from: d */
    public static /* synthetic */ <T> Object m30384d(AbstractC7160d<T> abstractC7160d, InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(interfaceC5606j, abstractC7160d, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // kotlin.InterfaceC7171o
    @org.jetbrains.annotations.NotNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public aw3.InterfaceC5604i<T> mo25610b(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r2, int r3, @org.jetbrains.annotations.NotNull zv3.EnumC88742a r4) {
        /*
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.context
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            zv3.a r0 = zv3.EnumC88742a.f367004d
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.capacity
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r3 = r3 + r4
            if (r3 < 0) goto L20
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            zv3.a r4 = r1.onBufferOverflow
        L25:
            kotlin.coroutines.CoroutineContext r0 = r1.context
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.capacity
            if (r3 != r0) goto L36
            zv3.a r0 = r1.onBufferOverflow
            if (r4 != r0) goto L36
            return r1
        L36:
            bw3.d r1 = r1.mo25588f(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC7160d.mo25610b(kotlin.coroutines.CoroutineContext, int, zv3.a):aw3.i");
    }

    /* renamed from: c */
    public String mo25604c() {
        return null;
    }

    @Override // aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        return m30384d(this, interfaceC5606j, continuation);
    }

    /* renamed from: e */
    public abstract Object mo25587e(@NotNull InterfaceC88761t<? super T> interfaceC88761t, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    /* renamed from: f */
    public abstract AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow);

    /* renamed from: j */
    public InterfaceC5604i<T> mo25605j() {
        return null;
    }

    @NotNull
    /* renamed from: k */
    public final Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> m30385k() {
        return new b(this, null);
    }

    /* renamed from: l */
    public final int m30386l() {
        int i14 = this.capacity;
        if (i14 == -3) {
            return -2;
        }
        return i14;
    }

    @NotNull
    /* renamed from: m */
    public InterfaceC88763v<T> mo25606m(@NotNull InterfaceC84103o0 scope) {
        return C88759r.m278965e(scope, this.context, m30386l(), this.onBufferOverflow, EnumC84111q0.f346805f, null, m30385k(), 16, null);
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo25604c = mo25604c();
        if (strMo25604c != null) {
            arrayList.add(strMo25604c);
        }
        if (this.context != EmptyCoroutineContext.f160155d) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != EnumC88742a.f367004d) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return C84119s0.m264733a(this) + '[' + CollectionsKt.m123302E0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
