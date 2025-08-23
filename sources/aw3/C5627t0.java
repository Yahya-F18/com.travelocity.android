package aw3;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC7156a;
import kotlin.C7174r;
import kotlin.InterfaceC7171o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: StateFlow.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030!2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u000fR\u0016\u00100\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/R$\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u0010\nR\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u0000048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00108\u001a\b\u0012\u0004\u0012\u00020\u00070\u00078\u0002X\u0082\u0004¨\u00069"}, m122960d2 = {"Law3/t0;", "T", "Lbw3/a;", "Law3/v0;", "Law3/e0;", "Law3/c;", "Lbw3/o;", "", "initialState", "<init>", "(Ljava/lang/Object;)V", "expect", "update", "", "compareAndSet", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "value", "h", "(Ljava/lang/Object;)Z", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "()V", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "()Law3/v0;", "", "size", "", "o", "(I)[Law3/v0;", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lzv3/a;", "onBufferOverflow", "Law3/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "expectedState", "newState", "q", "I", "sequence", "getValue", "()Ljava/lang/Object;", "setValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "replayCache", "_state", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.t0 */
/* loaded from: classes11.dex */
public final class C5627t0<T> extends AbstractC7156a<C5631v0> implements InterfaceC5597e0<T>, InterfaceC5592c<T>, InterfaceC7171o<T> {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29913i = AtomicReferenceFieldUpdater.newUpdater(C5627t0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: h, reason: from kotlin metadata */
    public int sequence;

    /* compiled from: StateFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.StateFlowImpl", m123675f = "StateFlow.kt", m123676l = {389, Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 406}, m123677m = "collect")
    /* renamed from: aw3.t0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f29915d;

        /* renamed from: e */
        public Object f29916e;

        /* renamed from: f */
        public Object f29917f;

        /* renamed from: g */
        public Object f29918g;

        /* renamed from: h */
        public Object f29919h;

        /* renamed from: i */
        public /* synthetic */ Object f29920i;

        /* renamed from: j */
        public final /* synthetic */ C5627t0<T> f29921j;

        /* renamed from: k */
        public int f29922k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5627t0<T> c5627t0, Continuation<? super a> continuation) {
            super(continuation);
            this.f29921j = c5627t0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29920i = obj;
            this.f29922k |= Integer.MIN_VALUE;
            return this.f29921j.collect(null, this);
        }
    }

    public C5627t0(@NotNull Object obj) {
        this._state$volatile = obj;
    }

    @Override // aw3.InterfaceC5605i0
    @NotNull
    /* renamed from: a */
    public List<T> mo25609a() {
        return C41062e.m123518e(getValue());
    }

    @Override // kotlin.InterfaceC7171o
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<T> mo25610b(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return C5629u0.m25787d(this, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00ac, B:52:0x00e6], limit reached: 57 */
    /* JADX WARN: Path cross not found for [B:52:0x00e6, B:35:0x00ac], limit reached: 57 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [bw3.c] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e4 -> B:35:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f6 -> B:35:0x00ac). Please report as a decompilation issue!!! */
    @Override // aw3.InterfaceC5605i0, aw3.InterfaceC5604i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull aw3.InterfaceC5606j<? super T> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5627t0.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // aw3.InterfaceC5597e0
    public boolean compareAndSet(T expect, T update) {
        if (expect == null) {
            expect = (T) C7174r.f37368a;
        }
        if (update == null) {
            update = (T) C7174r.f37368a;
        }
        return m25775q(expect, update);
    }

    @Override // aw3.InterfaceC5595d0, aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        setValue(t14);
        return Unit.f159932a;
    }

    @Override // aw3.InterfaceC5595d0
    /* renamed from: g */
    public void mo25600g() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // aw3.InterfaceC5597e0, aw3.InterfaceC5625s0
    public T getValue() {
        C20875c0 c20875c0 = C7174r.f37368a;
        T t14 = (T) f29913i.get(this);
        if (t14 == c20875c0) {
            return null;
        }
        return t14;
    }

    @Override // aw3.InterfaceC5595d0
    /* renamed from: h */
    public boolean mo25601h(T value) {
        setValue(value);
        return true;
    }

    @Override // kotlin.AbstractC7156a
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C5631v0 mo25645f() {
        return new C5631v0();
    }

    @Override // kotlin.AbstractC7156a
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C5631v0[] mo25646j(int size) {
        return new C5631v0[size];
    }

    /* renamed from: q */
    public final boolean m25775q(Object expectedState, Object newState) {
        int i14;
        C5631v0[] c5631v0ArrM30382m;
        synchronized (this) {
            Object obj = f29913i.get(this);
            if (expectedState != null && !Intrinsics.m123810e(obj, expectedState)) {
                return false;
            }
            if (Intrinsics.m123810e(obj, newState)) {
                return true;
            }
            f29913i.set(this, newState);
            int i15 = this.sequence;
            if ((i15 & 1) != 0) {
                this.sequence = i15 + 2;
                return true;
            }
            int i16 = i15 + 1;
            this.sequence = i16;
            C5631v0[] c5631v0ArrM30382m2 = m30382m();
            Unit unit = Unit.f159932a;
            while (true) {
                C5631v0[] c5631v0Arr = c5631v0ArrM30382m2;
                if (c5631v0Arr != null) {
                    for (C5631v0 c5631v0 : c5631v0Arr) {
                        if (c5631v0 != null) {
                            c5631v0.m25798g();
                        }
                    }
                }
                synchronized (this) {
                    i14 = this.sequence;
                    if (i14 == i16) {
                        this.sequence = i16 + 1;
                        return true;
                    }
                    c5631v0ArrM30382m = m30382m();
                    Unit unit2 = Unit.f159932a;
                }
                c5631v0ArrM30382m2 = c5631v0ArrM30382m;
                i16 = i14;
            }
        }
    }

    @Override // aw3.InterfaceC5597e0
    public void setValue(T t14) {
        if (t14 == null) {
            t14 = (T) C7174r.f37368a;
        }
        m25775q(null, t14);
    }
}
