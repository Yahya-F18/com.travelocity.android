package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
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
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008c\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008c\u0001\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "La0/l;", "interactionSource", "Landroidx/compose/material/q;", "elevation", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/foundation/j;", "border", "Landroidx/compose/material/o;", "colors", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/material/q;Landroidx/compose/ui/graphics/f2;Landroidx/compose/foundation/j;Landroidx/compose/material/o;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/ui/graphics/Color;", "contentColor", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.s */
/* loaded from: classes.dex */
public final class C2808s {

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.s$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f15441d = new a();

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

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.s$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Color> f15442d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f15443e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15444f;

        /* compiled from: Button.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.s$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2006f1 f15445d;

            /* renamed from: e */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15446e;

            /* compiled from: Button.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.s$b$a$a, reason: collision with other inner class name */
            public static final class C89190a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2006f1 f15447d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15448e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89190a(InterfaceC2006f1 interfaceC2006f1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                    super(2);
                    this.f15447d = interfaceC2006f1;
                    this.f15448e = function3;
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
                        C3049b.m12472S(-630330208, i14, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:122)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C2790p c2790p = C2790p.f15262a;
                    Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7566a(companion, c2790p.m11097e(), c2790p.m11096d()), this.f15447d);
                    C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                    InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                    Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function3 = this.f15448e;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
                    function3.invoke(C2038p1.f10238a, interfaceC3048a, 6);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC2006f1 interfaceC2006f1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15445d = interfaceC2006f1;
                this.f15446e = function3;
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
                    C3049b.m12472S(-1699085201, i14, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:119)");
                }
                C2711a4.m10602a(C2835x1.f15803a.m11307c(interfaceC3048a, 6).getButton(), C76975c.m241308e(-630330208, true, new C89190a(this.f15445d, this.f15446e), interfaceC3048a, 54), interfaceC3048a, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<Color> interfaceC53426d3, InterfaceC2006f1 interfaceC2006f1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f15442d = interfaceC53426d3;
            this.f15443e = interfaceC2006f1;
            this.f15444f = function3;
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
                C3049b.m12472S(7524271, i14, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:118)");
            }
            C53482q.m167585a(C2741g0.m10829a().m167645d(Float.valueOf(Color.m13123q(C2808s.m11168b(this.f15442d)))), C76975c.m241308e(-1699085201, true, new a(this.f15443e, this.f15444f), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Button.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.s$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f15449d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15450e;

        /* renamed from: f */
        public final /* synthetic */ boolean f15451f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f15452g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2795q f15453h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3172f2 f15454i;

        /* renamed from: j */
        public final /* synthetic */ BorderStroke f15455j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC2785o f15456k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2006f1 f15457l;

        /* renamed from: m */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f15458m;

        /* renamed from: n */
        public final /* synthetic */ int f15459n;

        /* renamed from: o */
        public final /* synthetic */ int f15460o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2795q interfaceC2795q, InterfaceC3172f2 interfaceC3172f2, BorderStroke borderStroke, InterfaceC2785o interfaceC2785o, InterfaceC2006f1 interfaceC2006f1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f15449d = function0;
            this.f15450e = modifier;
            this.f15451f = z14;
            this.f15452g = interfaceC0016l;
            this.f15453h = interfaceC2795q;
            this.f15454i = interfaceC3172f2;
            this.f15455j = borderStroke;
            this.f15456k = interfaceC2785o;
            this.f15457l = interfaceC2006f1;
            this.f15458m = function3;
            this.f15459n = i14;
            this.f15460o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2808s.m11167a(this.f15449d, this.f15450e, this.f15451f, this.f15452g, this.f15453h, this.f15454i, this.f15455j, this.f15456k, this.f15457l, this.f15458m, interfaceC3048a, C53512x1.m167679a(this.f15459n | 1), this.f15460o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11167a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.p019ui.Modifier r36, boolean r37, p002a0.InterfaceC0016l r38, androidx.compose.material.InterfaceC2795q r39, androidx.compose.p019ui.graphics.InterfaceC3172f2 r40, androidx.compose.foundation.BorderStroke r41, androidx.compose.material.InterfaceC2785o r42, androidx.compose.foundation.layout.InterfaceC2006f1 r43, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2808s.m11167a(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, a0.l, androidx.compose.material.q, androidx.compose.ui.graphics.f2, androidx.compose.foundation.j, androidx.compose.material.o, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final long m11168b(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    /* renamed from: c */
    public static final void m11169c(@NotNull Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2795q interfaceC2795q, InterfaceC3172f2 interfaceC3172f2, BorderStroke borderStroke, InterfaceC2785o interfaceC2785o, InterfaceC2006f1 interfaceC2006f1, @NotNull Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 4) != 0 ? true : z14;
        InterfaceC0016l interfaceC0016l2 = (i15 & 8) != 0 ? null : interfaceC0016l;
        InterfaceC2795q interfaceC2795q2 = (i15 & 16) != 0 ? null : interfaceC2795q;
        InterfaceC3172f2 small = (i15 & 32) != 0 ? C2835x1.f15803a.m11306b(interfaceC3048a, 6).getSmall() : interfaceC3172f2;
        BorderStroke borderStrokeM11098f = (i15 & 64) != 0 ? C2790p.f15262a.m11098f(interfaceC3048a, 6) : borderStroke;
        InterfaceC2785o interfaceC2785oM11100h = (i15 & 128) != 0 ? C2790p.f15262a.m11100h(0L, 0L, 0L, interfaceC3048a, 3072, 7) : interfaceC2785o;
        InterfaceC2006f1 interfaceC2006f1M11095c = (i15 & 256) != 0 ? C2790p.f15262a.m11095c() : interfaceC2006f1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1776134358, i14, -1, "androidx.compose.material.OutlinedButton (Button.kt:179)");
        }
        m11167a(function0, modifier2, z15, interfaceC0016l2, interfaceC2795q2, small, borderStrokeM11098f, interfaceC2785oM11100h, interfaceC2006f1M11095c, function3, interfaceC3048a, i14 & 2147483646, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: d */
    public static final void m11170d(@NotNull Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2795q interfaceC2795q, InterfaceC3172f2 interfaceC3172f2, BorderStroke borderStroke, InterfaceC2785o interfaceC2785o, InterfaceC2006f1 interfaceC2006f1, @NotNull Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 4) != 0 ? true : z14;
        InterfaceC0016l interfaceC0016l2 = (i15 & 8) != 0 ? null : interfaceC0016l;
        InterfaceC2795q interfaceC2795q2 = (i15 & 16) != 0 ? null : interfaceC2795q;
        InterfaceC3172f2 small = (i15 & 32) != 0 ? C2835x1.f15803a.m11306b(interfaceC3048a, 6).getSmall() : interfaceC3172f2;
        BorderStroke borderStroke2 = (i15 & 64) == 0 ? borderStroke : null;
        InterfaceC2785o interfaceC2785oM11101i = (i15 & 128) != 0 ? C2790p.f15262a.m11101i(0L, 0L, 0L, interfaceC3048a, 3072, 7) : interfaceC2785o;
        InterfaceC2006f1 interfaceC2006f1M11099g = (i15 & 256) != 0 ? C2790p.f15262a.m11099g() : interfaceC2006f1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(288797557, i14, -1, "androidx.compose.material.TextButton (Button.kt:233)");
        }
        m11167a(function0, modifier2, z15, interfaceC0016l2, interfaceC2795q2, small, borderStroke2, interfaceC2785oM11101i, interfaceC2006f1M11099g, function3, interfaceC3048a, i14 & 2147483646, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
