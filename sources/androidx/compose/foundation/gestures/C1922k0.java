package androidx.compose.foundation.gestures;

import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.p019ui.InterfaceC3250i;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C76954t1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.InterfaceC42755d;
import p421m1.C45861i0;
import p421m1.PointerInputChange;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001(\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/n0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "La0/l;", "interactionSource", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;ZZLandroidx/compose/foundation/gestures/z;La0/l;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/b1;", "overscrollEffect", "Landroidx/compose/foundation/gestures/h;", "bringIntoViewSpec", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/b1;ZZLandroidx/compose/foundation/gestures/z;La0/l;Landroidx/compose/foundation/gestures/h;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/p0;", "Ld1/g;", "offset", "j", "(Landroidx/compose/foundation/gestures/p0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lm1/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "CanDragCalculation", "Landroidx/compose/foundation/gestures/h0;", "b", "Landroidx/compose/foundation/gestures/h0;", "NoOpScrollScope", "Landroidx/compose/ui/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/i;", "e", "()Landroidx/compose/ui/i;", "DefaultScrollMotionDurationScale", "androidx/compose/foundation/gestures/k0$d", "d", "Landroidx/compose/foundation/gestures/k0$d;", "UnityDensity", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.k0 */
/* loaded from: classes.dex */
public final class C1922k0 {

    /* renamed from: a */
    @NotNull
    public static final Function1<PointerInputChange, Boolean> f9376a = a.f9380d;

    /* renamed from: b */
    @NotNull
    public static final InterfaceC1916h0 f9377b = new c();

    /* renamed from: c */
    @NotNull
    public static final InterfaceC3250i f9378c = new b();

    /* renamed from: d */
    @NotNull
    public static final d f9379d = new d();

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "change", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.k0$a */
    public static final class a extends Lambda implements Function1<PointerInputChange, Boolean> {

        /* renamed from: d */
        public static final a f9380d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull PointerInputChange pointerInputChange) {
            return Boolean.valueOf(!C45861i0.m144447g(pointerInputChange.getType(), C45861i0.INSTANCE.m144451b()));
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"androidx/compose/foundation/gestures/k0$b", "Landroidx/compose/ui/i;", "", "c0", "()F", "scaleFactor", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.k0$b */
    public static final class b implements InterfaceC3250i {
        @Override // androidx.compose.p019ui.InterfaceC3250i
        /* renamed from: c0 */
        public float mo6711c0() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) InterfaceC3250i.a.m13770a(this, r14, function2);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
            return (E) InterfaceC3250i.a.m13771b(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
            return InterfaceC3250i.a.m13772c(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
            return InterfaceC3250i.a.m13773d(this, coroutineContext);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m122960d2 = {"androidx/compose/foundation/gestures/k0$d", "Ll2/d;", "", "getDensity", "()F", "density", "t1", "fontScale", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.k0$d */
    public static final class d implements InterfaceC42755d {
        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return 1.0f;
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1 */
        public float getFontScale() {
            return 1.0f;
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableKt", m123675f = "Scrollable.kt", m123676l = {966}, m123677m = "semanticsScrollBy-d-4ec7I")
    /* renamed from: androidx.compose.foundation.gestures.k0$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f9381d;

        /* renamed from: e */
        public Object f9382e;

        /* renamed from: f */
        public /* synthetic */ Object f9383f;

        /* renamed from: g */
        public int f9384g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9383f = obj;
            this.f9384g |= Integer.MIN_VALUE;
            return C1922k0.m6938j(null, 0L, this);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", m123675f = "Scrollable.kt", m123676l = {967}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.k0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9385d;

        /* renamed from: e */
        public /* synthetic */ Object f9386e;

        /* renamed from: f */
        public final /* synthetic */ C1932p0 f9387f;

        /* renamed from: g */
        public final /* synthetic */ long f9388g;

        /* renamed from: h */
        public final /* synthetic */ Ref.FloatRef f9389h;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "currentValue", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.k0$f$a */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f9390d;

            /* renamed from: e */
            public final /* synthetic */ C1932p0 f9391e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC1903b0 f9392f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.FloatRef floatRef, C1932p0 c1932p0, InterfaceC1903b0 interfaceC1903b0) {
                super(2);
                this.f9390d = floatRef;
                this.f9391e = c1932p0;
                this.f9392f = interfaceC1903b0;
            }

            /* renamed from: a */
            public final void m6941a(float f14, float f15) {
                float f16 = f14 - this.f9390d.f160325d;
                C1932p0 c1932p0 = this.f9391e;
                this.f9390d.f160325d += c1932p0.m7026t(c1932p0.m7016A(this.f9392f.mo6824b(c1932p0.m7017B(c1932p0.m7026t(f16)), C3266f.INSTANCE.m13870d())));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m6941a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C1932p0 c1932p0, long j14, Ref.FloatRef floatRef, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9387f = c1932p0;
            this.f9388g = j14;
            this.f9389h = floatRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f9387f, this.f9388g, this.f9389h, continuation);
            fVar.f9386e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9385d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1903b0 interfaceC1903b0 = (InterfaceC1903b0) this.f9386e;
                float fM7016A = this.f9387f.m7016A(this.f9388g);
                a aVar = new a(this.f9389h, this.f9387f, interfaceC1903b0);
                this.f9385d = 1;
                if (C76954t1.m241108e(0.0f, fM7016A, 0.0f, null, aVar, this, 12, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC3250i m6933e() {
        return f9378c;
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m6934f(@NotNull Modifier modifier, @NotNull InterfaceC1928n0 interfaceC1928n0, @NotNull EnumC1906c0 enumC1906c0, InterfaceC1870b1 interfaceC1870b1, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l, InterfaceC1915h interfaceC1915h) {
        return modifier.then(new ScrollableElement(interfaceC1928n0, enumC1906c0, interfaceC1870b1, z14, z15, interfaceC1951z, interfaceC0016l, interfaceC1915h));
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m6935g(@NotNull Modifier modifier, @NotNull InterfaceC1928n0 interfaceC1928n0, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l) {
        return m6936h(modifier, interfaceC1928n0, enumC1906c0, null, z14, z15, interfaceC1951z, interfaceC0016l, null, 128, null);
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m6936h(Modifier modifier, InterfaceC1928n0 interfaceC1928n0, EnumC1906c0 enumC1906c0, InterfaceC1870b1 interfaceC1870b1, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l, InterfaceC1915h interfaceC1915h, int i14, Object obj) {
        InterfaceC1915h interfaceC1915h2;
        Modifier modifier2;
        InterfaceC1928n0 interfaceC1928n02;
        EnumC1906c0 enumC1906c02;
        InterfaceC1870b1 interfaceC1870b12;
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        boolean z16 = z14;
        boolean z17 = (i14 & 16) != 0 ? false : z15;
        InterfaceC1951z interfaceC1951z2 = (i14 & 32) != 0 ? null : interfaceC1951z;
        InterfaceC0016l interfaceC0016l2 = (i14 & 64) != 0 ? null : interfaceC0016l;
        if ((i14 & 128) != 0) {
            interfaceC1915h2 = null;
            modifier2 = modifier;
            enumC1906c02 = enumC1906c0;
            interfaceC1870b12 = interfaceC1870b1;
            interfaceC1928n02 = interfaceC1928n0;
        } else {
            interfaceC1915h2 = interfaceC1915h;
            modifier2 = modifier;
            interfaceC1928n02 = interfaceC1928n0;
            enumC1906c02 = enumC1906c0;
            interfaceC1870b12 = interfaceC1870b1;
        }
        return m6934f(modifier2, interfaceC1928n02, enumC1906c02, interfaceC1870b12, z16, z17, interfaceC1951z2, interfaceC0016l2, interfaceC1915h2);
    }

    /* renamed from: i */
    public static /* synthetic */ Modifier m6937i(Modifier modifier, InterfaceC1928n0 interfaceC1928n0, EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z16 = z14;
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        return m6935g(modifier, interfaceC1928n0, enumC1906c0, z16, z15, (i14 & 16) != 0 ? null : interfaceC1951z, (i14 & 32) != 0 ? null : interfaceC0016l);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6938j(androidx.compose.foundation.gestures.C1932p0 r10, long r11, kotlin.coroutines.Continuation<? super p165d1.C21061g> r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.C1922k0.e
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.gestures.k0$e r0 = (androidx.compose.foundation.gestures.C1922k0.e) r0
            int r1 = r0.f9384g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9384g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.k0$e r0 = new androidx.compose.foundation.gestures.k0$e
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f9383f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9384g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.f9382e
            kotlin.jvm.internal.Ref$FloatRef r10 = (kotlin.jvm.internal.Ref.FloatRef) r10
            java.lang.Object r11 = r0.f9381d
            androidx.compose.foundation.gestures.p0 r11 = (androidx.compose.foundation.gestures.C1932p0) r11
            kotlin.ResultKt.m122984b(r13)
            r8 = r10
            r10 = r11
            goto L5b
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            kotlin.ResultKt.m122984b(r13)
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            androidx.compose.foundation.v0 r13 = androidx.compose.foundation.EnumC2657v0.Default
            androidx.compose.foundation.gestures.k0$f r4 = new androidx.compose.foundation.gestures.k0$f
            r9 = 0
            r5 = r10
            r6 = r11
            r4.<init>(r5, r6, r8, r9)
            r0.f9381d = r5
            r0.f9382e = r8
            r0.f9384g = r3
            java.lang.Object r10 = r5.m7028v(r13, r4, r0)
            if (r10 != r1) goto L5a
            return r1
        L5a:
            r10 = r5
        L5b:
            float r11 = r8.f160325d
            long r10 = r10.m7017B(r11)
            d1.g r10 = p165d1.C21061g.m61887d(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1922k0.m6938j(androidx.compose.foundation.gestures.p0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"androidx/compose/foundation/gestures/k0$c", "Landroidx/compose/foundation/gestures/h0;", "", "pixels", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.k0$c */
    public static final class c implements InterfaceC1916h0 {
        @Override // androidx.compose.foundation.gestures.InterfaceC1916h0
        /* renamed from: a */
        public float mo6809a(float pixels) {
            return pixels;
        }
    }
}
