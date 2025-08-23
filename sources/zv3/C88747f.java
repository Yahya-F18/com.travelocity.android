package zv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import cw3.C20881f0;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84098n;

/* compiled from: BufferedChannel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001ax\u0010\u0017\u001a\u00020\u0016\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002O\b\u0002\u0010\u0015\u001aI\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#\"\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010,\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)\"\u0014\u00100\u001a\u00020-8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u0014\u00106\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/\"\u0014\u00108\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/\"\u0014\u0010:\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010/\"\u0014\u0010<\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010/\"\u0014\u0010>\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010/\"\u001a\u0010B\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010A\"\u0014\u0010D\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010/\"\u0014\u0010F\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010/\"\u0014\u0010H\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010/\"\u0014\u0010J\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010/\"\u0014\u0010L\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010/\"\u0014\u0010N\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010/\"\u0014\u0010P\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010/¨\u0006Q"}, m122960d2 = {"E", "Lkotlin/reflect/KFunction2;", "", "Lzv3/m;", "y", "()Lkotlin/reflect/KFunction;", "id", "prev", "x", "(JLzv3/m;)Lzv3/m;", "T", "Lxv3/n;", "value", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "", "B", "(Lxv3/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Z", "", "capacity", "A", "(I)J", "counter", "closeStatus", "w", "(JI)J", "pauseEB", Defaults.ABLY_VERSION_PARAM, "(JZ)J", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzv3/m;", "NULL_SEGMENT", "b", "I", "SEGMENT_SIZE", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS", "Lcw3/c0;", "d", "Lcw3/c0;", "BUFFERED", "e", "IN_BUFFER", PhoneLaunchActivity.TAG, "RESUMING_BY_RCV", "g", "RESUMING_BY_EB", "h", "POISONED", "i", "DONE_RCV", "j", "INTERRUPTED_SEND", "k", "INTERRUPTED_RCV", "l", "z", "()Lcw3/c0;", "CHANNEL_CLOSED", "m", "SUSPEND", "n", "SUSPEND_NO_WAITER", "o", "FAILED", "p", "NO_RECEIVE_RESULT", "q", "CLOSE_HANDLER_CLOSED", "r", "CLOSE_HANDLER_INVOKED", "s", "NO_CLOSE_CAUSE", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.f */
/* loaded from: classes11.dex */
public final class C88747f {

    /* renamed from: a */
    @NotNull
    public static final C88754m<Object> f367044a = new C88754m<>(-1, null, null, 0);

    /* renamed from: b */
    @JvmField
    public static final int f367045b = C20881f0.m61063e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* renamed from: c */
    public static final int f367046c = C20881f0.m61063e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", Constants.LX_LAST_PAGE_INDEX, 0, 0, 12, null);

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final C20875c0 f367047d = new C20875c0("BUFFERED");

    /* renamed from: e */
    @NotNull
    public static final C20875c0 f367048e = new C20875c0("SHOULD_BUFFER");

    /* renamed from: f */
    @NotNull
    public static final C20875c0 f367049f = new C20875c0("S_RESUMING_BY_RCV");

    /* renamed from: g */
    @NotNull
    public static final C20875c0 f367050g = new C20875c0("RESUMING_BY_EB");

    /* renamed from: h */
    @NotNull
    public static final C20875c0 f367051h = new C20875c0("POISONED");

    /* renamed from: i */
    @NotNull
    public static final C20875c0 f367052i = new C20875c0("DONE_RCV");

    /* renamed from: j */
    @NotNull
    public static final C20875c0 f367053j = new C20875c0("INTERRUPTED_SEND");

    /* renamed from: k */
    @NotNull
    public static final C20875c0 f367054k = new C20875c0("INTERRUPTED_RCV");

    /* renamed from: l */
    @NotNull
    public static final C20875c0 f367055l = new C20875c0("CHANNEL_CLOSED");

    /* renamed from: m */
    @NotNull
    public static final C20875c0 f367056m = new C20875c0("SUSPEND");

    /* renamed from: n */
    @NotNull
    public static final C20875c0 f367057n = new C20875c0("SUSPEND_NO_WAITER");

    /* renamed from: o */
    @NotNull
    public static final C20875c0 f367058o = new C20875c0("FAILED");

    /* renamed from: p */
    @NotNull
    public static final C20875c0 f367059p = new C20875c0("NO_RECEIVE_RESULT");

    /* renamed from: q */
    @NotNull
    public static final C20875c0 f367060q = new C20875c0("CLOSE_HANDLER_CLOSED");

    /* renamed from: r */
    @NotNull
    public static final C20875c0 f367061r = new C20875c0("CLOSE_HANDLER_INVOKED");

    /* renamed from: s */
    @NotNull
    public static final C20875c0 f367062s = new C20875c0("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.f$a */
    public /* synthetic */ class a<E> extends FunctionReferenceImpl implements Function2<Long, C88754m<E>, C88754m<E>> {

        /* renamed from: d */
        public static final a f367063d = new a();

        public a() {
            super(2, C88747f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l14, Object obj) {
            return m278921r(l14.longValue(), (C88754m) obj);
        }

        /* renamed from: r */
        public final C88754m<E> m278921r(long j14, C88754m<E> c88754m) {
            return C88747f.m278918x(j14, c88754m);
        }
    }

    /* renamed from: A */
    public static final long m278892A(int i14) {
        if (i14 == 0) {
            return 0L;
        }
        if (i14 != Integer.MAX_VALUE) {
            return i14;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public static final <T> boolean m278893B(InterfaceC84098n<? super T> interfaceC84098n, T t14, Function3<? super Throwable, ? super T, ? super CoroutineContext, Unit> function3) {
        Object objMo106813i0 = interfaceC84098n.mo106813i0(t14, null, function3);
        if (objMo106813i0 == null) {
            return false;
        }
        interfaceC84098n.mo106806M(objMo106813i0);
        return true;
    }

    /* renamed from: C */
    public static /* synthetic */ boolean m278894C(InterfaceC84098n interfaceC84098n, Object obj, Function3 function3, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            function3 = null;
        }
        return m278893B(interfaceC84098n, obj, function3);
    }

    /* renamed from: v */
    public static final long m278916v(long j14, boolean z14) {
        return (z14 ? 4611686018427387904L : 0L) + j14;
    }

    /* renamed from: w */
    public static final long m278917w(long j14, int i14) {
        return (i14 << 60) + j14;
    }

    /* renamed from: x */
    public static final <E> C88754m<E> m278918x(long j14, C88754m<E> c88754m) {
        return new C88754m<>(j14, c88754m, c88754m.m278952y(), 0);
    }

    @NotNull
    /* renamed from: y */
    public static final <E> KFunction<C88754m<E>> m278919y() {
        return a.f367063d;
    }

    @NotNull
    /* renamed from: z */
    public static final C20875c0 m278920z() {
        return f367055l;
    }
}
