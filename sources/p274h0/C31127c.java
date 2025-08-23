package p274h0;

import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3203n1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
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
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21068n;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: PullRefreshIndicator.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a>\u0010\u001c\u001a\u00020\n*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f\"\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"\"\u0014\u0010%\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001f\"\u0014\u0010&\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f\"\u0014\u0010(\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001f\"\u0014\u0010*\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001f\"\u0014\u0010,\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001f\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063²\u0006\f\u00101\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u00102\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, m122960d2 = {"", "refreshing", "Lh0/g;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "scale", "", "d", "(ZLh0/g;Landroidx/compose/ui/Modifier;JJZLandroidx/compose/runtime/a;II)V", "color", "b", "(Lh0/g;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "progress", "Lh0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lh0/a;", "Lf1/f;", "Landroidx/compose/ui/graphics/l1;", "arrow", "Ld1/i;", "bounds", "alpha", "values", "k", "(Lf1/f;Landroidx/compose/ui/graphics/l1;Ld1/i;JFLh0/a;)V", "Ll2/h;", "F", "IndicatorSize", "Landroidx/compose/foundation/shape/d;", "Landroidx/compose/foundation/shape/d;", "SpinnerShape", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ArcRadius", "StrokeWidth", "e", "ArrowWidth", PhoneLaunchActivity.TAG, "ArrowHeight", "g", "Elevation", "Lv/y1;", "h", "Lv/y1;", "AlphaTween", "showElevation", "targetAlpha", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h0.c */
/* loaded from: classes.dex */
public final class C31127c {

    /* renamed from: a */
    public static final float f116586a = C42759h.m134762p(40);

    /* renamed from: b */
    @NotNull
    public static final RoundedCornerShape f116587b = C2329e.m8723g();

    /* renamed from: c */
    public static final float f116588c = C42759h.m134762p((float) 7.5d);

    /* renamed from: d */
    public static final float f116589d = C42759h.m134762p((float) 2.5d);

    /* renamed from: e */
    public static final float f116590e = C42759h.m134762p(10);

    /* renamed from: f */
    public static final float f116591f = C42759h.m134762p(5);

    /* renamed from: g */
    public static final float f116592g = C42759h.m134762p(6);

    /* renamed from: h */
    @NotNull
    public static final C76969y1<Float> f116593h = C76914j.m240974n(300, 0, C76927m0.m241043e(), 2, null);

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: h0.c$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f116594d = new a();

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
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h0.c$b */
    public static final class b extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C31131g f116595d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f116596e;

