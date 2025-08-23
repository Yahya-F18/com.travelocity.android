package p804z9;

import androidx.compose.foundation.C2659w0;
import com.airbnb.lottie.C8619h;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C53515y0;
import kotlin.C76953t0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.C84056d2;
import xv3.C84078i;
import xv3.C84097m2;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: LottieAnimatable.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0018\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019Jo\u0010$\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010%R+\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010\u0016\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R+\u0010\u001a\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001c8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010\u001b\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010'\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0015R+\u0010#\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010'\u001a\u0004\b?\u0010)\"\u0004\b@\u0010+R\u001b\u0010D\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010=R/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000e8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010'\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010M\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010'\u001a\u0004\bK\u0010=\"\u0004\bL\u0010\u0015R+\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010'\u001a\u0004\bN\u0010=\"\u0004\bO\u0010\u0015R+\u0010T\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010'\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001b\u0010W\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010B\u001a\u0004\bV\u0010=R\u001b\u0010X\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b5\u0010B\u001a\u0004\b,\u0010)R\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006`"}, m122960d2 = {"Lz9/c;", "Lz9/b;", "<init>", "()V", "", "iterations", "", "I", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameNanos", "O", "(IJ)Z", "", "Lcom/airbnb/lottie/h;", "composition", "P", "(FLcom/airbnb/lottie/h;)F", "progress", "", "b0", "(F)V", "iteration", "resetLastFrameNanos", "u", "(Lcom/airbnb/lottie/h;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reverseOnRepeat", "speed", "Lz9/h;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lz9/g;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "d", "(Lcom/airbnb/lottie/h;IIZFLz9/h;FZLz9/g;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "Ln0/i1;", "isPlaying", "()Z", "V", "(Z)V", "e", "t", "()I", "S", "(I)V", PhoneLaunchActivity.TAG, "i", "T", "g", "q", "Y", "h", "w", "()Lz9/h;", "Q", "(Lz9/h;)V", "j", "()F", "Z", "N", "a0", "k", "Ln0/d3;", "K", "frameSpeed", "l", "o", "()Lcom/airbnb/lottie/h;", "R", "(Lcom/airbnb/lottie/h;)V", "m", "M", "X", "progressRaw", "n", "W", "L", "()J", "U", "(J)V", "lastFrameNanos", "p", "J", "endProgress", "isAtEnd", "Landroidx/compose/foundation/w0;", "r", "Landroidx/compose/foundation/w0;", "mutex", "getValue", "()Ljava/lang/Float;", "value", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.c */
/* loaded from: classes12.dex */
public final class C86934c implements InterfaceC86933b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isPlaying;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 iteration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 iterations;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 reverseOnRepeat;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 clipSpec;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 speed;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 useCompositionFrameRate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 frameSpeed;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 composition;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 progressRaw;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 progress;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 lastFrameNanos;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 endProgress;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 isAtEnd;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 mutex;

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2", m123675f = "LottieAnimatable.kt", m123676l = {269}, m123677m = "invokeSuspend")
    /* renamed from: z9.c$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358973d;

        /* renamed from: f */
        public final /* synthetic */ int f358975f;

        /* renamed from: g */
        public final /* synthetic */ int f358976g;

        /* renamed from: h */
        public final /* synthetic */ boolean f358977h;

        /* renamed from: i */
        public final /* synthetic */ float f358978i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC86939h f358979j;

        /* renamed from: k */
        public final /* synthetic */ C8619h f358980k;

        /* renamed from: l */
        public final /* synthetic */ float f358981l;

        /* renamed from: m */
        public final /* synthetic */ boolean f358982m;

        /* renamed from: n */
        public final /* synthetic */ boolean f358983n;

        /* renamed from: o */
        public final /* synthetic */ EnumC86938g f358984o;

        /* compiled from: LottieAnimatable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1", m123675f = "LottieAnimatable.kt", m123676l = {277}, m123677m = "invokeSuspend")
        /* renamed from: z9.c$a$a, reason: collision with other inner class name */
        public static final class C90359a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f358985d;

            /* renamed from: e */
            public final /* synthetic */ EnumC86938g f358986e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84046b2 f358987f;

            /* renamed from: g */
            public final /* synthetic */ int f358988g;

            /* renamed from: h */
            public final /* synthetic */ int f358989h;

            /* renamed from: i */
            public final /* synthetic */ C86934c f358990i;

            /* compiled from: LottieAnimatable.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
            /* renamed from: z9.c$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90360a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f358991a;

                static {
                    int[] iArr = new int[EnumC86938g.values().length];
                    iArr[EnumC86938g.OnIterationFinish.ordinal()] = 1;
                    f358991a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90359a(EnumC86938g enumC86938g, InterfaceC84046b2 interfaceC84046b2, int i14, int i15, C86934c c86934c, Continuation<? super C90359a> continuation) {
                super(2, continuation);
                this.f358986e = enumC86938g;
                this.f358987f = interfaceC84046b2;
                this.f358988g = i14;
                this.f358989h = i15;
                this.f358990i = c86934c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C90359a(this.f358986e, this.f358987f, this.f358988g, this.f358989h, this.f358990i, continuation);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003e -> B:19:0x0041). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r3.f358985d
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.m122984b(r4)
                    goto L41
                Lf:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L17:
                    kotlin.ResultKt.m122984b(r4)
                L1a:
                    z9.g r4 = r3.f358986e
                    int[] r1 = p804z9.C86934c.a.C90359a.C90360a.f358991a
                    int r4 = r4.ordinal()
                    r4 = r1[r4]
                    if (r4 != r2) goto L34
                    xv3.b2 r4 = r3.f358987f
                    boolean r4 = r4.mo264413a()
                    if (r4 == 0) goto L31
                    int r4 = r3.f358988g
                    goto L36
                L31:
                    int r4 = r3.f358989h
                    goto L36
                L34:
                    int r4 = r3.f358988g
                L36:
                    z9.c r1 = r3.f358990i
                    r3.f358985d = r2
                    java.lang.Object r4 = p804z9.C86934c.m272797l(r1, r4, r3)
                    if (r4 != r0) goto L41
                    return r0
                L41:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r4 = r4.booleanValue()
                    if (r4 != 0) goto L1a
                    kotlin.Unit r3 = kotlin.Unit.f159932a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p804z9.C86934c.a.C90359a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90359a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: LottieAnimatable.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: z9.c$a$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f358992a;

            static {
                int[] iArr = new int[EnumC86938g.values().length];
                iArr[EnumC86938g.OnIterationFinish.ordinal()] = 1;
                iArr[EnumC86938g.Immediately.ordinal()] = 2;
                f358992a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15, boolean z14, float f14, AbstractC86939h abstractC86939h, C8619h c8619h, float f15, boolean z15, boolean z16, EnumC86938g enumC86938g, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f358975f = i14;
            this.f358976g = i15;
            this.f358977h = z14;
            this.f358978i = f14;
            this.f358979j = abstractC86939h;
            this.f358980k = c8619h;
            this.f358981l = f15;
            this.f358982m = z15;
            this.f358983n = z16;
            this.f358984o = enumC86938g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C86934c.this.new a(this.f358975f, this.f358976g, this.f358977h, this.f358978i, this.f358979j, this.f358980k, this.f358981l, this.f358982m, this.f358983n, this.f358984o, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineContext coroutineContext;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358973d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86934c.this.m272811S(this.f358975f);
                    C86934c.this.m272812T(this.f358976g);
                    C86934c.this.m272816Y(this.f358977h);
                    C86934c.this.m272795Z(this.f358978i);
                    C86934c.this.m272810Q(this.f358979j);
                    C86934c.this.m272793R(this.f358980k);
                    C86934c.this.m272817b0(this.f358981l);
                    C86934c.this.m272796a0(this.f358982m);
                    if (!this.f358983n) {
                        C86934c.this.m272813U(Long.MIN_VALUE);
                    }
                    if (this.f358980k == null) {
                        C86934c.this.m272814V(false);
                        return Unit.f159932a;
                    }
                    if (Float.isInfinite(this.f358978i)) {
                        C86934c c86934c = C86934c.this;
                        c86934c.m272817b0(c86934c.m272803J());
                        C86934c.this.m272814V(false);
                        C86934c.this.m272811S(this.f358976g);
                        return Unit.f159932a;
                    }
                    C86934c.this.m272814V(true);
                    int i15 = b.f358992a[this.f358984o.ordinal()];
                    if (i15 == 1) {
                        coroutineContext = C84097m2.f346790d;
                    } else {
                        if (i15 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        coroutineContext = EmptyCoroutineContext.f160155d;
                    }
                    C90359a c90359a = new C90359a(this.f358984o, C84056d2.m264476m(getContext()), this.f358976g, this.f358975f, C86934c.this, null);
                    this.f358973d = 1;
                    if (C84078i.m264606g(coroutineContext, c90359a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                C84056d2.m264474k(getContext());
                C86934c.this.m272814V(false);
                return Unit.f159932a;
            } catch (Throwable th4) {
                C86934c.this.m272814V(false);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "frameNanos", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: z9.c$b */
    public static final class b extends Lambda implements Function1<Long, Boolean> {

        /* renamed from: e */
        public final /* synthetic */ int f358994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14) {
            super(1);
            this.f358994e = i14;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m272826a(long j14) {
            return Boolean.valueOf(C86934c.this.m272808O(this.f358994e, j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l14) {
            return m272826a(l14.longValue());
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "frameNanos", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: z9.c$c */
    public static final class c extends Lambda implements Function1<Long, Boolean> {

        /* renamed from: e */
        public final /* synthetic */ int f358996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14) {
            super(1);
            this.f358996e = i14;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m272827a(long j14) {
            return Boolean.valueOf(C86934c.this.m272808O(this.f358996e, j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l14) {
            return m272827a(l14.longValue());
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.c$d */
    public static final class d extends Lambda implements Function0<Float> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            C8619h c8619hMo272822o = C86934c.this.mo272822o();
            float fM272844a = 0.0f;
            if (c8619hMo272822o != null) {
                if (C86934c.this.mo272820j() < 0.0f) {
                    AbstractC86939h abstractC86939hMo272825w = C86934c.this.mo272825w();
                    if (abstractC86939hMo272825w != null) {
                        fM272844a = abstractC86939hMo272825w.m272845b(c8619hMo272822o);
                    }
                } else {
                    AbstractC86939h abstractC86939hMo272825w2 = C86934c.this.mo272825w();
                    fM272844a = abstractC86939hMo272825w2 == null ? 1.0f : abstractC86939hMo272825w2.m272844a(c8619hMo272822o);
                }
            }
            return Float.valueOf(fM272844a);
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.c$e */
    public static final class e extends Lambda implements Function0<Float> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf((C86934c.this.mo272823q() && C86934c.this.mo272824t() % 2 == 0) ? -C86934c.this.mo272820j() : C86934c.this.mo272820j());
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.c$f */
    public static final class f extends Lambda implements Function0<Boolean> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(C86934c.this.mo272824t() == C86934c.this.mo272819i() && C86934c.this.mo272821n() == C86934c.this.m272803J());
        }
    }

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.LottieAnimatableImpl$snapTo$2", m123675f = "LottieAnimatable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z9.c$g */
    public static final class g extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359000d;

        /* renamed from: f */
        public final /* synthetic */ C8619h f359002f;

        /* renamed from: g */
        public final /* synthetic */ float f359003g;

        /* renamed from: h */
        public final /* synthetic */ int f359004h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359005i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C8619h c8619h, float f14, int i14, boolean z14, Continuation<? super g> continuation) {
            super(1, continuation);
            this.f359002f = c8619h;
            this.f359003g = f14;
            this.f359004h = i14;
            this.f359005i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C86934c.this.new g(this.f359002f, this.f359003g, this.f359004h, this.f359005i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f359000d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86934c.this.m272793R(this.f359002f);
            C86934c.this.m272817b0(this.f359003g);
            C86934c.this.m272811S(this.f359004h);
            C86934c.this.m272814V(false);
            if (this.f359005i) {
                C86934c.this.m272813U(Long.MIN_VALUE);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((g) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C86934c() {
        Boolean bool = Boolean.FALSE;
        this.isPlaying = C53513x2.m167685f(bool, null, 2, null);
        this.iteration = C53513x2.m167685f(1, null, 2, null);
        this.iterations = C53513x2.m167685f(1, null, 2, null);
        this.reverseOnRepeat = C53513x2.m167685f(bool, null, 2, null);
        this.clipSpec = C53513x2.m167685f(null, null, 2, null);
        this.speed = C53513x2.m167685f(Float.valueOf(1.0f), null, 2, null);
        this.useCompositionFrameRate = C53513x2.m167685f(bool, null, 2, null);
        this.frameSpeed = C53493s2.m167617d(new e());
        this.composition = C53513x2.m167685f(null, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.progressRaw = C53513x2.m167685f(fValueOf, null, 2, null);
        this.progress = C53513x2.m167685f(fValueOf, null, 2, null);
        this.lastFrameNanos = C53513x2.m167685f(Long.MIN_VALUE, null, 2, null);
        this.endProgress = C53493s2.m167617d(new d());
        this.isAtEnd = C53493s2.m167617d(new f());
        this.mutex = new C2659w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m272793R(C8619h c8619h) {
        this.composition.setValue(c8619h);
    }

    /* renamed from: W */
    private void m272794W(float f14) {
        this.progress.setValue(Float.valueOf(f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m272795Z(float f14) {
        this.speed.setValue(Float.valueOf(f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m272796a0(boolean z14) {
        this.useCompositionFrameRate.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I */
    public final Object m272802I(int i14, Continuation<? super Boolean> continuation) {
        return i14 == Integer.MAX_VALUE ? C76953t0.m241103a(new b(i14), continuation) : C53515y0.m167691c(new c(i14), continuation);
    }

    /* renamed from: J */
    public final float m272803J() {
        return ((Number) this.endProgress.getValue()).floatValue();
    }

    /* renamed from: K */
    public final float m272804K() {
        return ((Number) this.frameSpeed.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L */
    public long m272805L() {
        return ((Number) this.lastFrameNanos.getValue()).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M */
    public final float m272806M() {
        return ((Number) this.progressRaw.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public boolean m272807N() {
        return ((Boolean) this.useCompositionFrameRate.getValue()).booleanValue();
    }

    /* renamed from: O */
    public final boolean m272808O(int iterations, long frameNanos) {
        C8619h c8619hMo272822o = mo272822o();
        if (c8619hMo272822o == null) {
            return true;
        }
        long jM272805L = m272805L() == Long.MIN_VALUE ? 0L : frameNanos - m272805L();
        m272813U(frameNanos);
        AbstractC86939h abstractC86939hMo272825w = mo272825w();
        float fM272845b = abstractC86939hMo272825w == null ? 0.0f : abstractC86939hMo272825w.m272845b(c8619hMo272822o);
        AbstractC86939h abstractC86939hMo272825w2 = mo272825w();
        float fM272844a = abstractC86939hMo272825w2 == null ? 1.0f : abstractC86939hMo272825w2.m272844a(c8619hMo272822o);
        float fM34850d = ((jM272805L / 1000000) / c8619hMo272822o.m34850d()) * m272804K();
        float fM272806M = m272804K() < 0.0f ? fM272845b - (m272806M() + fM34850d) : (m272806M() + fM34850d) - fM272844a;
        if (fM272806M < 0.0f) {
            m272817b0(C41123b.m123978p(m272806M(), fM272845b, fM272844a) + fM34850d);
        } else {
            float f14 = fM272844a - fM272845b;
            int i14 = (int) (fM272806M / f14);
            int i15 = i14 + 1;
            if (mo272824t() + i15 > iterations) {
                m272817b0(m272803J());
                m272811S(iterations);
                return false;
            }
            m272811S(mo272824t() + i15);
            float f15 = fM272806M - (i14 * f14);
            m272817b0(m272804K() < 0.0f ? fM272844a - f15 : fM272845b + f15);
        }
        return true;
    }

    /* renamed from: P */
    public final float m272809P(float f14, C8619h c8619h) {
        if (c8619h == null) {
            return f14;
        }
        return f14 - (f14 % (1 / c8619h.m34855i()));
    }

    /* renamed from: Q */
    public final void m272810Q(AbstractC86939h abstractC86939h) {
        this.clipSpec.setValue(abstractC86939h);
    }

    /* renamed from: S */
    public final void m272811S(int i14) {
        this.iteration.setValue(Integer.valueOf(i14));
    }

    /* renamed from: T */
    public final void m272812T(int i14) {
        this.iterations.setValue(Integer.valueOf(i14));
    }

    /* renamed from: U */
    public final void m272813U(long j14) {
        this.lastFrameNanos.setValue(Long.valueOf(j14));
    }

    /* renamed from: V */
    public final void m272814V(boolean z14) {
        this.isPlaying.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public final void m272815X(float f14) {
        this.progressRaw.setValue(Float.valueOf(f14));
    }

    /* renamed from: Y */
    public final void m272816Y(boolean z14) {
        this.reverseOnRepeat.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: b0 */
    public final void m272817b0(float progress) {
        m272815X(progress);
        if (m272807N()) {
            progress = m272809P(progress, mo272822o());
        }
        m272794W(progress);
    }

    @Override // p804z9.InterfaceC86933b
    /* renamed from: d */
    public Object mo272781d(C8619h c8619h, int i14, int i15, boolean z14, float f14, AbstractC86939h abstractC86939h, float f15, boolean z15, @NotNull EnumC86938g enumC86938g, boolean z16, boolean z17, @NotNull Continuation<? super Unit> continuation) {
        Object objM10490e = C2659w0.m10490e(this.mutex, null, new a(i14, i15, z14, f14, abstractC86939h, c8619h, f15, z17, z15, enumC86938g, null), continuation, 1, null);
        return objM10490e == C23268a.m68194g() ? objM10490e : Unit.f159932a;
    }

    @Override // p804z9.InterfaceC86937f
    /* renamed from: e */
    public boolean mo272818e() {
        return ((Boolean) this.isAtEnd.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: i */
    public int mo272819i() {
        return ((Number) this.iterations.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: j */
    public float mo272820j() {
        return ((Number) this.speed.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: n */
    public float mo272821n() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: o */
    public C8619h mo272822o() {
        return (C8619h) this.composition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: q */
    public boolean mo272823q() {
        return ((Boolean) this.reverseOnRepeat.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: t */
    public int mo272824t() {
        return ((Number) this.iteration.getValue()).intValue();
    }

    @Override // p804z9.InterfaceC86933b
    /* renamed from: u */
    public Object mo272782u(C8619h c8619h, float f14, int i14, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        Object objM10490e = C2659w0.m10490e(this.mutex, null, new g(c8619h, f14, i14, z14, null), continuation, 1, null);
        return objM10490e == C23268a.m68194g() ? objM10490e : Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p804z9.InterfaceC86937f
    /* renamed from: w */
    public AbstractC86939h mo272825w() {
        return (AbstractC86939h) this.clipSpec.getValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC53426d3
    @NotNull
    public Float getValue() {
        return Float.valueOf(mo272821n());
    }
}
