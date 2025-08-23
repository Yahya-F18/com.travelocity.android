package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.C20875c0;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC7156a;
import kotlin.AbstractC7159c;
import kotlin.C7158b;
import kotlin.InterfaceC7171o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.C84114r;
import xv3.InterfaceC84070g1;
import zv3.EnumC88742a;

/* compiled from: SharedFlow.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010 \n\u0002\b\u0012\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001fB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J-\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u0010\u0016J\u0017\u00100\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b0\u0010\u0016J\u000f\u00101\u001a\u00020\u0017H\u0002¢\u0006\u0004\b1\u0010(J\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\u00172\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J9\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001e2\u0010\u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010\u001e2\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b>\u0010\u0019J\u0017\u0010A\u001a\u00020\u00172\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010G\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\u001aH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0017H\u0002¢\u0006\u0004\bI\u0010(J\u0019\u0010K\u001a\u0004\u0018\u0001052\u0006\u0010J\u001a\u00020\u0003H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010\u0001\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u0001052\u0006\u0010N\u001a\u00020\u001aH\u0002¢\u0006\u0004\bO\u0010PJ\u0018\u0010Q\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\u0003H\u0082@¢\u0006\u0004\bQ\u0010RJ3\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0014\u0010S\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\bT\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010TR\u0016\u0010d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010TR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u001a\u0010l\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bk\u0010(\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u001cR\u0014\u0010q\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010pR\u0014\u0010t\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u001cR\u0014\u0010v\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u001c¨\u0006w"}, m122960d2 = {"Law3/j0;", "T", "Lbw3/a;", "Law3/l0;", "Law3/d0;", "Law3/c;", "Lbw3/o;", "", "replay", "bufferCapacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(IILzv3/a;)V", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "h", "(Ljava/lang/Object;)Z", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "X", "()J", "oldIndex", "", "Lkotlin/coroutines/Continuation;", "W", "(J)[Lkotlin/coroutines/Continuation;", "C", "()Law3/l0;", "size", "D", "(I)[Law3/l0;", "g", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Law3/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "R", "S", "E", "newHead", "B", "(J)V", "", "item", "H", "(Ljava/lang/Object;)V", "curBuffer", "curSize", "newSize", "Q", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "G", "Law3/j0$a;", "emitter", "y", "(Law3/j0$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "V", "(JJJJ)V", "z", "slot", "U", "(Law3/l0;)Ljava/lang/Object;", "(Law3/l0;)J", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "M", "(J)Ljava/lang/Object;", "x", "(Law3/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumesIn", "I", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "i", "j", "Lzv3/a;", "k", "[Ljava/lang/Object;", "buffer", "l", "J", "replayIndex", "m", "minCollectorIndex", "n", "bufferSize", "o", "queueSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "replayCache", "L", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "K", "head", "O", "()I", "replaySize", "P", "totalSize", "bufferEndIndex", "N", "queueEndIndex", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.j0 */
/* loaded from: classes11.dex */
public class C5607j0<T> extends AbstractC7156a<C5611l0> implements InterfaceC5595d0<T>, InterfaceC5592c<T>, InterfaceC7171o<T> {

    /* renamed from: h, reason: from kotlin metadata */
    public final int replay;

    /* renamed from: i, reason: from kotlin metadata */
    public final int bufferCapacity;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final EnumC88742a onBufferOverflow;

    /* renamed from: k, reason: from kotlin metadata */
    public Object[] buffer;

    /* renamed from: l, reason: from kotlin metadata */
    public long replayIndex;

    /* renamed from: m, reason: from kotlin metadata */
    public long minCollectorIndex;

    /* renamed from: n, reason: from kotlin metadata */
    public int bufferSize;

    /* renamed from: o, reason: from kotlin metadata */
    public int queueSize;

    /* compiled from: SharedFlow.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Law3/j0$a;", "Lxv3/g1;", "Law3/j0;", CancelUrlParams.flow, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "value", "Lkotlin/coroutines/Continuation;", "", "cont", "<init>", "(Law3/j0;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "()V", "d", "Law3/j0;", "e", "J", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "g", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.j0$a */
    public static final class a implements InterfaceC84070g1 {

        /* renamed from: d, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final C5607j0<?> flow;

        /* renamed from: e, reason: from kotlin metadata */
        @JvmField
        public long index;

