package androidx.compose.material3;

import androidx.compose.foundation.C2659w0;
import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.InterfaceC1935r;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53473n2;
import kotlin.C53480p1;
import kotlin.C53513x2;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011JA\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016¢\u0006\u0002\b\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0004H\u0000¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R+\u0010<\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b*\u0010 R0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR+\u0010O\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010,\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR+\u0010Y\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00109\u001a\u0004\bW\u0010;\"\u0004\bX\u0010 R+\u0010]\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u00109\u001a\u0004\b[\u0010;\"\u0004\b\\\u0010 R+\u0010b\u001a\u00020P2\u0006\u00107\u001a\u00020P8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010S\"\u0004\ba\u0010UR \u0010c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\bJ\u00100R+\u0010e\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b[\u00109\u001a\u0004\b^\u0010;\"\u0004\bd\u0010 R+\u0010g\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bG\u00109\u001a\u0004\bZ\u0010;\"\u0004\bf\u0010 R\u0014\u0010i\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010kR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010;\"\u0004\bo\u0010 R\u0014\u0010p\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010;\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006q"}, m122960d2 = {"Landroidx/compose/material3/f1;", "Landroidx/compose/foundation/gestures/y;", "", "value", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "minPx", "maxPx", "offset", "x", "(FFF)F", "userValue", "w", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/r;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "drag", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "e", "(F)V", "newTrackHeight", "newTotalWidth", "J", "(FI)V", "Ld1/g;", "pos", Defaults.ABLY_VERSION_PARAM, "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "l", "()I", "b", "Lkotlin/jvm/functions/Function0;", "i", "()Lkotlin/jvm/functions/Function0;", "A", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/ranges/ClosedFloatingPointRange;", "r", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "d", "Ln0/e1;", "s", "()F", "valueState", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "h", "()Lkotlin/jvm/functions/Function1;", "z", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", PhoneLaunchActivity.TAG, "[F", "n", "()[F", "tickFractions", "g", "Ln0/f1;", "o", "F", "(I)V", "totalWidth", "", "Z", "u", "()Z", "D", "(Z)V", "isRtl", "p", "G", "trackHeight", "j", "m", "E", "thumbWidth", "k", "Ln0/i1;", "t", "y", "isDragging", "gestureEndAction", "C", "rawOffset", "B", "pressOffset", "Landroidx/compose/foundation/gestures/r;", "dragScope", "Landroidx/compose/foundation/w0;", "Landroidx/compose/foundation/w0;", "scrollMutex", "newVal", "q", "H", "coercedValueAsFraction", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.f1 */
/* loaded from: classes.dex */
public final class C2939f1 implements InterfaceC1949y {

    /* renamed from: q */
    public static final int f16850q = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final int steps;

    /* renamed from: b, reason: from kotlin metadata */
    public Function0<Unit> onValueChangeFinished;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ClosedFloatingPointRange<Float> valueRange;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 valueState;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super Float, Unit> onValueChange;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final float[] tickFractions;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 totalWidth;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isRtl;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 trackHeight;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 thumbWidth;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isDragging;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> gestureEndAction;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 rawOffset;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 pressOffset;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1935r dragScope;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 scrollMutex;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderState$drag$2", m123675f = "Slider.kt", m123676l = {1972}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.f1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16867d;

        /* renamed from: f */
        public final /* synthetic */ EnumC2657v0 f16869f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC1935r, Continuation<? super Unit>, Object> f16870g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC2657v0 enumC2657v0, Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16869f = enumC2657v0;
            this.f16870g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2939f1.this.new a(this.f16869f, this.f16870g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16867d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2939f1.this.m11757y(true);
                C2659w0 c2659w0 = C2939f1.this.scrollMutex;
                InterfaceC1935r interfaceC1935r = C2939f1.this.dragScope;
                EnumC2657v0 enumC2657v0 = this.f16869f;
                Function2<InterfaceC1935r, Continuation<? super Unit>, Object> function2 = this.f16870g;
                this.f16867d = 1;
                if (c2659w0.m10492f(interfaceC1935r, enumC2657v0, function2, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C2939f1.this.m11757y(false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/material3/f1$b", "Landroidx/compose/foundation/gestures/r;", "", "pixels", "", "dragBy", "(F)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.f1$b */
    public static final class b implements InterfaceC1935r {
        public b() {
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1935r
        public void dragBy(float pixels) {
            C2939f1.this.m11737e(pixels);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.f1$c */
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function0<Unit> function0M11741i;
            if (C2939f1.this.m11752t() || (function0M11741i = C2939f1.this.m11741i()) == null) {
                return;
            }
            function0M11741i.invoke();
        }
    }

    public C2939f1() {
        this(0.0f, 0, null, null, 15, null);
    }

    /* renamed from: A */
    public final void m11727A(Function0<Unit> function0) {
        this.onValueChangeFinished = function0;
    }

    /* renamed from: B */
    public final void m11728B(float f14) {
        this.pressOffset.mo12772k(f14);
    }

    /* renamed from: C */
    public final void m11729C(float f14) {
        this.rawOffset.mo12772k(f14);
    }

    /* renamed from: D */
    public final void m11730D(boolean z14) {
        this.isRtl = z14;
    }

    /* renamed from: E */
    public final void m11731E(float f14) {
        this.thumbWidth.mo12772k(f14);
    }

    /* renamed from: F */
    public final void m11732F(int i14) {
        this.totalWidth.setIntValue(i14);
    }

    /* renamed from: G */
    public final void m11733G(float f14) {
        this.trackHeight.mo12772k(f14);
    }

    /* renamed from: H */
    public final void m11734H(float f14) {
        m11735I(SliderKt.m11438D(C41123b.m123978p(f14, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue()), this.tickFractions, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue()));
    }

    /* renamed from: I */
    public final void m11735I(float f14) {
        this.valueState.mo12772k(f14);
    }

    /* renamed from: J */
    public final void m11736J(float newTrackHeight, int newTotalWidth) {
        m11733G(newTrackHeight);
        m11732F(newTotalWidth);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1949y
    public Object drag(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(enumC2657v0, function2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: e */
    public void m11737e(float delta) {
        float f14 = 2;
        float fMax = Math.max(m11747o() - (m11745m() / f14), 0.0f);
        float fMin = Math.min(m11745m() / f14, fMax);
        m11729C(m11743k() + delta + m11742j());
        m11728B(0.0f);
        float fM11756x = m11756x(fMin, fMax, SliderKt.m11438D(m11743k(), this.tickFractions, fMin, fMax));
        if (fM11756x == m11749q()) {
            return;
        }
        Function1<? super Float, Unit> function1 = this.onValueChange;
        if (function1 == null) {
            m11734H(fM11756x);
        } else if (function1 != null) {
            function1.invoke(Float.valueOf(fM11756x));
        }
    }

    /* renamed from: f */
    public final float m11738f() {
        return SliderKt.m11459t(this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue(), C41123b.m123978p(m11749q(), this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue()));
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m11739g() {
        return this.gestureEndAction;
    }

    /* renamed from: h */
    public final Function1<Float, Unit> m11740h() {
        return this.onValueChange;
    }

    /* renamed from: i */
    public final Function0<Unit> m11741i() {
        return this.onValueChangeFinished;
    }

    /* renamed from: j */
    public final float m11742j() {
        return this.pressOffset.mo12771a();
    }

    /* renamed from: k */
    public final float m11743k() {
        return this.rawOffset.mo12771a();
    }

    /* renamed from: l, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* renamed from: m */
    public final float m11745m() {
        return this.thumbWidth.mo12771a();
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    /* renamed from: o */
    public final int m11747o() {
        return this.totalWidth.getIntValue();
    }

    /* renamed from: p */
    public final float m11748p() {
        return this.trackHeight.mo12771a();
    }

    /* renamed from: q */
    public final float m11749q() {
        return m11751s();
    }

    @NotNull
    /* renamed from: r */
    public final ClosedFloatingPointRange<Float> m11750r() {
        return this.valueRange;
    }

    /* renamed from: s */
    public final float m11751s() {
        return this.valueState.mo12771a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final boolean m11752t() {
        return ((Boolean) this.isDragging.getValue()).booleanValue();
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsRtl() {
        return this.isRtl;
    }

    /* renamed from: v */
    public final void m11754v(long pos) {
        m11728B((this.isRtl ? m11747o() - C21061g.m61896m(pos) : C21061g.m61896m(pos)) - m11743k());
    }

    /* renamed from: w */
    public final float m11755w(float minPx, float maxPx, float userValue) {
        return SliderKt.m11465z(this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue(), userValue, minPx, maxPx);
    }

    /* renamed from: x */
    public final float m11756x(float minPx, float maxPx, float offset) {
        return SliderKt.m11465z(minPx, maxPx, offset, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue());
    }

    /* renamed from: y */
    public final void m11757y(boolean z14) {
        this.isDragging.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public final void m11758z(Function1<? super Float, Unit> function1) {
        this.onValueChange = function1;
    }

    public C2939f1(float f14, int i14, Function0<Unit> function0, @NotNull ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.steps = i14;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.valueState = C53480p1.m167583a(f14);
        this.tickFractions = SliderKt.m11439E(i14);
        this.totalWidth = C53473n2.m167575a(0);
        this.trackHeight = C53480p1.m167583a(0.0f);
        this.thumbWidth = C53480p1.m167583a(0.0f);
        this.isDragging = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.gestureEndAction = new c();
        this.rawOffset = C53480p1.m167583a(m11755w(0.0f, 0.0f, f14));
        this.pressOffset = C53480p1.m167583a(0.0f);
        this.dragScope = new b();
        this.scrollMutex = new C2659w0();
    }

    public /* synthetic */ C2939f1(float f14, int i14, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0.0f : f14, (i15 & 2) != 0 ? 0 : i14, (i15 & 4) != 0 ? null : function0, (i15 & 8) != 0 ? C45420c.m143229b(0.0f, 1.0f) : closedFloatingPointRange);
    }
}
