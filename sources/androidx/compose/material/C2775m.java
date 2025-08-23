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

/* compiled from: BottomSheetScaffold.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006!"}, m122960d2 = {"Landroidx/compose/material/m;", "", "Landroidx/compose/material/n;", "initialValue", "Ll2/d;", "density", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "<init>", "(Landroidx/compose/material/n;Ll2/d;Lv/i;Lkotlin/jvm/functions/Function1;)V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "()F", "Landroidx/compose/material/c;", "Landroidx/compose/material/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/material/c;", "anchoredDraggableState", "d", "()Landroidx/compose/material/n;", "currentValue", PhoneLaunchActivity.TAG, "()Z", "isExpanded", "e", "isCollapsed", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.m */
/* loaded from: classes.dex */
public final class C2775m {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2718c<EnumC2780n> anchoredDraggableState;

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u000e\u0012\u0002\b\u00030\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/material/m$a;", "", "<init>", "()V", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/n;", "", "confirmStateChange", "Ll2/d;", "density", "Lx0/k;", "Landroidx/compose/material/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/i;Lkotlin/jvm/functions/Function1;Ll2/d;)Lx0/k;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.m$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/material/m;", "it", "Landroidx/compose/material/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/material/m;)Landroidx/compose/material/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.m$a$a, reason: collision with other inner class name */
        public static final class C89180a extends Lambda implements Function2<InterfaceC81235m, C2775m, EnumC2780n> {

            /* renamed from: d */
            public static final C89180a f15075d = new C89180a();

            public C89180a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC2780n invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2775m c2775m) {
                return c2775m.m11001c().m10671s();
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/n;", "it", "Landroidx/compose/material/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/n;)Landroidx/compose/material/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.m$a$b */
        public static final class b extends Lambda implements Function1<EnumC2780n, C2775m> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC42755d f15076d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC76910i<Float> f15077e;

            /* renamed from: f */
            public final /* synthetic */ Function1<EnumC2780n, Boolean> f15078f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC42755d interfaceC42755d, InterfaceC76910i<Float> interfaceC76910i, Function1<? super EnumC2780n, Boolean> function1) {
                super(1);
                this.f15076d = interfaceC42755d;
                this.f15077e = interfaceC76910i;
                this.f15078f = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2775m invoke(@NotNull EnumC2780n enumC2780n) {
                return new C2775m(enumC2780n, this.f15076d, this.f15077e, this.f15078f);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2775m, ?> m11006a(@NotNull InterfaceC76910i<Float> animationSpec, @NotNull Function1<? super EnumC2780n, Boolean> confirmStateChange, @NotNull InterfaceC42755d density) {
            return C81234l.m256829a(C89180a.f15075d, new b(density, animationSpec, confirmStateChange));
        }

        public Companion() {
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.m$b */
    public static final class b extends Lambda implements Function1<Float, Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f15079d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC42755d interfaceC42755d) {
            super(1);
            this.f15079d = interfaceC42755d;
        }

        @NotNull
        /* renamed from: a */
        public final Float m11009a(float f14) {
            return Float.valueOf(this.f15079d.mo6765w1(C2765k.f14828b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m11009a(f14.floatValue());
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.m$c */
    public static final class c extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f15080d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC42755d interfaceC42755d) {
            super(0);
            this.f15080d = interfaceC42755d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f15080d.mo6765w1(C2765k.f14829c));
        }
    }

    public C2775m(@NotNull EnumC2780n enumC2780n, @NotNull InterfaceC42755d interfaceC42755d, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Function1<? super EnumC2780n, Boolean> function1) {
        this.anchoredDraggableState = new C2718c<>(enumC2780n, new b(interfaceC42755d), new c(interfaceC42755d), interfaceC76910i, function1);
    }

    /* renamed from: a */
    public final Object m10999a(@NotNull Continuation<? super Unit> continuation) {
        Object objM10617g = C2712b.m10617g(this.anchoredDraggableState, EnumC2780n.Collapsed, 0.0f, continuation, 2, null);
        return objM10617g == C23268a.m68194g() ? objM10617g : Unit.f159932a;
    }

    /* renamed from: b */
    public final Object m11000b(@NotNull Continuation<? super Unit> continuation) {
        InterfaceC2819u0<EnumC2780n> interfaceC2819u0M10667o = this.anchoredDraggableState.m10667o();
        EnumC2780n enumC2780n = EnumC2780n.Expanded;
        if (!interfaceC2819u0M10667o.mo11195c(enumC2780n)) {
            enumC2780n = EnumC2780n.Collapsed;
        }
        Object objM10617g = C2712b.m10617g(this.anchoredDraggableState, enumC2780n, 0.0f, continuation, 2, null);
        return objM10617g == C23268a.m68194g() ? objM10617g : Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public final C2718c<EnumC2780n> m11001c() {
        return this.anchoredDraggableState;
    }

    @NotNull
    /* renamed from: d */
    public final EnumC2780n m11002d() {
        return this.anchoredDraggableState.m10671s();
    }

    /* renamed from: e */
    public final boolean m11003e() {
        return this.anchoredDraggableState.m10671s() == EnumC2780n.Collapsed;
    }

    /* renamed from: f */
    public final boolean m11004f() {
        return this.anchoredDraggableState.m10671s() == EnumC2780n.Expanded;
    }

    /* renamed from: g */
    public final float m11005g() {
        return this.anchoredDraggableState.m10653B();
    }
}
