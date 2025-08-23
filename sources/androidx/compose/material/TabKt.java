package androidx.compose.material;

import androidx.compose.animation.C1825m;
import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.selection.C2320b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76931n0;
import kotlin.InterfaceC76972z1;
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
import p196e1.AbstractC23811c;
import p307i2.C33519j;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42774w;
import p396l2.InterfaceC42755d;
import p659v1.C77024i;
import p724x1.TextStyle;

/* compiled from: Tab.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0080\u0001\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001au\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\b\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a8\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001aK\u0010+\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,\"\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.\"\u0014\u00101\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010.\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010.\"\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010.\"\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u0010:\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<²\u0006\f\u0010;\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", TextNodeElement.JSON_PROPERTY_TEXT, IconElement.JSON_PROPERTY_ICON, "La0/l;", "interactionSource", "Landroidx/compose/ui/graphics/Color;", "selectedContentColor", "unselectedContentColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;La0/l;JJLandroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLa0/l;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "activeColor", "inactiveColor", "d", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/layout/c1;", "textOrIconPlaceable", "", "tabHeight", "m", "(Landroidx/compose/ui/layout/c1$a;Landroidx/compose/ui/layout/c1;I)V", "Ll2/d;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "l", "(Landroidx/compose/ui/layout/c1$a;Ll2/d;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;IIII)V", "Ll2/h;", "F", "SmallTabHeight", "LargeTabHeight", "HorizontalTextPadding", "SingleLineTextBaselineWithIcon", "e", "DoubleLineTextBaselineWithIcon", "Ll2/v;", PhoneLaunchActivity.TAG, "J", "IconDistanceFromBaseline", "g", "TextDistanceFromLeadingIcon", "color", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TabKt {

    /* renamed from: a */
    public static final float f13938a = C42759h.m134762p(48);

    /* renamed from: b */
    public static final float f13939b = C42759h.m134762p(72);

    /* renamed from: c */
    public static final float f13940c = C42759h.m134762p(16);

    /* renamed from: d */
    public static final float f13941d = C42759h.m134762p(14);

    /* renamed from: e */
    public static final float f13942e = C42759h.m134762p(6);

    /* renamed from: f */
    public static final long f13943f = C42774w.m134876f(20);

    /* renamed from: g */
    public static final float f13944g = C42759h.m134762p(8);

    /* compiled from: Tab.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TabKt$a */
    public static final class C2693a extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13954d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13955e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2693a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22) {
            super(3);
            this.f13954d = function2;
            this.f13955e = function22;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-178151495, i14, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:114)");
            }
            TabKt.m10570c(this.f13954d, this.f13955e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.TabKt$b */
    public static final class C2694b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f13956d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f13957e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f13958f;

        /* renamed from: g */
        public final /* synthetic */ boolean f13959g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13960h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13961i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f13962j;

        /* renamed from: k */
        public final /* synthetic */ long f13963k;

        /* renamed from: l */
        public final /* synthetic */ long f13964l;

        /* renamed from: m */
        public final /* synthetic */ int f13965m;

        /* renamed from: n */
        public final /* synthetic */ int f13966n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2694b(boolean z14, Function0<Unit> function0, Modifier modifier, boolean z15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, InterfaceC0016l interfaceC0016l, long j14, long j15, int i14, int i15) {
            super(2);
            this.f13956d = z14;
            this.f13957e = function0;
            this.f13958f = modifier;
            this.f13959g = z15;
            this.f13960h = function2;
            this.f13961i = function22;
            this.f13962j = interfaceC0016l;
            this.f13963k = j14;
            this.f13964l = j15;
            this.f13965m = i14;
            this.f13966n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            TabKt.m10568a(this.f13956d, this.f13957e, this.f13958f, this.f13959g, this.f13960h, this.f13961i, this.f13962j, this.f13963k, this.f13964l, interfaceC3048a, C53512x1.m167679a(this.f13965m | 1), this.f13966n);
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.TabKt$c */
    public static final class C2695c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f13967d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13968e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f13969f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC1966l0 f13970g;

        /* renamed from: h */
        public final /* synthetic */ boolean f13971h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f13972i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f13973j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2695c(Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z15, Function0<Unit> function0, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f13967d = modifier;
            this.f13968e = z14;
            this.f13969f = interfaceC0016l;
            this.f13970g = interfaceC1966l0;
            this.f13971h = z15;
            this.f13972i = function0;
            this.f13973j = function3;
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
                C3049b.m12472S(-1237246709, i14, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:237)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C2320b.m8686a(this.f13967d, this.f13968e, this.f13969f, this.f13970g, this.f13971h, C77024i.m241438h(C77024i.INSTANCE.m241451g()), this.f13972i), 0.0f, 1, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f13973j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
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

    /* compiled from: Tab.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.TabKt$d */
    public static final class C2696d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f13974d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f13975e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f13976f;

        /* renamed from: g */
        public final /* synthetic */ boolean f13977g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f13978h;

        /* renamed from: i */
        public final /* synthetic */ long f13979i;

        /* renamed from: j */
        public final /* synthetic */ long f13980j;

        /* renamed from: k */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f13981k;

        /* renamed from: l */
        public final /* synthetic */ int f13982l;

        /* renamed from: m */
        public final /* synthetic */ int f13983m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2696d(boolean z14, Function0<Unit> function0, Modifier modifier, boolean z15, InterfaceC0016l interfaceC0016l, long j14, long j15, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f13974d = z14;
            this.f13975e = function0;
            this.f13976f = modifier;
            this.f13977g = z15;
            this.f13978h = interfaceC0016l;
            this.f13979i = j14;
            this.f13980j = j15;
            this.f13981k = function3;
            this.f13982l = i14;
            this.f13983m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            TabKt.m10569b(this.f13974d, this.f13975e, this.f13976f, this.f13977g, this.f13978h, this.f13979i, this.f13980j, this.f13981k, interfaceC3048a, C53512x1.m167679a(this.f13982l | 1), this.f13983m);
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TabKt$e */
    public static final class C2697e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13984d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2697e(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f13984d = function2;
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
                C3049b.m12472S(-1729014781, i14, -1, "androidx.compose.material.Tab.<anonymous>.<anonymous> (Tab.kt:101)");
            }
            C2711a4.m10602a(TextStyle.m257796c(C2835x1.f15803a.m11307c(interfaceC3048a, 6).getButton(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, C33519j.INSTANCE.m99525a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f13984d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.TabKt$f */
    public static final class C2698f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13985d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13986e;

        /* renamed from: f */
        public final /* synthetic */ int f13987f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2698f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i14) {
            super(2);
            this.f13985d = function2;
            this.f13986e = function22;
            this.f13987f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            TabKt.m10570c(this.f13985d, this.f13986e, interfaceC3048a, C53512x1.m167679a(this.f13987f | 1));
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.TabKt$g */
    public static final class C2699g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f13988d;

        /* renamed from: e */
        public final /* synthetic */ long f13989e;

        /* renamed from: f */
        public final /* synthetic */ boolean f13990f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13991g;

        /* renamed from: h */
        public final /* synthetic */ int f13992h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2699g(long j14, long j15, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f13988d = j14;
            this.f13989e = j15;
            this.f13990f = z14;
            this.f13991g = function2;
            this.f13992h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            TabKt.m10571d(this.f13988d, this.f13989e, this.f13990f, this.f13991g, interfaceC3048a, C53512x1.m167679a(this.f13992h | 1));
        }
    }

    /* compiled from: Tab.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "", "Lv/n0;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TabKt$h */
    public static final class C2700h extends Lambda implements Function3<C76960v1.b<Boolean>, InterfaceC3048a, Integer, InterfaceC76931n0<Color>> {

        /* renamed from: d */
        public static final C2700h f13993d = new C2700h();

        public C2700h() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Color> m10582a(@NotNull C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2120892502);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2120892502, i14, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:270)");
            }
            C76969y1 c76969y1M240973m = bVar.m241227a(Boolean.FALSE, Boolean.TRUE) ? C76914j.m240973m(150, 100, C76927m0.m241043e()) : C76914j.m240974n(100, 0, C76927m0.m241043e(), 2, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240973m;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Color> invoke(C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10582a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10568a(boolean r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, boolean r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, p002a0.InterfaceC0016l r33, long r34, long r36, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabKt.m10568a(boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, a0.l, long, long, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10569b(boolean r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.p019ui.Modifier r34, boolean r35, p002a0.InterfaceC0016l r36, long r37, long r39, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabKt.m10569b(boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, a0.l, long, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m10570c(final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1249848471);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1249848471, i15, -1, "androidx.compose.material.TabBaselineLayout (Tab.kt:302)");
            }
            int i16 = i15 & 14;
            boolean z14 = (i16 == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InterfaceC3321k0() { // from class: androidx.compose.material.TabKt$TabBaselineLayout$2$1

                    /* compiled from: Tab.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                    /* renamed from: androidx.compose.material.TabKt$TabBaselineLayout$2$1$a */
                    public static final class C2692a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                        /* renamed from: d */
                        public final /* synthetic */ AbstractC3298c1 f13947d;

                        /* renamed from: e */
                        public final /* synthetic */ AbstractC3298c1 f13948e;

                        /* renamed from: f */
                        public final /* synthetic */ InterfaceC3327m0 f13949f;

                        /* renamed from: g */
                        public final /* synthetic */ int f13950g;

                        /* renamed from: h */
                        public final /* synthetic */ int f13951h;

                        /* renamed from: i */
                        public final /* synthetic */ Integer f13952i;

                        /* renamed from: j */
                        public final /* synthetic */ Integer f13953j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C2692a(AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, InterfaceC3327m0 interfaceC3327m0, int i14, int i15, Integer num, Integer num2) {
                            super(1);
                            this.f13947d = abstractC3298c1;
                            this.f13948e = abstractC3298c12;
                            this.f13949f = interfaceC3327m0;
                            this.f13950g = i14;
                            this.f13951h = i15;
                            this.f13952i = num;
                            this.f13953j = num2;
                        }

                        /* renamed from: a */
                        public final void m10581a(@NotNull AbstractC3298c1.a aVar) {
                            AbstractC3298c1 abstractC3298c1;
                            AbstractC3298c1 abstractC3298c12 = this.f13947d;
                            if (abstractC3298c12 == null || (abstractC3298c1 = this.f13948e) == null) {
                                if (abstractC3298c12 != null) {
                                    TabKt.m10580m(aVar, abstractC3298c12, this.f13951h);
                                    return;
                                }
                                AbstractC3298c1 abstractC3298c13 = this.f13948e;
                                if (abstractC3298c13 != null) {
                                    TabKt.m10580m(aVar, abstractC3298c13, this.f13951h);
                                    return;
                                }
                                return;
                            }
                            InterfaceC3327m0 interfaceC3327m0 = this.f13949f;
                            int i14 = this.f13950g;
                            int i15 = this.f13951h;
                            Integer num = this.f13952i;
                            Intrinsics.m123812g(num);
                            int iIntValue = num.intValue();
                            Integer num2 = this.f13953j;
                            Intrinsics.m123812g(num2);
                            TabKt.m10579l(aVar, interfaceC3327m0, abstractC3298c12, abstractC3298c1, i14, i15, iIntValue, num2.intValue());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                            m10581a(aVar);
                            return Unit.f159932a;
                        }
                    }

                    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                    @NotNull
                    /* renamed from: c */
                    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0;
                        AbstractC3298c1 abstractC3298c1Mo14089Y02;
                        if (function2 != null) {
                            int size = list.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                InterfaceC3318j0 interfaceC3318j0 = list.get(i17);
                                if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), TextNodeElement.JSON_PROPERTY_TEXT)) {
                                    abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        abstractC3298c1Mo14089Y0 = null;
                        if (function22 != null) {
                            int size2 = list.size();
                            for (int i18 = 0; i18 < size2; i18++) {
                                InterfaceC3318j0 interfaceC3318j02 = list.get(i18);
                                if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), IconElement.JSON_PROPERTY_ICON)) {
                                    abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(j14);
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        abstractC3298c1Mo14089Y02 = null;
                        int iMax = Math.max(abstractC3298c1Mo14089Y0 != null ? abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0, abstractC3298c1Mo14089Y02 != null ? abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0);
                        int iMo6757S0 = interfaceC3327m0.mo6757S0((abstractC3298c1Mo14089Y0 == null || abstractC3298c1Mo14089Y02 == null) ? TabKt.f13938a : TabKt.f13939b);
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMax, iMo6757S0, null, new C2692a(abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, interfaceC3327m0, iMax, iMo6757S0, abstractC3298c1Mo14089Y0 != null ? Integer.valueOf(abstractC3298c1Mo14089Y0.mo14137Z0(C3293b.m13969a())) : null, abstractC3298c1Mo14089Y0 != null ? Integer.valueOf(abstractC3298c1Mo14089Y0.mo14137Z0(C3293b.m13970b())) : null), 4, null);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            if (function2 != null) {
                interfaceC3048aMo12172C.mo12271u(-238754006);
                Modifier modifierM7350m = C1998d1.m7350m(C3352y.m14165b(companion, TextNodeElement.JSON_PROPERTY_TEXT), f13940c, 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i16));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-238605051);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (function22 != null) {
                interfaceC3048aMo12172C.mo12271u(-238572036);
                Modifier modifierM14165b = C3352y.m14165b(companion, IconElement.JSON_PROPERTY_ICON);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14165b);
                Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                function22.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-238501883);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2698f(function2, function22, i14));
        }
    }

    /* renamed from: d */
    public static final void m10571d(long j14, long j15, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        boolean z15;
        InterfaceC76972z1 interfaceC76972z1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-405571117);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12286z(j14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        } else {
            z15 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-405571117, i15, -1, "androidx.compose.material.TabTransition (Tab.kt:266)");
            }
            int i16 = i15 >> 6;
            C76960v1 c76960v1M241262g = C76963w1.m241262g(Boolean.valueOf(z15), null, interfaceC3048aMo12172C, i16 & 14, 2);
            C2700h c2700h = C2700h.f13993d;
            boolean zBooleanValue = ((Boolean) c76960v1M241262g.m241205o()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1445938070);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1445938070, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:284)");
            }
            long j16 = zBooleanValue ? j14 : j15;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC23811c abstractC23811cM13125s = Color.m13125s(j16);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(abstractC23811cM13125s);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = (InterfaceC76972z1) C1825m.m6459a(Color.INSTANCE).invoke(abstractC23811cM13125s);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC76972z1 interfaceC76972z12 = (InterfaceC76972z1) objMo12199O;
            boolean zBooleanValue2 = ((Boolean) c76960v1M241262g.m241198h()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1445938070);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1445938070, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:284)");
            }
            long j17 = zBooleanValue2 ? j14 : j15;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048aMo12172C.mo12262r();
            Color colorM13116j = Color.m13116j(j17);
            boolean zBooleanValue3 = ((Boolean) c76960v1M241262g.m241205o()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1445938070);
            if (C3049b.m12463J()) {
                interfaceC76972z1 = interfaceC76972z12;
                C3049b.m12472S(1445938070, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:284)");
            } else {
                interfaceC76972z1 = interfaceC76972z12;
            }
            long j18 = zBooleanValue3 ? j14 : j15;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M241259d = C76963w1.m241259d(c76960v1M241262g, colorM13116j, Color.m13116j(j18), c2700h.invoke(c76960v1M241262g.m241203m(), interfaceC3048aMo12172C, 0), interfaceC76972z1, "ColorAnimation", interfaceC3048aMo12172C, 0);
            C53482q.m167586b(new C53504v1[]{C2746h0.m10846a().m167645d(Color.m13116j(Color.m13120n(m10572e(interfaceC53426d3M241259d), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), C2741g0.m10829a().m167645d(Float.valueOf(Color.m13123q(m10572e(interfaceC53426d3M241259d))))}, function2, interfaceC3048aMo12172C, (i16 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2699g(j14, j15, z15, function2, i14));
        }
    }

    /* renamed from: e */
    public static final long m10572e(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    /* renamed from: l */
    public static final void m10579l(AbstractC3298c1.a aVar, InterfaceC42755d interfaceC42755d, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, int i14, int i15, int i16, int i17) {
        int iMo6757S0 = interfaceC42755d.mo6757S0(i16 == i17 ? f13941d : f13942e) + interfaceC42755d.mo6757S0(C2799q3.f15321a.m11123c());
        int i18 = (abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC42755d.mo6755B1(f13943f)) - i16;
        int i19 = (i15 - i17) - iMo6757S0;
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (i14 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, i19, 0.0f, 4, null);
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, (i14 - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, i19 - i18, 0.0f, 4, null);
    }

    /* renamed from: m */
    public static final void m10580m(AbstractC3298c1.a aVar, AbstractC3298c1 abstractC3298c1, int i14) {
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, 0, (i14 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
    }
}
