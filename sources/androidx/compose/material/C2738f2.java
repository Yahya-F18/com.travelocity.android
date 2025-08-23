package androidx.compose.material;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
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
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: ModalBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001\u001eBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0014\u0010\u0011J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010)\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u001a\u0010/\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001aR\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010!R\u0014\u00103\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010!¨\u00064"}, m122960d2 = {"Landroidx/compose/material/f2;", "", "Landroidx/compose/material/g2;", "initialValue", "Ll2/d;", "density", "Lkotlin/Function1;", "", "confirmValueChange", "Lv/i;", "", "animationSpec", "isSkipHalfExpanded", "<init>", "(Landroidx/compose/material/g2;Ll2/d;Lkotlin/jvm/functions/Function1;Lv/i;Z)V", "", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "target", "velocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/g2;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "()F", "Lv/i;", "getAnimationSpec$material_release", "()Lv/i;", "b", "Z", "k", "()Z", "Landroidx/compose/material/c;", "Landroidx/compose/material/c;", "d", "()Landroidx/compose/material/c;", "anchoredDraggableState", "e", "()Landroidx/compose/material/g2;", "currentValue", "h", "targetValue", "g", "getProgress$annotations", "()V", "progress", "l", "isVisible", PhoneLaunchActivity.TAG, "hasHalfExpandedState", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.f2 */
/* loaded from: classes.dex */
public final class C2738f2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f14586e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> animationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isSkipHalfExpanded;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2718c<EnumC2743g2> anchoredDraggableState;

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/g2;", "it", "", "invoke", "(Landroidx/compose/material/g2;)Ljava/lang/Boolean;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.f2$a */
    public static final class a extends Lambda implements Function1<EnumC2743g2, Boolean> {

        /* renamed from: d */
        public static final a f14590d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull EnumC2743g2 enumC2743g2) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/material/f2$b;", "", "<init>", "()V", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/g2;", "", "confirmValueChange", "skipHalfExpanded", "Ll2/d;", "density", "Lx0/k;", "Landroidx/compose/material/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/i;Lkotlin/jvm/functions/Function1;ZLl2/d;)Lx0/k;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.f2$b, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/material/f2;", "it", "Landroidx/compose/material/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/material/f2;)Landroidx/compose/material/g2;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.f2$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC81235m, C2738f2, EnumC2743g2> {

            /* renamed from: d */
            public static final a f14591d = new a();

            public a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC2743g2 invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2738f2 c2738f2) {
                return c2738f2.m10805e();
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/g2;", "it", "Landroidx/compose/material/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/g2;)Landroidx/compose/material/f2;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.f2$b$b, reason: collision with other inner class name */
        public static final class C89169b extends Lambda implements Function1<EnumC2743g2, C2738f2> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC42755d f14592d;

            /* renamed from: e */
            public final /* synthetic */ Function1<EnumC2743g2, Boolean> f14593e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC76910i<Float> f14594f;

            /* renamed from: g */
            public final /* synthetic */ boolean f14595g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89169b(InterfaceC42755d interfaceC42755d, Function1<? super EnumC2743g2, Boolean> function1, InterfaceC76910i<Float> interfaceC76910i, boolean z14) {
                super(1);
                this.f14592d = interfaceC42755d;
                this.f14593e = function1;
                this.f14594f = interfaceC76910i;
                this.f14595g = z14;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2738f2 invoke(@NotNull EnumC2743g2 enumC2743g2) {
                return new C2738f2(enumC2743g2, this.f14592d, this.f14593e, this.f14594f, this.f14595g);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2738f2, ?> m10815a(@NotNull InterfaceC76910i<Float> animationSpec, @NotNull Function1<? super EnumC2743g2, Boolean> confirmValueChange, boolean skipHalfExpanded, @NotNull InterfaceC42755d density) {
            return C81234l.m256829a(a.f14591d, new C89169b(density, confirmValueChange, animationSpec, skipHalfExpanded));
        }

        public Companion() {
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.f2$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14596a;

        static {
            int[] iArr = new int[EnumC2743g2.values().length];
            try {
                iArr[EnumC2743g2.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14596a = iArr;
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.f2$d */
    public static final class d extends Lambda implements Function1<Float, Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f14597d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC42755d interfaceC42755d) {
            super(1);
            this.f14597d = interfaceC42755d;
        }

        @NotNull
        /* renamed from: a */
        public final Float m10818a(float f14) {
            return Float.valueOf(this.f14597d.mo6765w1(C2733e2.f14506a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m10818a(f14.floatValue());
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.f2$e */
    public static final class e extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f14598d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC42755d interfaceC42755d) {
            super(0);
            this.f14598d = interfaceC42755d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f14598d.mo6765w1(C2733e2.f14507b));
        }
    }

    public C2738f2(@NotNull EnumC2743g2 enumC2743g2, @NotNull InterfaceC42755d interfaceC42755d, @NotNull Function1<? super EnumC2743g2, Boolean> function1, @NotNull InterfaceC76910i<Float> interfaceC76910i, boolean z14) {
        this.animationSpec = interfaceC76910i;
        this.isSkipHalfExpanded = z14;
        this.anchoredDraggableState = new C2718c<>(enumC2743g2, new d(interfaceC42755d), new e(interfaceC42755d), interfaceC76910i, function1);
        if (z14 && enumC2743g2 == EnumC2743g2.HalfExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m10801b(C2738f2 c2738f2, EnumC2743g2 enumC2743g2, float f14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = c2738f2.anchoredDraggableState.m10674v();
        }
        return c2738f2.m10802a(enumC2743g2, f14, continuation);
    }

    /* renamed from: a */
    public final Object m10802a(@NotNull EnumC2743g2 enumC2743g2, float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM10616f = C2712b.m10616f(this.anchoredDraggableState, enumC2743g2, f14, continuation);
        return objM10616f == C23268a.m68194g() ? objM10616f : Unit.f159932a;
    }

    /* renamed from: c */
    public final Object m10803c(@NotNull Continuation<? super Unit> continuation) {
        InterfaceC2819u0<EnumC2743g2> interfaceC2819u0M10667o = this.anchoredDraggableState.m10667o();
        EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
        if (!interfaceC2819u0M10667o.mo11195c(enumC2743g2)) {
            return Unit.f159932a;
        }
        Object objM10801b = m10801b(this, enumC2743g2, 0.0f, continuation, 2, null);
        return objM10801b == C23268a.m68194g() ? objM10801b : Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public final C2718c<EnumC2743g2> m10804d() {
        return this.anchoredDraggableState;
    }

    @NotNull
    /* renamed from: e */
    public final EnumC2743g2 m10805e() {
        return this.anchoredDraggableState.m10671s();
    }

    /* renamed from: f */
    public final boolean m10806f() {
        return this.anchoredDraggableState.m10667o().mo11195c(EnumC2743g2.HalfExpanded);
    }

    /* renamed from: g */
    public final float m10807g() {
        return this.anchoredDraggableState.m10676x();
    }

    @NotNull
    /* renamed from: h */
    public final EnumC2743g2 m10808h() {
        return this.anchoredDraggableState.m10677y();
    }

    /* renamed from: i */
    public final Object m10809i(@NotNull Continuation<? super Unit> continuation) {
        if (!m10806f()) {
            return Unit.f159932a;
        }
        Object objM10801b = m10801b(this, EnumC2743g2.HalfExpanded, 0.0f, continuation, 2, null);
        return objM10801b == C23268a.m68194g() ? objM10801b : Unit.f159932a;
    }

    /* renamed from: j */
    public final Object m10810j(@NotNull Continuation<? super Unit> continuation) {
        Object objM10801b = m10801b(this, EnumC2743g2.Hidden, 0.0f, continuation, 2, null);
        return objM10801b == C23268a.m68194g() ? objM10801b : Unit.f159932a;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsSkipHalfExpanded() {
        return this.isSkipHalfExpanded;
    }

    /* renamed from: l */
    public final boolean m10812l() {
        return this.anchoredDraggableState.m10671s() != EnumC2743g2.Hidden;
    }

    /* renamed from: m */
    public final float m10813m() {
        return this.anchoredDraggableState.m10653B();
    }

    /* renamed from: n */
    public final Object m10814n(@NotNull Continuation<? super Unit> continuation) {
        InterfaceC2819u0<EnumC2743g2> interfaceC2819u0M10667o = this.anchoredDraggableState.m10667o();
        EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
        boolean zMo11195c = interfaceC2819u0M10667o.mo11195c(enumC2743g2);
        if (c.f14596a[m10805e().ordinal()] == 1) {
            if (m10806f()) {
                enumC2743g2 = EnumC2743g2.HalfExpanded;
            }
        } else if (!zMo11195c) {
            enumC2743g2 = EnumC2743g2.Hidden;
        }
        Object objM10801b = m10801b(this, enumC2743g2, 0.0f, continuation, 2, null);
        return objM10801b == C23268a.m68194g() ? objM10801b : Unit.f159932a;
    }

    public /* synthetic */ C2738f2(EnumC2743g2 enumC2743g2, InterfaceC42755d interfaceC42755d, Function1 function1, InterfaceC76910i interfaceC76910i, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2743g2, interfaceC42755d, (i14 & 4) != 0 ? a.f14590d : function1, (i14 & 8) != 0 ? C2727d2.f14470a.m10756a() : interfaceC76910i, (i14 & 16) != 0 ? false : z14);
    }
}
