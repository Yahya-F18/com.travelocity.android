package androidx.compose.foundation.gestures;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.p019ui.input.nestedscroll.C3262b;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42776y;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001O\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u0011*\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u0011*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u0010*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u00020\u0010*\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u0011*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001b\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010%JC\u0010-\u001a\u00020\u001f2\b\b\u0002\u0010'\u001a\u00020&2'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0*\u0012\u0006\u0012\u0004\u0018\u00010\u00010(¢\u0006\u0002\b+H\u0086@¢\u0006\u0004\b-\u0010.J?\u0010/\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010%J\u0016\u00102\u001a\u00020\u0010*\u00020\u001dH\u0002ø\u0001\u0001¢\u0006\u0004\b2\u0010\u0017J\u0016\u00103\u001a\u00020\u001d*\u00020\u001dH\u0002ø\u0001\u0001¢\u0006\u0004\b3\u0010\u0015J\u001e\u00105\u001a\u00020\u001d*\u00020\u001d2\u0006\u00104\u001a\u00020\u0010H\u0002ø\u0001\u0001¢\u0006\u0004\b5\u00106J&\u0010;\u001a\u00020\u0011*\u0002072\u0006\u00108\u001a\u00020\u00112\u0006\u0010:\u001a\u000209H\u0002ø\u0001\u0001¢\u0006\u0004\b;\u0010<R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\u0002098\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010%\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006Y"}, m122960d2 = {"Landroidx/compose/foundation/gestures/p0;", "", "Landroidx/compose/foundation/gestures/n0;", "scrollableState", "Landroidx/compose/foundation/b1;", "overscrollEffect", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "reverseDirection", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "<init>", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/b1;Landroidx/compose/foundation/gestures/z;Landroidx/compose/foundation/gestures/c0;ZLandroidx/compose/ui/input/nestedscroll/b;)V", "", "Ld1/g;", "B", "(F)J", "x", "(J)J", "A", "(J)F", "t", "(F)F", "u", "scroll", "r", "Ll2/y;", "initialVelocity", "", "q", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "n", "w", "()Z", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/b0;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/b1;ZLandroidx/compose/foundation/gestures/z;Landroidx/compose/ui/input/nestedscroll/b;)Z", "p", "z", "y", "newValue", "D", "(JF)J", "Landroidx/compose/foundation/gestures/h0;", "delta", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "s", "(Landroidx/compose/foundation/gestures/h0;JI)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/gestures/n0;", "b", "Landroidx/compose/foundation/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/gestures/z;", "d", "Landroidx/compose/foundation/gestures/c0;", "e", "Z", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/input/nestedscroll/b;", "g", "I", "latestScrollSource", "h", "Landroidx/compose/foundation/gestures/h0;", "outerStateScope", "androidx/compose/foundation/gestures/p0$c", "i", "Landroidx/compose/foundation/gestures/p0$c;", "nestedScrollScope", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "o", "shouldDispatchOverscroll", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.p0 */
/* loaded from: classes.dex */
public final class C1932p0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1928n0 scrollableState;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC1870b1 overscrollEffect;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1951z flingBehavior;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean reverseDirection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C3262b nestedScrollDispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    public int latestScrollSource = C3266f.INSTANCE.m13870d();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1916h0 outerStateScope = C1922k0.f9377b;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final c nestedScrollScope = new c();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<C21061g, C21061g> performScrollForOverscroll = new e();

    /* compiled from: Scrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollingLogic", m123675f = "Scrollable.kt", m123676l = {769}, m123677m = "doFlingAnimation-QWom1Mo")
    /* renamed from: androidx.compose.foundation.gestures.p0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9572d;

        /* renamed from: e */
        public /* synthetic */ Object f9573e;

        /* renamed from: g */
        public int f9575g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9573e = obj;
            this.f9575g |= Integer.MIN_VALUE;
            return C1932p0.this.m7020n(0L, this);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", m123675f = "Scrollable.kt", m123676l = {782}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.p0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9576d;

        /* renamed from: e */
        public Object f9577e;

        /* renamed from: f */
        public long f9578f;

        /* renamed from: g */
        public int f9579g;

        /* renamed from: h */
        public /* synthetic */ Object f9580h;

        /* renamed from: j */
        public final /* synthetic */ Ref.LongRef f9582j;

        /* renamed from: k */
        public final /* synthetic */ long f9583k;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"androidx/compose/foundation/gestures/p0$b$a", "Landroidx/compose/foundation/gestures/h0;", "", "pixels", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.gestures.p0$b$a */
        public static final class a implements InterfaceC1916h0 {

            /* renamed from: a */
            public final /* synthetic */ C1932p0 f9584a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC1903b0 f9585b;

            public a(C1932p0 c1932p0, InterfaceC1903b0 interfaceC1903b0) {
                this.f9584a = c1932p0;
                this.f9585b = interfaceC1903b0;
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1916h0
            /* renamed from: a */
            public float mo6809a(float pixels) {
                C1932p0 c1932p0 = this.f9584a;
                return c1932p0.m7026t(c1932p0.m7016A(this.f9585b.mo6823a(c1932p0.m7027u(c1932p0.m7017B(pixels)), C3266f.INSTANCE.m13869c())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.LongRef longRef, long j14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9582j = longRef;
            this.f9583k = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C1932p0.this.new b(this.f9582j, this.f9583k, continuation);
            bVar.f9580h = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C1932p0 c1932p0;
            Ref.LongRef longRef;
            long j14;
            C1932p0 c1932p02;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9579g;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(C1932p0.this, (InterfaceC1903b0) this.f9580h);
                c1932p0 = C1932p0.this;
                Ref.LongRef longRef2 = this.f9582j;
                long j15 = this.f9583k;
                InterfaceC1951z interfaceC1951z = c1932p0.flingBehavior;
                long j16 = longRef2.f160327d;
                float fM7026t = c1932p0.m7026t(c1932p0.m7032z(j15));
                this.f9580h = c1932p0;
                this.f9576d = c1932p0;
                this.f9577e = longRef2;
                this.f9578f = j16;
                this.f9579g = 1;
                Object objMo6942a = interfaceC1951z.mo6942a(aVar, fM7026t, this);
                if (objMo6942a == objM68194g) {
                    return objM68194g;
                }
                longRef = longRef2;
                j14 = j16;
                obj = objMo6942a;
                c1932p02 = c1932p0;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j14 = this.f9578f;
                longRef = (Ref.LongRef) this.f9577e;
                c1932p0 = (C1932p0) this.f9576d;
                c1932p02 = (C1932p0) this.f9580h;
                ResultKt.m122984b(obj);
            }
            longRef.f160327d = c1932p0.m7019D(j14, c1932p02.m7026t(((Number) obj).floatValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, m122960d2 = {"androidx/compose/foundation/gestures/p0$c", "Landroidx/compose/foundation/gestures/b0;", "Ld1/g;", "offset", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "b", "(JI)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p0$c */
    public static final class c implements InterfaceC1903b0 {
        public c() {
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1903b0
        /* renamed from: a */
        public long mo6823a(long offset, int source) {
            C1932p0.this.latestScrollSource = source;
            InterfaceC1870b1 interfaceC1870b1 = C1932p0.this.overscrollEffect;
            if (interfaceC1870b1 != null && C1932p0.this.m7021o()) {
                return interfaceC1870b1.mo6719c(offset, C1932p0.this.latestScrollSource, C1932p0.this.performScrollForOverscroll);
            }
            return C1932p0.this.m7025s(C1932p0.this.outerStateScope, offset, source);
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1903b0
        /* renamed from: b */
        public long mo6824b(long offset, int source) {
            return C1932p0.this.m7025s(C1932p0.this.outerStateScope, offset, source);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/y;", "velocity", "<anonymous>", "(Ll2/y;)Ll2/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", m123675f = "Scrollable.kt", m123676l = {745, 748, 751}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.p0$d */
    public static final class d extends SuspendLambda implements Function2<C42776y, Continuation<? super C42776y>, Object> {

        /* renamed from: d */
        public long f9587d;

        /* renamed from: e */
        public int f9588e;

        /* renamed from: f */
        public /* synthetic */ long f9589f;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = C1932p0.this.new d(continuation);
            dVar.f9589f = ((C42776y) obj).getPackedValue();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(C42776y c42776y, Continuation<? super C42776y> continuation) {
            return m7034m(c42776y.getPackedValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r0 != r6) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r6 = du3.C23268a.m68194g()
                int r0 = r13.f9588e
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L35
                if (r0 == r3) goto L2e
                if (r0 == r2) goto L25
                if (r0 != r1) goto L1d
                long r0 = r13.f9587d
                long r2 = r13.f9589f
                kotlin.ResultKt.m122984b(r14)
                r7 = r2
                r3 = r0
                r0 = r14
                goto L88
            L1d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L25:
                long r2 = r13.f9587d
                long r7 = r13.f9589f
                kotlin.ResultKt.m122984b(r14)
                r0 = r14
                goto L68
            L2e:
                long r3 = r13.f9589f
                kotlin.ResultKt.m122984b(r14)
                r0 = r14
                goto L4c
            L35:
                kotlin.ResultKt.m122984b(r14)
                long r7 = r13.f9589f
                androidx.compose.foundation.gestures.p0 r0 = androidx.compose.foundation.gestures.C1932p0.this
                androidx.compose.ui.input.nestedscroll.b r0 = androidx.compose.foundation.gestures.C1932p0.m7005c(r0)
                r13.f9589f = r7
                r13.f9588e = r3
                java.lang.Object r0 = r0.m13839c(r7, r13)
                if (r0 != r6) goto L4b
                goto L87
            L4b:
                r3 = r7
            L4c:
                l2.y r0 = (p396l2.C42776y) r0
                long r7 = r0.getPackedValue()
                long r7 = p396l2.C42776y.m134903k(r3, r7)
                androidx.compose.foundation.gestures.p0 r0 = androidx.compose.foundation.gestures.C1932p0.this
                r13.f9589f = r3
                r13.f9587d = r7
                r13.f9588e = r2
                java.lang.Object r0 = r0.m7020n(r7, r13)
                if (r0 != r6) goto L65
                goto L87
            L65:
                r11 = r7
                r7 = r3
                r2 = r11
            L68:
                l2.y r0 = (p396l2.C42776y) r0
                long r9 = r0.getPackedValue()
                androidx.compose.foundation.gestures.p0 r0 = androidx.compose.foundation.gestures.C1932p0.this
                androidx.compose.ui.input.nestedscroll.b r0 = androidx.compose.foundation.gestures.C1932p0.m7005c(r0)
                long r2 = p396l2.C42776y.m134903k(r2, r9)
                r13.f9589f = r7
                r13.f9587d = r9
                r13.f9588e = r1
                r5 = r13
                r1 = r2
                r3 = r9
                java.lang.Object r0 = r0.m13837a(r1, r3, r5)
                if (r0 != r6) goto L88
            L87:
                return r6
            L88:
                l2.y r0 = (p396l2.C42776y) r0
                long r0 = r0.getPackedValue()
                long r0 = p396l2.C42776y.m134903k(r3, r0)
                long r0 = p396l2.C42776y.m134903k(r7, r0)
                l2.y r0 = p396l2.C42776y.m134894b(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1932p0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: m */
        public final Object m7034m(long j14, Continuation<? super C42776y> continuation) {
            return ((d) create(C42776y.m134894b(j14), continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ld1/g;", "delta", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p0$e */
    public static final class e extends Lambda implements Function1<C21061g, C21061g> {
        public e() {
            super(1);
        }

        /* renamed from: a */
        public final long m7035a(long j14) {
            InterfaceC1916h0 interfaceC1916h0 = C1932p0.this.outerStateScope;
            C1932p0 c1932p0 = C1932p0.this;
            return c1932p0.m7025s(interfaceC1916h0, j14, c1932p0.latestScrollSource);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C21061g invoke(C21061g c21061g) {
            return C21061g.m61887d(m7035a(c21061g.getPackedValue()));
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", m123675f = "Scrollable.kt", m123676l = {Constants.PERMISSION_REQUEST_CALENDAR}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.p0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9592d;

        /* renamed from: e */
        public /* synthetic */ Object f9593e;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> f9595g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC1903b0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9595g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = C1932p0.this.new f(this.f9595g, continuation);
            fVar.f9593e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9592d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1932p0.this.outerStateScope = (InterfaceC1916h0) this.f9593e;
                Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> function2 = this.f9595g;
                c cVar = C1932p0.this.nestedScrollScope;
                this.f9592d = 1;
                if (function2.invoke(cVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1932p0(@NotNull InterfaceC1928n0 interfaceC1928n0, InterfaceC1870b1 interfaceC1870b1, @NotNull InterfaceC1951z interfaceC1951z, @NotNull EnumC1906c0 enumC1906c0, boolean z14, @NotNull C3262b c3262b) {
        this.scrollableState = interfaceC1928n0;
        this.overscrollEffect = interfaceC1870b1;
        this.flingBehavior = interfaceC1951z;
        this.orientation = enumC1906c0;
        this.reverseDirection = z14;
        this.nestedScrollDispatcher = c3262b;
    }

    /* renamed from: A */
    public final float m7016A(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
    }

    /* renamed from: B */
    public final long m7017B(float f14) {
        return f14 == 0.0f ? C21061g.INSTANCE.m61908c() : this.orientation == EnumC1906c0.Horizontal ? C21062h.m61909a(f14, 0.0f) : C21062h.m61909a(0.0f, f14);
    }

    /* renamed from: C */
    public final boolean m7018C(@NotNull InterfaceC1928n0 scrollableState, @NotNull EnumC1906c0 orientation, InterfaceC1870b1 overscrollEffect, boolean reverseDirection, @NotNull InterfaceC1951z flingBehavior, @NotNull C3262b nestedScrollDispatcher) {
        boolean z14;
        boolean z15 = true;
        if (Intrinsics.m123810e(this.scrollableState, scrollableState)) {
            z14 = false;
        } else {
            this.scrollableState = scrollableState;
            z14 = true;
        }
        this.overscrollEffect = overscrollEffect;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z14 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z15 = z14;
        }
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        return z15;
    }

    /* renamed from: D */
    public final long m7019D(long j14, float f14) {
        return this.orientation == EnumC1906c0.Horizontal ? C42776y.m134897e(j14, f14, 0.0f, 2, null) : C42776y.m134897e(j14, 0.0f, f14, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7020n(long r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.C1932p0.a
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.gestures.p0$a r0 = (androidx.compose.foundation.gestures.C1932p0.a) r0
            int r1 = r0.f9575g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9575g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.p0$a r0 = new androidx.compose.foundation.gestures.p0$a
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f9573e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9575g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.f9572d
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            kotlin.ResultKt.m122984b(r13)
            goto L55
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.m122984b(r13)
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef
            r6.<init>()
            r6.f160327d = r11
            androidx.compose.foundation.v0 r13 = androidx.compose.foundation.EnumC2657v0.Default
            androidx.compose.foundation.gestures.p0$b r4 = new androidx.compose.foundation.gestures.p0$b
            r9 = 0
            r5 = r10
            r7 = r11
            r4.<init>(r6, r7, r9)
            r0.f9572d = r6
            r0.f9575g = r3
            java.lang.Object r10 = r5.m7028v(r13, r4, r0)
            if (r10 != r1) goto L54
            return r1
        L54:
            r10 = r6
        L55:
            long r10 = r10.f160327d
            l2.y r10 = p396l2.C42776y.m134894b(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1932p0.m7020n(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o */
    public final boolean m7021o() {
        return this.scrollableState.getCanScrollForward() || this.scrollableState.getCanScrollBackward();
    }

    /* renamed from: p */
    public final boolean m7022p() {
        return this.orientation == EnumC1906c0.Vertical;
    }

    /* renamed from: q */
    public final Object m7023q(long j14, @NotNull Continuation<? super Unit> continuation) {
        long jM7031y = m7031y(j14);
        d dVar = new d(null);
        InterfaceC1870b1 interfaceC1870b1 = this.overscrollEffect;
        if (interfaceC1870b1 == null || !m7021o()) {
            Object objInvoke = dVar.invoke(C42776y.m134894b(jM7031y), continuation);
            return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
        }
        Object objMo6720d = interfaceC1870b1.mo6720d(jM7031y, dVar, continuation);
        return objMo6720d == C23268a.m68194g() ? objMo6720d : Unit.f159932a;
    }

    /* renamed from: r */
    public final long m7024r(long scroll) {
        return this.scrollableState.isScrollInProgress() ? C21061g.INSTANCE.m61908c() : m7017B(m7026t(this.scrollableState.dispatchRawDelta(m7026t(m7016A(scroll)))));
    }

    /* renamed from: s */
    public final long m7025s(InterfaceC1916h0 interfaceC1916h0, long j14, int i14) {
        long jM13840d = this.nestedScrollDispatcher.m13840d(j14, i14);
        long jM61900q = C21061g.m61900q(j14, jM13840d);
        long jM7027u = m7027u(m7017B(interfaceC1916h0.mo6809a(m7016A(m7027u(m7030x(jM61900q))))));
        return C21061g.m61901r(C21061g.m61901r(jM13840d, jM7027u), this.nestedScrollDispatcher.m13838b(jM7027u, C21061g.m61900q(jM61900q, jM7027u), i14));
    }

    /* renamed from: t */
    public final float m7026t(float f14) {
        return this.reverseDirection ? f14 * (-1) : f14;
    }

    /* renamed from: u */
    public final long m7027u(long j14) {
        return this.reverseDirection ? C21061g.m61902s(j14, -1.0f) : j14;
    }

    /* renamed from: v */
    public final Object m7028v(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1903b0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.scrollableState.scroll(enumC2657v0, new f(function2, null), continuation);
        return objScroll == C23268a.m68194g() ? objScroll : Unit.f159932a;
    }

    /* renamed from: w */
    public final boolean m7029w() {
        if (this.scrollableState.isScrollInProgress()) {
            return true;
        }
        InterfaceC1870b1 interfaceC1870b1 = this.overscrollEffect;
        return interfaceC1870b1 != null ? interfaceC1870b1.mo6717a() : false;
    }

    /* renamed from: x */
    public final long m7030x(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C21061g.m61890g(j14, 0.0f, 0.0f, 1, null) : C21061g.m61890g(j14, 0.0f, 0.0f, 2, null);
    }

    /* renamed from: y */
    public final long m7031y(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C42776y.m134897e(j14, 0.0f, 0.0f, 1, null) : C42776y.m134897e(j14, 0.0f, 0.0f, 2, null);
    }

    /* renamed from: z */
    public final float m7032z(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C42776y.m134900h(j14) : C42776y.m134901i(j14);
    }
}
