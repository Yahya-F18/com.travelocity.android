package androidx.compose.material;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C76888c1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76960v1;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76931n0;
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

/* compiled from: Menu.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aV\u0010\u000f\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a`\u0010\u0019\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!\"\u001a\u0010&\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010%\"\u0014\u0010(\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!\"\u001a\u0010*\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b)\u0010%\"\u0014\u0010,\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010!\"\u0014\u0010.\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!\"\u0014\u00100\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010!¨\u00064²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0002018\nX\u008a\u0084\u0002"}, m122960d2 = {"Lv/c1;", "", "expandedStates", "Ln0/i1;", "Landroidx/compose/ui/graphics/n2;", "transformOriginState", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/c1;Ln0/i1;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onClick", "enabled", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "La0/l;", "interactionSource", "Landroidx/compose/foundation/layout/o1;", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/f1;La0/l;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ll2/p;", "parentBounds", "menuBounds", "h", "(Ll2/p;Ll2/p;)J", "Ll2/h;", "F", "MenuElevation", "b", "j", "()F", "MenuVerticalMargin", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DropdownMenuItemHorizontalPadding", "i", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", PhoneLaunchActivity.TAG, "DropdownMenuItemDefaultMaxWidth", "g", "DropdownMenuItemDefaultMinHeight", "", "scale", "alpha", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.b2 */
/* loaded from: classes.dex */
public final class C2715b2 {

    /* renamed from: a */
    public static final float f14137a;

    /* renamed from: b */
    public static final float f14138b;

    /* renamed from: d */
    public static final float f14140d;

    /* renamed from: g */
    public static final float f14143g;

    /* renamed from: c */
    public static final float f14139c = C42759h.m134762p(16);

    /* renamed from: e */
    public static final float f14141e = C42759h.m134762p(112);

    /* renamed from: f */
    public static final float f14142f = C42759h.m134762p(280);

