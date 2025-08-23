package androidx.compose.material;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p396l2.InterfaceC42755d;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: Drawer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u001cR\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\"¨\u0006("}, m122960d2 = {"Landroidx/compose/material/z0;", "", "Landroidx/compose/material/a1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Landroidx/compose/material/a1;Lkotlin/jvm/functions/Function1;)V", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "", "i", "()F", "Ll2/d;", "h", "()Ll2/d;", "Landroidx/compose/material/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/material/c;", "anchoredDraggableState", "Ll2/d;", "getDensity$material_release", "j", "(Ll2/d;)V", "density", PhoneLaunchActivity.TAG, "()Z", "isOpen", "d", "()Landroidx/compose/material/a1;", "currentValue", "e", "getTargetValue$annotations", "()V", "targetValue", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.z0 */
/* loaded from: classes.dex */
public final class C2844z0 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2718c<EnumC2708a1> anchoredDraggableState;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC42755d density;

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/material/z0$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material/a1;", "", "confirmStateChange", "Lx0/k;", "Landroidx/compose/material/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Lx0/k;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.z0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/material/z0;", "it", "Landroidx/compose/material/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/material/z0;)Landroidx/compose/material/a1;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.z0$a$a, reason: collision with other inner class name */
        public static final class C89199a extends Lambda implements Function2<InterfaceC81235m, C2844z0, EnumC2708a1> {

            /* renamed from: d */
            public static final C89199a f15994d = new C89199a();

            public C89199a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC2708a1 invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2844z0 c2844z0) {
                return c2844z0.m11373d();
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/a1;", "it", "Landroidx/compose/material/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/a1;)Landroidx/compose/material/z0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.z0$a$b */
        public static final class b extends Lambda implements Function1<EnumC2708a1, C2844z0> {

            /* renamed from: d */
            public final /* synthetic */ Function1<EnumC2708a1, Boolean> f15995d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super EnumC2708a1, Boolean> function1) {
                super(1);
                this.f15995d = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2844z0 invoke(@NotNull EnumC2708a1 enumC2708a1) {
                return new C2844z0(enumC2708a1, this.f15995d);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2844z0, EnumC2708a1> m11380a(@NotNull Function1<? super EnumC2708a1, Boolean> confirmStateChange) {
            return C81234l.m256829a(C89199a.f15994d, new b(confirmStateChange));
        }

        public Companion() {
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.z0$b */
    public static final class b extends Lambda implements Function1<Float, Float> {
        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m11383a(float f14) {
            return Float.valueOf(C2844z0.this.m11377h().mo6765w1(C2839y0.f15899b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m11383a(f14.floatValue());
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.z0$c */
    public static final class c extends Lambda implements Function0<Float> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C2844z0.this.m11377h().mo6765w1(C2839y0.f15900c));
        }
    }

    public C2844z0(@NotNull EnumC2708a1 enumC2708a1, @NotNull Function1<? super EnumC2708a1, Boolean> function1) {
        this.anchoredDraggableState = new C2718c<>(enumC2708a1, new b(), new c(), C2839y0.f15901d, function1);
    }

    /* renamed from: b */
    public final Object m11371b(@NotNull Continuation<? super Unit> continuation) {
        Object objM10617g = C2712b.m10617g(this.anchoredDraggableState, EnumC2708a1.Closed, 0.0f, continuation, 2, null);
        return objM10617g == C23268a.m68194g() ? objM10617g : Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public final C2718c<EnumC2708a1> m11372c() {
        return this.anchoredDraggableState;
    }

    @NotNull
    /* renamed from: d */
    public final EnumC2708a1 m11373d() {
        return this.anchoredDraggableState.m10671s();
    }

    @NotNull
    /* renamed from: e */
    public final EnumC2708a1 m11374e() {
        return this.anchoredDraggableState.m10677y();
    }

    /* renamed from: f */
    public final boolean m11375f() {
        return m11373d() == EnumC2708a1.Open;
    }

    /* renamed from: g */
    public final Object m11376g(@NotNull Continuation<? super Unit> continuation) {
        Object objM10617g = C2712b.m10617g(this.anchoredDraggableState, EnumC2708a1.Open, 0.0f, continuation, 2, null);
        return objM10617g == C23268a.m68194g() ? objM10617g : Unit.f159932a;
    }

    /* renamed from: h */
    public final InterfaceC42755d m11377h() {
        InterfaceC42755d interfaceC42755d = this.density;
        if (interfaceC42755d != null) {
            return interfaceC42755d;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }

    /* renamed from: i */
    public final float m11378i() {
        return this.anchoredDraggableState.m10653B();
    }

    /* renamed from: j */
    public final void m11379j(InterfaceC42755d interfaceC42755d) {
        this.density = interfaceC42755d;
    }
}
