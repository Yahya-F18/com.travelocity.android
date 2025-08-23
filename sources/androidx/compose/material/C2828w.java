package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Chip.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0088\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017¨\u0006$²\u0006\f\u0010\"\u001a\u00020!8\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020!8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "La0/l;", "interactionSource", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/foundation/j;", "border", "Landroidx/compose/material/u;", "colors", "leadingIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/ui/graphics/f2;Landroidx/compose/foundation/j;Landroidx/compose/material/u;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "F", "HorizontalPadding", "b", "LeadingIconStartSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "LeadingIconEndSpacing", "d", "TrailingIconSpacing", "e", "SelectedIconContainerSize", "Landroidx/compose/ui/graphics/Color;", "contentColor", "leadingIconContentColor", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.w */
/* loaded from: classes.dex */
public final class C2828w {

    /* renamed from: c */
    public static final float f15675c;

    /* renamed from: d */
    public static final float f15676d;

    /* renamed from: a */
    public static final float f15673a = C42759h.m134762p(12);

    /* renamed from: b */
    public static final float f15674b = C42759h.m134762p(4);

    /* renamed from: e */
    public static final float f15677e = C42759h.m134762p(24);

    /* compiled from: Chip.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.w$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f15678d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241654o0(interfaceC77038w, C77024i.INSTANCE.m241445a());
        }
    }

    /* compiled from: Chip.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.w$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Color> f15679d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15680e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2818u f15681f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15682g;

        /* renamed from: h */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15683h;

        /* compiled from: Chip.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15684d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2818u f15685e;

            /* renamed from: f */
            public final /* synthetic */ boolean f15686f;

            /* renamed from: g */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15687g;

            /* compiled from: Chip.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.w$b$a$a, reason: collision with other inner class name */
            public static final class C89191a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15688d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC2818u f15689e;

                /* renamed from: f */
                public final /* synthetic */ boolean f15690f;

                /* renamed from: g */
                public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15691g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89191a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC2818u interfaceC2818u, boolean z14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                    super(2);
                    this.f15688d = function2;
                    this.f15689e = interfaceC2818u;
                    this.f15690f = z14;
                    this.f15691g = function3;
                }

                /* renamed from: a */
                public static final long m11245a(InterfaceC53426d3<Color> interfaceC53426d3) {
                    return interfaceC53426d3.getValue().getValue();
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1131213696, i14, -1, "androidx.compose.material.Chip.<anonymous>.<anonymous>.<anonymous> (Chip.kt:113)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7567b(companion, 0.0f, C2823v.f15659a.m11232b(), 1, null), this.f15688d == null ? C2828w.f15673a : C42759h.m134762p(0), 0.0f, C2828w.f15673a, 0.0f, 10, null);
                    C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                    InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                    Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15688d;
                    InterfaceC2818u interfaceC2818u = this.f15689e;
                    boolean z14 = this.f15690f;
                    Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function3 = this.f15691g;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048a, 54);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    if (function2 != null) {
                        interfaceC3048a.mo12271u(2027602924);
                        C2049t1.m7612a(C2043r1.m7557A(companion, C2828w.f15674b), interfaceC3048a, 6);
                        InterfaceC53426d3<Color> interfaceC53426d3Mo10947c = interfaceC2818u.mo10947c(z14, interfaceC3048a, 0);
                        C53482q.m167586b(new C53504v1[]{C2746h0.m10846a().m167645d(Color.m13116j(m11245a(interfaceC53426d3Mo10947c))), C2741g0.m10829a().m167645d(Float.valueOf(Color.m13123q(m11245a(interfaceC53426d3Mo10947c))))}, function2, interfaceC3048a, C53504v1.f214261i);
                        C2049t1.m7612a(C2043r1.m7557A(companion, C2828w.f15675c), interfaceC3048a, 6);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(2028133396);
                        interfaceC3048a.mo12262r();
                    }
                    function3.invoke(c2038p1, interfaceC3048a, 6);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC2818u interfaceC2818u, boolean z14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15684d = function2;
                this.f15685e = interfaceC2818u;
                this.f15686f = z14;
                this.f15687g = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(667535631, i14, -1, "androidx.compose.material.Chip.<anonymous>.<anonymous> (Chip.kt:110)");
                }
                C2711a4.m10602a(C2835x1.f15803a.m11307c(interfaceC3048a, 6).getBody2(), C76975c.m241308e(-1131213696, true, new C89191a(this.f15684d, this.f15685e, this.f15686f, this.f15687g), interfaceC3048a, 54), interfaceC3048a, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<Color> interfaceC53426d3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC2818u interfaceC2818u, boolean z14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f15679d = interfaceC53426d3;
            this.f15680e = function2;
            this.f15681f = interfaceC2818u;
            this.f15682g = z14;
            this.f15683h = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(139076687, i14, -1, "androidx.compose.material.Chip.<anonymous> (Chip.kt:109)");
            }
            C53482q.m167585a(C2741g0.m10829a().m167645d(Float.valueOf(Color.m13123q(C2828w.m11240b(this.f15679d)))), C76975c.m241308e(667535631, true, new a(this.f15680e, this.f15681f, this.f15682g, this.f15683h), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Chip.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.w$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f15692d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15693e;

        /* renamed from: f */
        public final /* synthetic */ boolean f15694f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f15695g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f15696h;

        /* renamed from: i */
        public final /* synthetic */ BorderStroke f15697i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2818u f15698j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15699k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15700l;

        /* renamed from: m */
        public final /* synthetic */ int f15701m;

        /* renamed from: n */
        public final /* synthetic */ int f15702n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC3172f2 interfaceC3172f2, BorderStroke borderStroke, InterfaceC2818u interfaceC2818u, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f15692d = function0;
            this.f15693e = modifier;
            this.f15694f = z14;
            this.f15695g = interfaceC0016l;
            this.f15696h = interfaceC3172f2;
            this.f15697i = borderStroke;
            this.f15698j = interfaceC2818u;
            this.f15699k = function2;
            this.f15700l = function3;
            this.f15701m = i14;
            this.f15702n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2828w.m11239a(this.f15692d, this.f15693e, this.f15694f, this.f15695g, this.f15696h, this.f15697i, this.f15698j, this.f15699k, this.f15700l, interfaceC3048a, C53512x1.m167679a(this.f15701m | 1), this.f15702n);
        }
    }

    static {
        float f14 = 8;
        f15675c = C42759h.m134762p(f14);
        f15676d = C42759h.m134762p(f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11239a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, boolean r34, p002a0.InterfaceC0016l r35, androidx.compose.p019ui.graphics.InterfaceC3172f2 r36, androidx.compose.foundation.BorderStroke r37, androidx.compose.material.InterfaceC2818u r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2828w.m11239a(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, a0.l, androidx.compose.ui.graphics.f2, androidx.compose.foundation.j, androidx.compose.material.u, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final long m11240b(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }
}