        /* renamed from: f */
        public final /* synthetic */ long f116597f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3195l1 f116598g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C31131g c31131g, InterfaceC53426d3<Float> interfaceC53426d3, long j14, InterfaceC3195l1 interfaceC3195l1) {
            super(1);
            this.f116595d = c31131g;
            this.f116596e = interfaceC53426d3;
            this.f116597f = j14;
            this.f116598g = interfaceC3195l1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) throws Throwable {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) throws Throwable {
            long j14;
            InterfaceC26242d interfaceC26242d;
            C31125a c31125aM92815a = C31127c.m92815a(this.f116595d.m92846j());
            float fFloatValue = this.f116596e.getValue().floatValue();
            float rotation = c31125aM92815a.getRotation();
            long j15 = this.f116597f;
            InterfaceC3195l1 interfaceC3195l1 = this.f116598g;
            long jMo77895v0 = interfaceC26244f.mo77895v0();
            InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77872f(rotation, jMo77895v0);
                float fMo6765w1 = interfaceC26244f.mo6765w1(C31127c.f116588c) + (interfaceC26244f.mo6765w1(C31127c.f116589d) / 2.0f);
                C21063i c21063i = new C21063i(C21061g.m61896m(C21068n.m61977b(interfaceC26244f.mo77893d())) - fMo6765w1, C21061g.m61897n(C21068n.m61977b(interfaceC26244f.mo77893d())) - fMo6765w1, C21061g.m61896m(C21068n.m61977b(interfaceC26244f.mo77893d())) + fMo6765w1, C21061g.m61897n(C21068n.m61977b(interfaceC26244f.mo77893d())) + fMo6765w1);
                j14 = jMo77859d;
                interfaceC26242d = drawContext;
                try {
                    try {
                        InterfaceC26244f.m77889n0(interfaceC26244f, j15, c31125aM92815a.getStartAngle(), c31125aM92815a.getEndAngle() - c31125aM92815a.getStartAngle(), false, c21063i.m61935t(), c21063i.m61932q(), fFloatValue, new Stroke(interfaceC26244f.mo6765w1(C31127c.f116589d), 0.0f, C3180h2.INSTANCE.m13361c(), 0, null, 26, null), null, 0, 768, null);
                        C31127c.m92825k(interfaceC26244f, interfaceC3195l1, c21063i, j15, fFloatValue, c31125aM92815a);
                        interfaceC26242d.mo77857b().mo13207n();
                        interfaceC26242d.mo77860e(j14);
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC26242d = interfaceC26242d;
                        j14 = j14;
                        interfaceC26242d.mo77857b().mo13207n();
                        interfaceC26242d.mo77860e(j14);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                j14 = jMo77859d;
                interfaceC26242d = drawContext;
            }
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C31131g f116599d;

        /* renamed from: e */
        public final /* synthetic */ long f116600e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f116601f;

        /* renamed from: g */
        public final /* synthetic */ int f116602g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C31131g c31131g, long j14, Modifier modifier, int i14) {
            super(2);
            this.f116599d = c31131g;
            this.f116600e = j14;
            this.f116601f = modifier;
            this.f116602g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31127c.m92816b(this.f116599d, this.f116600e, this.f116601f, interfaceC3048a, C53512x1.m167679a(this.f116602g | 1));
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.c$d */
    public static final class d extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ C31131g f116603d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C31131g c31131g) {
            super(0);
            this.f116603d = c31131g;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f116603d.m92846j() < 1.0f ? 0.3f : 1.0f);
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "refreshing", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h0.c$e */
    public static final class e extends Lambda implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f116604d;

        /* renamed from: e */
        public final /* synthetic */ C31131g f116605e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j14, C31131g c31131g) {
            super(3);
            this.f116604d = j14;
            this.f116605e = c31131g;
        }

        /* renamed from: a */
        public final void m92826a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12274v(z14) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1853731063, i15, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:105)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            long j14 = this.f116604d;
            C31131g c31131g = this.f116605e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float fM134762p = C42759h.m134762p(C42759h.m134762p(C31127c.f116588c + C31127c.f116589d) * 2);
            if (z14) {
                interfaceC3048a.mo12271u(-1565983018);
                C2773l2.m10966b(C2043r1.m7587v(companion, fM134762p), j14, C31127c.f116589d, 0L, 0, interfaceC3048a, 390, 24);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1565735297);
                C31127c.m92816b(c31131g, j14, C2043r1.m7587v(companion, fM134762p), interfaceC3048a, 384);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m92826a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.c$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f116606d;

        /* renamed from: e */
        public final /* synthetic */ C31131g f116607e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f116608f;

        /* renamed from: g */
        public final /* synthetic */ long f116609g;

        /* renamed from: h */
        public final /* synthetic */ long f116610h;

        /* renamed from: i */
        public final /* synthetic */ boolean f116611i;

        /* renamed from: j */
        public final /* synthetic */ int f116612j;

        /* renamed from: k */
        public final /* synthetic */ int f116613k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, C31131g c31131g, Modifier modifier, long j14, long j15, boolean z15, int i14, int i15) {
            super(2);
            this.f116606d = z14;
            this.f116607e = c31131g;
            this.f116608f = modifier;
            this.f116609g = j14;
            this.f116610h = j15;
            this.f116611i = z15;
            this.f116612j = i14;
            this.f116613k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31127c.m92818d(this.f116606d, this.f116607e, this.f116608f, this.f116609g, this.f116610h, this.f116611i, interfaceC3048a, C53512x1.m167679a(this.f116612j | 1), this.f116613k);
        }
    }

    /* compiled from: PullRefreshIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.c$g */
    public static final class g extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ boolean f116614d;

        /* renamed from: e */
        public final /* synthetic */ C31131g f116615e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, C31131g c31131g) {
            super(0);
            this.f116614d = z14;
            this.f116615e = c31131g;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f116614d || this.f116615e.m92845i() > 0.5f);
        }
    }

    /* renamed from: a */
    public static final C31125a m92815a(float f14) {
        float fMax = (Math.max(Math.min(1.0f, f14) - 0.4f, 0.0f) * 5) / 3;
        float fAbs = Math.abs(f14) - 1.0f;
        float f15 = fAbs >= 0.0f ? fAbs : 0.0f;
        if (f15 > 2.0f) {
            f15 = 2.0f;
        }
        float fPow = (((0.4f * fMax) - 0.25f) + (f15 - (((float) Math.pow(f15, 2)) / 4))) * 0.5f;
        float f16 = 360;
        return new C31125a(fPow, fPow * f16, ((0.8f * fMax) + fPow) * f16, Math.min(1.0f, fMax));
    }

    /* renamed from: b */
    public static final void m92816b(C31131g c31131g, long j14, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-486016981);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c31131g) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-486016981, i15, -1, "androidx.compose.material.pullrefresh.CircularArrowIndicator (PullRefreshIndicator.kt:134)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Object obj = objMo12199O;
            if (objMo12199O == companion.m12453a()) {
                InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
                interfaceC3195l1M13537a.mo13477p(C3203n1.INSTANCE.m13503a());
                interfaceC3048aMo12172C.mo12187I(interfaceC3195l1M13537a);
                obj = interfaceC3195l1M13537a;
            }
            InterfaceC3195l1 interfaceC3195l1 = (InterfaceC3195l1) obj;
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c31131g);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new d(c31131g));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(m92817c((InterfaceC53426d3) objMo12199O2), f116593h, 0.0f, null, null, interfaceC3048aMo12172C, 48, 28);
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, a.f116594d, 1, null);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c31131g) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M240890d) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC3195l1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                b bVar = new b(c31131g, interfaceC53426d3M240890d, j14, interfaceC3195l1);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O3 = bVar;
            }
            C1965l.m7193a(modifierM241498f, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(c31131g, j14, modifier, i14));
        }
    }

    /* renamed from: c */
    public static final float m92817c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92818d(boolean r32, @org.jetbrains.annotations.NotNull p274h0.C31131g r33, androidx.compose.p019ui.Modifier r34, long r35, long r37, boolean r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p274h0.C31127c.m92818d(boolean, h0.g, androidx.compose.ui.Modifier, long, long, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final boolean m92819e(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m92825k(InterfaceC26244f interfaceC26244f, InterfaceC3195l1 interfaceC3195l1, C21063i c21063i, long j14, float f14, C31125a c31125a) {
        interfaceC3195l1.reset();
        interfaceC3195l1.mo13464a(0.0f, 0.0f);
        float f15 = f116590e;
        interfaceC3195l1.mo13465b(interfaceC26244f.mo6765w1(f15) * c31125a.getScale(), 0.0f);
        interfaceC3195l1.mo13465b((interfaceC26244f.mo6765w1(f15) * c31125a.getScale()) / 2, interfaceC26244f.mo6765w1(f116591f) * c31125a.getScale());
        interfaceC3195l1.mo13470g(C21062h.m61909a(((Math.min(c21063i.m61937v(), c21063i.m61929n()) / 2.0f) + C21061g.m61896m(c21063i.m61928m())) - ((interfaceC26244f.mo6765w1(f15) * c31125a.getScale()) / 2.0f), C21061g.m61897n(c21063i.m61928m()) + (interfaceC26244f.mo6765w1(f116589d) / 2.0f)));
        interfaceC3195l1.close();
        float endAngle = c31125a.getEndAngle();
        long jMo77895v0 = interfaceC26244f.mo77895v0();
        InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77872f(endAngle, jMo77895v0);
            InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1, j14, f14, null, null, 0, 56, null);
        } finally {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        }
    }
}
