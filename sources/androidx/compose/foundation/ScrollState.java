package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C1914g0;
import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C76936o1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p760y0.AbstractC84454k;

/* compiled from: Scroll.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0005R+\u0010%\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\u0005R\u001a\u0010+\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001eR\u0016\u00101\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\b7\u00108R\u001b\u0010<\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R$\u0010@\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010 \"\u0004\b?\u0010\u0005R\u0014\u0010A\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u00108¨\u0006B"}, m122960d2 = {"Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/foundation/gestures/n0;", "", "initial", "<init>", "(I)V", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)F", "value", "Lv/i;", "animationSpec", PhoneLaunchActivity.TAG, "(ILv/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "value$delegate", "Ln0/f1;", "j", "()I", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getViewportSize", "n", "viewportSize", "La0/l;", "b", "La0/l;", "h", "()La0/l;", "internalInteractionSource", "Ln0/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "_maxValueState", "d", "F", "accumulator", "e", "Landroidx/compose/foundation/gestures/n0;", "scrollableState", "", "Ln0/d3;", "getCanScrollForward", "()Z", "canScrollForward", "g", "getCanScrollBackward", "canScrollBackward", "newMax", "i", "l", "maxValue", "isScrollInProgress", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ScrollState implements InterfaceC1928n0 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final InterfaceC81233k<ScrollState, ?> f9042i = C81234l.m256829a(C1859a.f9050d, C1860b.f9051d);

    /* renamed from: d, reason: from kotlin metadata */
    public float accumulator;

    /* renamed from: value$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53434f1 value;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 viewportSize = C53473n2.m167575a(0);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l internalInteractionSource = C0015k.m16a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53434f1 _maxValueState = C53473n2.m167575a(Integer.MAX_VALUE);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1928n0 scrollableState = C1930o0.m6976a(new C1864f());

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 canScrollForward = C53493s2.m167617d(new C1863e());

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 canScrollBackward = C53493s2.m167617d(new C1862d());

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/ScrollState;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/ScrollState;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.ScrollState$a */
    public static final class C1859a extends Lambda implements Function2<InterfaceC81235m, ScrollState, Integer> {

        /* renamed from: d */
        public static final C1859a f9050d = new C1859a();

        public C1859a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull ScrollState scrollState) {
            return Integer.valueOf(scrollState.m6678j());
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/foundation/ScrollState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/ScrollState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.ScrollState$b */
    public static final class C1860b extends Lambda implements Function1<Integer, ScrollState> {

        /* renamed from: d */
        public static final C1860b f9051d = new C1860b();

        public C1860b() {
            super(1);
        }

        /* renamed from: a */
        public final ScrollState m6684a(int i14) {
            return new ScrollState(i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ScrollState invoke(Integer num) {
            return m6684a(num.intValue());
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/ScrollState$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/ScrollState;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.ScrollState$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<ScrollState, ?> m6685a() {
            return ScrollState.f9042i;
        }

        public Companion() {
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.ScrollState$d */
    public static final class C1862d extends Lambda implements Function0<Boolean> {
        public C1862d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(ScrollState.this.m6678j() > 0);
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.ScrollState$e */
    public static final class C1863e extends Lambda implements Function0<Boolean> {
        public C1863e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(ScrollState.this.m6678j() < ScrollState.this.m6677i());
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.ScrollState$f */
    public static final class C1864f extends Lambda implements Function1<Float, Float> {
        public C1864f() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m6686a(float f14) {
            float fM6678j = ScrollState.this.m6678j() + f14 + ScrollState.this.accumulator;
            float fM123978p = C41123b.m123978p(fM6678j, 0.0f, ScrollState.this.m6677i());
            boolean z14 = fM6678j == fM123978p;
            float fM6678j2 = fM123978p - ScrollState.this.m6678j();
            int iRound = Math.round(fM6678j2);
            ScrollState scrollState = ScrollState.this;
            scrollState.m6681m(scrollState.m6678j() + iRound);
            ScrollState.this.accumulator = fM6678j2 - iRound;
            if (!z14) {
                f14 = fM6678j2;
            }
            return Float.valueOf(f14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m6686a(f14.floatValue());
        }
    }

    public ScrollState(int i14) {
        this.value = C53473n2.m167575a(i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ Object m6674g(ScrollState scrollState, int i14, InterfaceC76910i interfaceC76910i, Continuation continuation, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = new C76936o1(0.0f, 0.0f, null, 7, null);
        }
        return scrollState.m6675f(i14, interfaceC76910i, continuation);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    /* renamed from: f */
    public final Object m6675f(int i14, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Continuation<? super Unit> continuation) {
        Object objM6874a = C1914g0.m6874a(this, i14 - m6678j(), interfaceC76910i, continuation);
        return objM6874a == C23268a.m68194g() ? objM6874a : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final InterfaceC0016l getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    /* renamed from: i */
    public final int m6677i() {
        return this._maxValueState.getIntValue();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    /* renamed from: j */
    public final int m6678j() {
        return this.value.getIntValue();
    }

    /* renamed from: k */
    public final Object m6679k(int i14, @NotNull Continuation<? super Float> continuation) {
        return C1914g0.m6876c(this, i14 - m6678j(), continuation);
    }

    /* renamed from: l */
    public final void m6680l(int i14) {
        this._maxValueState.setIntValue(i14);
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            if (m6678j() > i14) {
                m6681m(i14);
            }
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: m */
    public final void m6681m(int i14) {
        this.value.setIntValue(i14);
    }

    /* renamed from: n */
    public final void m6682n(int i14) {
        this.viewportSize.setIntValue(i14);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public Object scroll(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.scrollableState.scroll(enumC2657v0, function2, continuation);
        return objScroll == C23268a.m68194g() ? objScroll : Unit.f159932a;
    }
}