    /* compiled from: Menu.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.b2$a */
    public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f14144d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f14145e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Float> f14146f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<C3204n2> interfaceC53449i1, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32) {
            super(1);
            this.f14144d = interfaceC53449i1;
            this.f14145e = interfaceC53426d3;
            this.f14146f = interfaceC53426d32;
        }

        /* renamed from: a */
        public final void m10637a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            interfaceC3247z0.mo13171j(C2715b2.m10628b(this.f14145e));
            interfaceC3247z0.mo13174l(C2715b2.m10628b(this.f14145e));
            interfaceC3247z0.mo13162c(C2715b2.m10629c(this.f14146f));
            interfaceC3247z0.mo13159W(this.f14144d.getValue().getPackedValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m10637a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.b2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f14147d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f14148e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14149f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, ScrollState scrollState, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f14147d = modifier;
            this.f14148e = scrollState;
            this.f14149f = function3;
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
                C3049b.m12472S(895555282, i14, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:122)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C2042r0.m7556b(C1998d1.m7350m(this.f14147d, 0.0f, C2715b2.m10635i(), 1, null), EnumC2048t0.Max), this.f14148e, false, null, false, 14, null);
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f14149f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            function3.invoke(C2044s.f10280a, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.b2$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76888c1<Boolean> f14150d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f14151e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f14152f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f14153g;

        /* renamed from: h */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14154h;

        /* renamed from: i */
        public final /* synthetic */ int f14155i;

        /* renamed from: j */
        public final /* synthetic */ int f14156j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C76888c1<Boolean> c76888c1, InterfaceC53449i1<C3204n2> interfaceC53449i1, ScrollState scrollState, Modifier modifier, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f14150d = c76888c1;
            this.f14151e = interfaceC53449i1;
            this.f14152f = scrollState;
            this.f14153g = modifier;
            this.f14154h = function3;
            this.f14155i = i14;
            this.f14156j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2715b2.m10627a(this.f14150d, this.f14151e, this.f14152f, this.f14153g, this.f14154h, interfaceC3048a, C53512x1.m167679a(this.f14155i | 1), this.f14156j);
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.b2$d */
    public static final class d extends Lambda implements Function3<C76960v1.b<Boolean>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public static final d f14157d = new d();

        public d() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m10638a(@NotNull C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2065494304);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2065494304, i14, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:96)");
            }
            C76969y1 c76969y1M240974n = bVar.m241227a(Boolean.FALSE, Boolean.TRUE) ? C76914j.m240974n(30, 0, null, 6, null) : C76914j.m240974n(75, 0, null, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10638a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.b2$e */
    public static final class e extends Lambda implements Function3<C76960v1.b<Boolean>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public static final e f14158d = new e();

        public e() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m10639a(@NotNull C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-800950068);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-800950068, i14, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:70)");
            }
            C76969y1 c76969y1M240974n = bVar.m241227a(Boolean.FALSE, Boolean.TRUE) ? C76914j.m240974n(Constants.SWIPE_MIN_DISTANCE, 0, C76927m0.m241044f(), 2, null) : C76914j.m240974n(1, 74, null, 4, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10639a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.b2$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f14159d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f14160e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2035o1 f14161f;

        /* compiled from: Menu.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.b2$f$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f14162d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2035o1 f14163e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC2035o1 interfaceC2035o1) {
                super(2);
                this.f14162d = function3;
                this.f14163e = interfaceC2035o1;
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
                    C3049b.m12472S(-1705995688, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                }
                this.f14162d.invoke(this.f14163e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(boolean z14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC2035o1 interfaceC2035o1) {
            super(2);
            this.f14159d = z14;
            this.f14160e = function3;
            this.f14161f = interfaceC2035o1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            float fM10792b;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
            }
            if (this.f14159d) {
                interfaceC3048a.mo12271u(-187009902);
                fM10792b = C2736f0.f14579a.m10793c(interfaceC3048a, 6);
            } else {
                interfaceC3048a.mo12271u(-187009162);
                fM10792b = C2736f0.f14579a.m10792b(interfaceC3048a, 6);
            }
            interfaceC3048a.mo12262r();
            C53482q.m167585a(C2741g0.m10829a().m167645d(Float.valueOf(fM10792b)), C76975c.m241308e(-1705995688, true, new a(this.f14160e, this.f14161f), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Menu.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.b2$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f14164d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14165e;

        /* renamed from: f */
        public final /* synthetic */ boolean f14166f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f14167g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f14168h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f14169i;

        /* renamed from: j */
        public final /* synthetic */ int f14170j;

        /* renamed from: k */
        public final /* synthetic */ int f14171k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC2006f1 interfaceC2006f1, InterfaceC0016l interfaceC0016l, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f14164d = function0;
            this.f14165e = modifier;
            this.f14166f = z14;
            this.f14167g = interfaceC2006f1;
            this.f14168h = interfaceC0016l;
            this.f14169i = function3;
            this.f14170j = i14;
            this.f14171k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2715b2.m10630d(this.f14164d, this.f14165e, this.f14166f, this.f14167g, this.f14168h, this.f14169i, interfaceC3048a, C53512x1.m167679a(this.f14170j | 1), this.f14171k);
        }
    }

    static {
        float f14 = 8;
        f14137a = C42759h.m134762p(f14);
        float f15 = 48;
        f14138b = C42759h.m134762p(f15);
        f14140d = C42759h.m134762p(f14);
        f14143g = C42759h.m134762p(f15);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10627a(@org.jetbrains.annotations.NotNull kotlin.C76888c1<java.lang.Boolean> r21, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<androidx.compose.p019ui.graphics.C3204n2> r22, @org.jetbrains.annotations.NotNull androidx.compose.foundation.ScrollState r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2715b2.m10627a(v.c1, n0.i1, androidx.compose.foundation.ScrollState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final float m10628b(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: c */
    public static final float m10629c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0166  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10630d(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, boolean r24, androidx.compose.foundation.layout.InterfaceC2006f1 r25, p002a0.InterfaceC0016l r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2715b2.m10630d(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.layout.f1, a0.l, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m10634h(@org.jetbrains.annotations.NotNull p396l2.C42767p r5, @org.jetbrains.annotations.NotNull p396l2.C42767p r6) {
        /*
            int r0 = r6.getLeft()
            int r1 = r5.getRight()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.getRight()
            int r1 = r5.getLeft()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.m134834l()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.getLeft()
            int r1 = r6.getLeft()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getRight()
            int r4 = r6.getRight()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.getLeft()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.m134834l()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.getTop()
            int r4 = r5.getBottom()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.getBottom()
            int r4 = r5.getTop()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.m134828f()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.getTop()
            int r2 = r6.getTop()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getBottom()
            int r2 = r6.getBottom()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.getTop()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r6 = r6.m134828f()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = androidx.compose.p019ui.graphics.C3208o2.m13518a(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2715b2.m10634h(l2.p, l2.p):long");
    }

    /* renamed from: i */
    public static final float m10635i() {
        return f14140d;
    }

    /* renamed from: j */
    public static final float m10636j() {
        return f14138b;
    }
}