        /* renamed from: f, reason: from kotlin metadata */
        @JvmField
        public final Object value;

        /* renamed from: g, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final Continuation<Unit> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C5607j0<?> c5607j0, long j14, Object obj, @NotNull Continuation<? super Unit> continuation) {
            this.flow = c5607j0;
            this.index = j14;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // xv3.InterfaceC84070g1
        public void dispose() {
            this.flow.m25648y(this);
        }
    }

    /* compiled from: SharedFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.j0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29818a;

        static {
            int[] iArr = new int[EnumC88742a.values().length];
            try {
                iArr[EnumC88742a.f367004d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC88742a.f367006f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC88742a.f367005e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29818a = iArr;
        }
    }

    /* compiled from: SharedFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.SharedFlowImpl", m123675f = "SharedFlow.kt", m123676l = {387, 394, 397}, m123677m = "collect$suspendImpl")
    /* renamed from: aw3.j0$c */
    public static final class c<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f29819d;

        /* renamed from: e */
        public Object f29820e;

        /* renamed from: f */
        public Object f29821f;

        /* renamed from: g */
        public Object f29822g;

        /* renamed from: h */
        public /* synthetic */ Object f29823h;

        /* renamed from: i */
        public final /* synthetic */ C5607j0<T> f29824i;

        /* renamed from: j */
        public int f29825j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5607j0<T> c5607j0, Continuation<? super c> continuation) {
            super(continuation);
            this.f29824i = c5607j0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29823h = obj;
            this.f29825j |= Integer.MIN_VALUE;
            return C5607j0.m25611A(this.f29824i, null, this);
        }
    }

    public C5607j0(int i14, int i15, @NotNull EnumC88742a enumC88742a) {
        this.replay = i14;
        this.bufferCapacity = i15;
        this.onBufferOverflow = enumC88742a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((aw3.C5633w0) r9).m25805a(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <T> java.lang.Object m25611A(aw3.C5607j0<T> r8, aw3.InterfaceC5606j<? super T> r9, kotlin.coroutines.Continuation<?> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5607j0.m25611A(aw3.j0, aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: F */
    public static /* synthetic */ <T> Object m25612F(C5607j0<T> c5607j0, T t14, Continuation<? super Unit> continuation) throws Throwable {
        if (c5607j0.mo25601h(t14)) {
            return Unit.f159932a;
        }
        Object objM25627G = c5607j0.m25627G(t14, continuation);
        return objM25627G == C23268a.m68194g() ? objM25627G : Unit.f159932a;
    }

    /* renamed from: B */
    public final void m25623B(long newHead) {
        AbstractC7159c[] abstractC7159cArr;
        if (this.nCollectors != 0 && (abstractC7159cArr = this.slots) != null) {
            for (AbstractC7159c abstractC7159c : abstractC7159cArr) {
                if (abstractC7159c != null) {
                    C5611l0 c5611l0 = (C5611l0) abstractC7159c;
                    long j14 = c5611l0.index;
                    if (j14 >= 0 && j14 < newHead) {
                        c5611l0.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    @Override // kotlin.AbstractC7156a
    @NotNull
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C5611l0 mo25645f() {
        return new C5611l0();
    }

    @Override // kotlin.AbstractC7156a
    @NotNull
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C5611l0[] mo25646j(int size) {
        return new C5611l0[size];
    }

    /* renamed from: E */
    public final void m25626E() {
        Object[] objArr = this.buffer;
        Intrinsics.m123812g(objArr);
        C5609k0.m25720g(objArr, m25631K(), null);
        this.bufferSize--;
        long jM25631K = m25631K() + 1;
        if (this.replayIndex < jM25631K) {
            this.replayIndex = jM25631K;
        }
        if (this.minCollectorIndex < jM25631K) {
            m25623B(jM25631K);
        }
    }

    /* renamed from: G */
    public final Object m25627G(T t14, Continuation<? super Unit> continuation) throws Throwable {
        C5607j0<T> c5607j0;
        Throwable th4;
        Continuation<Unit>[] continuationArrM25629I;
        a aVar;
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        Continuation<Unit>[] continuationArrM25629I2 = C7158b.f37300a;
        synchronized (this) {
            try {
                if (m25638R(t14)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        c84106p.resumeWith(Result.m122974b(Unit.f159932a));
                        continuationArrM25629I = m25629I(continuationArrM25629I2);
                        aVar = null;
                        c5607j0 = this;
                    } catch (Throwable th5) {
                        th4 = th5;
                        c5607j0 = this;
                        throw th4;
                    }
                } else {
                    c5607j0 = this;
                    try {
                        aVar = new a(c5607j0, m25631K() + m25636P(), t14, c84106p);
                        c5607j0.m25628H(aVar);
                        c5607j0.queueSize++;
                        if (c5607j0.bufferCapacity == 0) {
                            continuationArrM25629I2 = c5607j0.m25629I(continuationArrM25629I2);
                        }
                        continuationArrM25629I = continuationArrM25629I2;
                    } catch (Throwable th6) {
                        th = th6;
                        th4 = th;
                        throw th4;
                    }
                }
                if (aVar != null) {
                    C84114r.m264726a(c84106p, aVar);
                }
                for (Continuation<Unit> continuation2 : continuationArrM25629I) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m122974b(Unit.f159932a));
                    }
                }
                Object objM264711u = c84106p.m264711u();
                if (objM264711u == C23268a.m68194g()) {
                    DebugProbesKt.c(continuation);
                }
                return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
            } catch (Throwable th7) {
                th = th7;
                c5607j0 = this;
            }
        }
    }

    /* renamed from: H */
    public final void m25628H(Object item) {
        int iM25636P = m25636P();
        Object[] objArrM25637Q = this.buffer;
        if (objArrM25637Q == null) {
            objArrM25637Q = m25637Q(null, 0, 2);
        } else if (iM25636P >= objArrM25637Q.length) {
            objArrM25637Q = m25637Q(objArrM25637Q, iM25636P, objArrM25637Q.length * 2);
        }
        C5609k0.m25720g(objArrM25637Q, m25631K() + iM25636P, item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: I */
    public final Continuation<Unit>[] m25629I(Continuation<Unit>[] resumesIn) {
        AbstractC7159c[] abstractC7159cArr;
        C5611l0 c5611l0;
        Continuation<? super Unit> continuation;
        int length = resumesIn.length;
        if (this.nCollectors != 0 && (abstractC7159cArr = this.slots) != null) {
            int length2 = abstractC7159cArr.length;
            int i14 = 0;
            resumesIn = resumesIn;
            while (i14 < length2) {
                AbstractC7159c abstractC7159c = abstractC7159cArr[i14];
                if (abstractC7159c != null && (continuation = (c5611l0 = (C5611l0) abstractC7159c).cont) != null && m25640T(c5611l0) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics.checkNotNullExpressionValue(CopyOf, "copyOf(...)");
                        resumesIn = CopyOf;
                    }
                    resumesIn[length] = continuation;
                    c5611l0.cont = null;
                    length++;
                }
                i14++;
                resumesIn = resumesIn;
            }
        }
        return resumesIn;
    }

    /* renamed from: J */
    public final long m25630J() {
        return m25631K() + this.bufferSize;
    }

    /* renamed from: K */
    public final long m25631K() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    /* renamed from: L */
    public final T m25632L() {
        Object[] objArr = this.buffer;
        Intrinsics.m123812g(objArr);
        return (T) C5609k0.m25719f(objArr, (this.replayIndex + m25635O()) - 1);
    }

    /* renamed from: M */
    public final Object m25633M(long index) {
        Object[] objArr = this.buffer;
        Intrinsics.m123812g(objArr);
        Object objM25719f = C5609k0.m25719f(objArr, index);
        return objM25719f instanceof a ? ((a) objM25719f).value : objM25719f;
    }

    /* renamed from: N */
    public final long m25634N() {
        return m25631K() + this.bufferSize + this.queueSize;
    }

    /* renamed from: O */
    public final int m25635O() {
        return (int) ((m25631K() + this.bufferSize) - this.replayIndex);
    }

    /* renamed from: P */
    public final int m25636P() {
        return this.bufferSize + this.queueSize;
    }

    /* renamed from: Q */
    public final Object[] m25637Q(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer != null) {
            long jM25631K = m25631K();
            for (int i14 = 0; i14 < curSize; i14++) {
                long j14 = i14 + jM25631K;
                C5609k0.m25720g(objArr, j14, C5609k0.m25719f(curBuffer, j14));
            }
        }
        return objArr;
    }

    /* renamed from: R */
    public final boolean m25638R(T value) {
        if (getNCollectors() == 0) {
            return m25639S(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i14 = b.f29818a[this.onBufferOverflow.ordinal()];
            if (i14 == 1) {
                return false;
            }
            if (i14 == 2) {
                return true;
            }
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        m25628H(value);
        int i15 = this.bufferSize + 1;
        this.bufferSize = i15;
        if (i15 > this.bufferCapacity) {
            m25626E();
        }
        if (m25635O() > this.replay) {
            m25642V(this.replayIndex + 1, this.minCollectorIndex, m25630J(), m25634N());
        }
        return true;
    }

    /* renamed from: S */
    public final boolean m25639S(T value) {
        if (this.replay == 0) {
            return true;
        }
        m25628H(value);
        int i14 = this.bufferSize + 1;
        this.bufferSize = i14;
        if (i14 > this.replay) {
            m25626E();
        }
        this.minCollectorIndex = m25631K() + this.bufferSize;
        return true;
    }

    /* renamed from: T */
    public final long m25640T(C5611l0 slot) {
        long j14 = slot.index;
        if (j14 >= m25630J() && (this.bufferCapacity > 0 || j14 > m25631K() || this.queueSize == 0)) {
            return -1L;
        }
        return j14;
    }

    /* renamed from: U */
    public final Object m25641U(C5611l0 slot) {
        Object obj;
        Continuation<Unit>[] continuationArrM25643W = C7158b.f37300a;
        synchronized (this) {
            try {
                long jM25640T = m25640T(slot);
                if (jM25640T < 0) {
                    obj = C5609k0.f29826a;
                } else {
                    long j14 = slot.index;
                    Object objM25633M = m25633M(jM25640T);
                    slot.index = jM25640T + 1;
                    continuationArrM25643W = m25643W(j14);
                    obj = objM25633M;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM25643W) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
        return obj;
    }

    /* renamed from: V */
    public final void m25642V(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jM25631K = m25631K(); jM25631K < jMin; jM25631K++) {
            Object[] objArr = this.buffer;
            Intrinsics.m123812g(objArr);
            C5609k0.m25720g(objArr, jM25631K, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    @NotNull
    /* renamed from: W */
    public final Continuation<Unit>[] m25643W(long oldIndex) {
        long j14;
        long j15;
        long j16;
        AbstractC7159c[] abstractC7159cArr;
        if (oldIndex > this.minCollectorIndex) {
            return C7158b.f37300a;
        }
        long jM25631K = m25631K();
        long j17 = this.bufferSize + jM25631K;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j17++;
        }
        if (this.nCollectors != 0 && (abstractC7159cArr = this.slots) != null) {
            for (AbstractC7159c abstractC7159c : abstractC7159cArr) {
                if (abstractC7159c != null) {
                    long j18 = ((C5611l0) abstractC7159c).index;
                    if (j18 >= 0 && j18 < j17) {
                        j17 = j18;
                    }
                }
            }
        }
        if (j17 <= this.minCollectorIndex) {
            return C7158b.f37300a;
        }
        long jM25630J = m25630J();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jM25630J - j17))) : this.queueSize;
        Continuation<Unit>[] continuationArr = C7158b.f37300a;
        long j19 = this.queueSize + jM25630J;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            Intrinsics.m123812g(objArr);
            j16 = 1;
            long j24 = jM25630J;
            int i14 = 0;
            while (true) {
                if (jM25630J >= j19) {
                    j14 = jM25631K;
                    j15 = j17;
                    jM25630J = j24;
                    break;
                }
                Object objM25719f = C5609k0.m25719f(objArr, jM25630J);
                j14 = jM25631K;
                C20875c0 c20875c0 = C5609k0.f29826a;
                if (objM25719f != c20875c0) {
                    Intrinsics.m123813h(objM25719f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM25719f;
                    int i15 = i14 + 1;
                    j15 = j17;
                    continuationArr[i14] = aVar.cont;
                    C5609k0.m25720g(objArr, jM25630J, c20875c0);
                    C5609k0.m25720g(objArr, j24, aVar.value);
                    long j25 = j24 + 1;
                    if (i15 >= iMin) {
                        jM25630J = j25;
                        break;
                    }
                    i14 = i15;
                    j24 = j25;
                } else {
                    j15 = j17;
                }
                jM25630J++;
                jM25631K = j14;
                j17 = j15;
            }
        } else {
            j14 = jM25631K;
            j15 = j17;
            j16 = 1;
        }
        Continuation<Unit>[] continuationArr2 = continuationArr;
        int i16 = (int) (jM25630J - j14);
        long j26 = getNCollectors() == 0 ? jM25630J : j15;
        long jMax = Math.max(this.replayIndex, jM25630J - Math.min(this.replay, i16));
        if (this.bufferCapacity == 0 && jMax < j19) {
            Object[] objArr2 = this.buffer;
            Intrinsics.m123812g(objArr2);
            if (Intrinsics.m123810e(C5609k0.m25719f(objArr2, jMax), C5609k0.f29826a)) {
                jM25630J += j16;
                jMax += j16;
            }
        }
        m25642V(jMax, j26, jM25630J, j19);
        m25649z();
        return !(continuationArr2.length == 0) ? m25629I(continuationArr2) : continuationArr2;
    }

    /* renamed from: X */
    public final long m25644X() {
        long j14 = this.replayIndex;
        if (j14 < this.minCollectorIndex) {
            this.minCollectorIndex = j14;
        }
        return j14;
    }

    @Override // aw3.InterfaceC5605i0
    @NotNull
    /* renamed from: a */
    public List<T> mo25609a() {
        synchronized (this) {
            int iM25635O = m25635O();
            if (iM25635O == 0) {
                return C41063f.m123527n();
            }
            ArrayList arrayList = new ArrayList(iM25635O);
            Object[] objArr = this.buffer;
            Intrinsics.m123812g(objArr);
            for (int i14 = 0; i14 < iM25635O; i14++) {
                arrayList.add(C5609k0.m25719f(objArr, this.replayIndex + i14));
            }
            return arrayList;
        }
    }

    @Override // kotlin.InterfaceC7171o
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<T> mo25610b(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return C5609k0.m25718e(this, context, capacity, onBufferOverflow);
    }

    @Override // aw3.InterfaceC5605i0, aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<?> continuation) {
        return m25611A(this, interfaceC5606j, continuation);
    }

    @Override // aw3.InterfaceC5595d0, aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        return m25612F(this, t14, continuation);
    }

    @Override // aw3.InterfaceC5595d0
    /* renamed from: g */
    public void mo25600g() throws Throwable {
        C5607j0<T> c5607j0;
        synchronized (this) {
            try {
                c5607j0 = this;
                try {
                    c5607j0.m25642V(m25630J(), this.minCollectorIndex, m25630J(), m25634N());
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                c5607j0 = this;
            }
        }
    }

    @Override // aw3.InterfaceC5595d0
    /* renamed from: h */
    public boolean mo25601h(T value) {
        int i14;
        boolean z14;
        Continuation<Unit>[] continuationArrM25629I = C7158b.f37300a;
        synchronized (this) {
            if (m25638R(value)) {
                continuationArrM25629I = m25629I(continuationArrM25629I);
                z14 = true;
            } else {
                z14 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM25629I) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
        return z14;
    }

    /* renamed from: x */
    public final Object m25647x(C5611l0 c5611l0, Continuation<? super Unit> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        synchronized (this) {
            try {
                if (m25640T(c5611l0) < 0) {
                    c5611l0.cont = c84106p;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    c84106p.resumeWith(Result.m122974b(Unit.f159932a));
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* renamed from: y */
    public final void m25648y(a emitter) {
        synchronized (this) {
            if (emitter.index < m25631K()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics.m123812g(objArr);
            if (C5609k0.m25719f(objArr, emitter.index) != emitter) {
                return;
            }
            C5609k0.m25720g(objArr, emitter.index, C5609k0.f29826a);
            m25649z();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: z */
    public final void m25649z() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.m123812g(objArr);
            while (this.queueSize > 0 && C5609k0.m25719f(objArr, (m25631K() + m25636P()) - 1) == C5609k0.f29826a) {
                this.queueSize--;
                C5609k0.m25720g(objArr, m25631K() + m25636P(), null);
            }
        }
    }
}
