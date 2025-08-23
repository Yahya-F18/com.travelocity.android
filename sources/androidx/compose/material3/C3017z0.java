package androidx.compose.material3;

import androidx.compose.material3.internal.C2953d;
import androidx.compose.material3.internal.C2954e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\u0018BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0012J\"\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010\u0016\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0011\u0010-\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b,\u0010\u001eR\u0011\u0010/\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\u001eR\u0011\u00101\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u0010\u001e¨\u00062"}, m122960d2 = {"Landroidx/compose/material3/z0;", "", "", "skipPartiallyExpanded", "Ll2/d;", "density", "Landroidx/compose/material3/a1;", "initialValue", "Lkotlin/Function1;", "confirmValueChange", "skipHiddenState", "<init>", "(ZLl2/d;Landroidx/compose/material3/a1;Lkotlin/jvm/functions/Function1;Z)V", "", "m", "()F", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "o", "j", "targetValue", "velocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/a1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "h", "()Z", "b", "getSkipHiddenState$material3_release", "Landroidx/compose/material3/internal/e;", "Landroidx/compose/material3/internal/e;", "d", "()Landroidx/compose/material3/internal/e;", "setAnchoredDraggableState$material3_release", "(Landroidx/compose/material3/internal/e;)V", "anchoredDraggableState", "e", "()Landroidx/compose/material3/a1;", "currentValue", "i", "k", "isVisible", PhoneLaunchActivity.TAG, "hasExpandedState", "g", "hasPartiallyExpandedState", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.z0 */
/* loaded from: classes.dex */
public final class C3017z0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean skipPartiallyExpanded;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean skipHiddenState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C2954e<EnumC2923a1> anchoredDraggableState;

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/material3/z0$a;", "", "<init>", "()V", "", "skipPartiallyExpanded", "Lkotlin/Function1;", "Landroidx/compose/material3/a1;", "confirmValueChange", "Ll2/d;", "density", "skipHiddenState", "Lx0/k;", "Landroidx/compose/material3/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function1;Ll2/d;Z)Lx0/k;", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.z0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: SheetDefaults.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/material3/z0;", "it", "Landroidx/compose/material3/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/material3/z0;)Landroidx/compose/material3/a1;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.z0$a$a, reason: collision with other inner class name */
        public static final class C89219a extends Lambda implements Function2<InterfaceC81235m, C3017z0, EnumC2923a1> {

            /* renamed from: d */
            public static final C89219a f17562d = new C89219a();

            public C89219a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC2923a1 invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C3017z0 c3017z0) {
                return c3017z0.m12138e();
            }
        }

        /* compiled from: SheetDefaults.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/a1;", "savedValue", "Landroidx/compose/material3/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/a1;)Landroidx/compose/material3/z0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.z0$a$b */
        public static final class b extends Lambda implements Function1<EnumC2923a1, C3017z0> {

            /* renamed from: d */
            public final /* synthetic */ boolean f17563d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC42755d f17564e;

            /* renamed from: f */
            public final /* synthetic */ Function1<EnumC2923a1, Boolean> f17565f;

            /* renamed from: g */
            public final /* synthetic */ boolean f17566g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(boolean z14, InterfaceC42755d interfaceC42755d, Function1<? super EnumC2923a1, Boolean> function1, boolean z15) {
                super(1);
                this.f17563d = z14;
                this.f17564e = interfaceC42755d;
                this.f17565f = function1;
                this.f17566g = z15;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C3017z0 invoke(@NotNull EnumC2923a1 enumC2923a1) {
                return new C3017z0(this.f17563d, this.f17564e, enumC2923a1, this.f17565f, this.f17566g);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C3017z0, EnumC2923a1> m12149a(boolean skipPartiallyExpanded, @NotNull Function1<? super EnumC2923a1, Boolean> confirmValueChange, @NotNull InterfaceC42755d density, boolean skipHiddenState) {
            return C81234l.m256829a(C89219a.f17562d, new b(skipPartiallyExpanded, density, confirmValueChange, skipHiddenState));
        }

        public Companion() {
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.z0$b */
    public static final class b extends Lambda implements Function1<Float, Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f17567d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC42755d interfaceC42755d) {
            super(1);
            this.f17567d = interfaceC42755d;
        }

        @NotNull
        /* renamed from: a */
        public final Float m12152a(float f14) {
            return Float.valueOf(this.f17567d.mo6765w1(C42759h.m134762p(56)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m12152a(f14.floatValue());
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.z0$c */
    public static final class c extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f17568d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC42755d interfaceC42755d) {
            super(0);
            this.f17568d = interfaceC42755d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f17568d.mo6765w1(C42759h.m134762p(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION)));
        }
    }

    public C3017z0(boolean z14, @NotNull InterfaceC42755d interfaceC42755d, @NotNull EnumC2923a1 enumC2923a1, @NotNull Function1<? super EnumC2923a1, Boolean> function1, boolean z15) {
        this.skipPartiallyExpanded = z14;
        this.skipHiddenState = z15;
        if (z14 && enumC2923a1 == EnumC2923a1.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z15 && enumC2923a1 == EnumC2923a1.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.anchoredDraggableState = new C2954e<>(enumC2923a1, new b(interfaceC42755d), new c(interfaceC42755d), C3015y0.f17541b, function1);
    }

    /* renamed from: b */
    public static /* synthetic */ Object m12134b(C3017z0 c3017z0, EnumC2923a1 enumC2923a1, float f14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = c3017z0.anchoredDraggableState.m11837v();
        }
        return c3017z0.m12135a(enumC2923a1, f14, continuation);
    }

    /* renamed from: a */
    public final Object m12135a(@NotNull EnumC2923a1 enumC2923a1, float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM11800d = C2953d.m11800d(this.anchoredDraggableState, enumC2923a1, f14, continuation);
        return objM11800d == C23268a.m68194g() ? objM11800d : Unit.f159932a;
    }

    /* renamed from: c */
    public final Object m12136c(@NotNull Continuation<? super Unit> continuation) {
        Object objM11801e = C2953d.m11801e(this.anchoredDraggableState, EnumC2923a1.Expanded, 0.0f, continuation, 2, null);
        return objM11801e == C23268a.m68194g() ? objM11801e : Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public final C2954e<EnumC2923a1> m12137d() {
        return this.anchoredDraggableState;
    }

    @NotNull
    /* renamed from: e */
    public final EnumC2923a1 m12138e() {
        return this.anchoredDraggableState.m11834s();
    }

    /* renamed from: f */
    public final boolean m12139f() {
        return this.anchoredDraggableState.m11830o().mo11853c(EnumC2923a1.Expanded);
    }

    /* renamed from: g */
    public final boolean m12140g() {
        return this.anchoredDraggableState.m11830o().mo11853c(EnumC2923a1.PartiallyExpanded);
    }

    /* renamed from: h, reason: from getter */
    public final boolean getSkipPartiallyExpanded() {
        return this.skipPartiallyExpanded;
    }

    @NotNull
    /* renamed from: i */
    public final EnumC2923a1 m12142i() {
        return this.anchoredDraggableState.m11839x();
    }

    /* renamed from: j */
    public final Object m12143j(@NotNull Continuation<? super Unit> continuation) {
        if (this.skipHiddenState) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Object objM12134b = m12134b(this, EnumC2923a1.Hidden, 0.0f, continuation, 2, null);
        return objM12134b == C23268a.m68194g() ? objM12134b : Unit.f159932a;
    }

    /* renamed from: k */
    public final boolean m12144k() {
        return this.anchoredDraggableState.m11834s() != EnumC2923a1.Hidden;
    }

    /* renamed from: l */
    public final Object m12145l(@NotNull Continuation<? super Unit> continuation) {
        if (this.skipPartiallyExpanded) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objM12134b = m12134b(this, EnumC2923a1.PartiallyExpanded, 0.0f, continuation, 2, null);
        return objM12134b == C23268a.m68194g() ? objM12134b : Unit.f159932a;
    }

    /* renamed from: m */
    public final float m12146m() {
        return this.anchoredDraggableState.m11816A();
    }

    /* renamed from: n */
    public final Object m12147n(float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM11822G = this.anchoredDraggableState.m11822G(f14, continuation);
        return objM11822G == C23268a.m68194g() ? objM11822G : Unit.f159932a;
    }

    /* renamed from: o */
    public final Object m12148o(@NotNull Continuation<? super Unit> continuation) {
        Object objM12134b = m12134b(this, m12140g() ? EnumC2923a1.PartiallyExpanded : EnumC2923a1.Expanded, 0.0f, continuation, 2, null);
        return objM12134b == C23268a.m68194g() ? objM12134b : Unit.f159932a;
    }
}
