package androidx.compose.material;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.C76971z0;
import kotlin.CubicBezierEasing;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: ProgressIndicator.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001aD\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a>\u0010\u0014\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0016\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aN\u0010\u0019\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00182\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aD\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00182\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a6\u0010!\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a&\u0010#\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a6\u0010%\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010\"\u001a>\u0010&\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#\"\u0014\u0010)\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#\"\u0014\u0010+\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#\"\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.\"\u0014\u00103\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.\"\u0014\u00104\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010.\"\u0014\u00105\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006>²\u0006\f\u00106\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u00107\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u00020:8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "K", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "progress", "modifier", "Landroidx/compose/ui/graphics/Color;", "color", "backgroundColor", "Landroidx/compose/ui/graphics/h2;", "strokeCap", "", "h", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/a;II)V", "Lf1/f;", "startFraction", "endFraction", "strokeWidth", "I", "(Lf1/f;FFJFI)V", "J", "(Lf1/f;JFI)V", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/a;II)V", "b", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/a;II)V", "startAngle", "sweep", "Lf1/k;", "stroke", "E", "(Lf1/f;FFJLf1/k;)V", "F", "(Lf1/f;JLf1/k;)V", "G", "H", "(Lf1/f;FFFJLf1/k;)V", "LinearIndicatorHeight", "LinearIndicatorWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "CircularIndicatorDiameter", "Lv/x;", "d", "Lv/x;", "FirstLineHeadEasing", "e", "FirstLineTailEasing", PhoneLaunchActivity.TAG, "SecondLineHeadEasing", "SecondLineTailEasing", "CircularEasing", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "", "currentRotation", "baseRotation", "endAngle", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.l2 */
/* loaded from: classes.dex */
public final class C2773l2 {

    /* renamed from: a */
    public static final float f14964a = C2768k2.f14957a.m10949b();

    /* renamed from: b */
    public static final float f14965b = C42759h.m134762p(240);

    /* renamed from: c */
    public static final float f14966c = C42759h.m134762p(40);

    /* renamed from: d */
    @NotNull
    public static final CubicBezierEasing f14967d = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);

    /* renamed from: e */
    @NotNull
    public static final CubicBezierEasing f14968e = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);

    /* renamed from: f */
    @NotNull
    public static final CubicBezierEasing f14969f = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);

    /* renamed from: g */
    @NotNull
    public static final CubicBezierEasing f14970g = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);

    /* renamed from: h */
    @NotNull
    public static final CubicBezierEasing f14971h = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f14972d;

        /* renamed from: e */
        public final /* synthetic */ long f14973e;

        /* renamed from: f */
        public final /* synthetic */ Stroke f14974f;

        /* renamed from: g */
        public final /* synthetic */ long f14975g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, long j14, Stroke stroke, long j15) {
            super(1);
            this.f14972d = f14;
            this.f14973e = j14;
            this.f14974f = stroke;
            this.f14975g = j15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            float f14 = this.f14972d * 360.0f;
            C2773l2.m10959F(interfaceC26244f, this.f14973e, this.f14974f);
            C2773l2.m10960G(interfaceC26244f, 270.0f, f14, this.f14975g, this.f14974f);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.l2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f14976d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14977e;

        /* renamed from: f */
        public final /* synthetic */ long f14978f;

        /* renamed from: g */
        public final /* synthetic */ float f14979g;

        /* renamed from: h */
        public final /* synthetic */ long f14980h;

        /* renamed from: i */
        public final /* synthetic */ int f14981i;

        /* renamed from: j */
        public final /* synthetic */ int f14982j;

        /* renamed from: k */
        public final /* synthetic */ int f14983k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, Modifier modifier, long j14, float f15, long j15, int i14, int i15, int i16) {
            super(2);
            this.f14976d = f14;
            this.f14977e = modifier;
            this.f14978f = j14;
            this.f14979g = f15;
            this.f14980h = j15;
            this.f14981i = i14;
            this.f14982j = i15;
            this.f14983k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2773l2.m10965a(this.f14976d, this.f14977e, this.f14978f, this.f14979g, this.f14980h, this.f14981i, interfaceC3048a, C53512x1.m167679a(this.f14982j | 1), this.f14983k);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$c */
    public static final class c extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f14984d;

        /* renamed from: e */
        public final /* synthetic */ Stroke f14985e;

        /* renamed from: f */
        public final /* synthetic */ float f14986f;

        /* renamed from: g */
        public final /* synthetic */ long f14987g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Integer> f14988h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Float> f14989i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Float> f14990j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Float> f14991k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, Stroke stroke, float f14, long j15, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, InterfaceC53426d3<Float> interfaceC53426d33, InterfaceC53426d3<Float> interfaceC53426d34) {
            super(1);
            this.f14984d = j14;
            this.f14985e = stroke;
            this.f14986f = f14;
            this.f14987g = j15;
            this.f14988h = interfaceC53426d3;
            this.f14989i = interfaceC53426d32;
            this.f14990j = interfaceC53426d33;
            this.f14991k = interfaceC53426d34;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            C2773l2.m10959F(interfaceC26244f, this.f14984d, this.f14985e);
            C2773l2.m10961H(interfaceC26244f, C2773l2.m10969e(this.f14990j) + (((C2773l2.m10970f(this.f14988h) * 216.0f) % 360.0f) - 90.0f) + C2773l2.m10967c(this.f14991k), this.f14986f, Math.abs(C2773l2.m10968d(this.f14989i) - C2773l2.m10969e(this.f14990j)), this.f14987g, this.f14985e);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.l2$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f14992d;

        /* renamed from: e */
        public final /* synthetic */ long f14993e;

        /* renamed from: f */
        public final /* synthetic */ float f14994f;

        /* renamed from: g */
        public final /* synthetic */ long f14995g;

        /* renamed from: h */
        public final /* synthetic */ int f14996h;

        /* renamed from: i */
        public final /* synthetic */ int f14997i;

        /* renamed from: j */
        public final /* synthetic */ int f14998j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, long j14, float f14, long j15, int i14, int i15, int i16) {
            super(2);
            this.f14992d = modifier;
            this.f14993e = j14;
            this.f14994f = f14;
            this.f14995g = j15;
            this.f14996h = i14;
            this.f14997i = i15;
            this.f14998j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2773l2.m10966b(this.f14992d, this.f14993e, this.f14994f, this.f14995g, this.f14996h, interfaceC3048a, C53512x1.m167679a(this.f14997i | 1), this.f14998j);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$e */
    public static final class e extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final e f14999d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1332);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 0), C2773l2.f14971h);
            bVar.m241283f(Float.valueOf(290.0f), 666);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$f */
    public static final class f extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final f f15000d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1332);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 666), C2773l2.f14971h);
            bVar.m241283f(Float.valueOf(290.0f), bVar.getDurationMillis());
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$g */
    public static final class g extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f15001d;

        /* renamed from: e */
        public final /* synthetic */ int f15002e;

        /* renamed from: f */
        public final /* synthetic */ float f15003f;

        /* renamed from: g */
        public final /* synthetic */ long f15004g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14, int i14, float f14, long j15) {
            super(1);
            this.f15001d = j14;
            this.f15002e = i14;
            this.f15003f = f14;
            this.f15004g = j15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
            C2773l2.m10963J(interfaceC26244f, this.f15001d, fM61966g, this.f15002e);
            C2773l2.m10962I(interfaceC26244f, 0.0f, this.f15003f, this.f15004g, fM61966g, this.f15002e);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.l2$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f15005d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15006e;

        /* renamed from: f */
        public final /* synthetic */ long f15007f;

        /* renamed from: g */
        public final /* synthetic */ long f15008g;

        /* renamed from: h */
        public final /* synthetic */ int f15009h;

        /* renamed from: i */
        public final /* synthetic */ int f15010i;

        /* renamed from: j */
        public final /* synthetic */ int f15011j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f14, Modifier modifier, long j14, long j15, int i14, int i15, int i16) {
            super(2);
            this.f15005d = f14;
            this.f15006e = modifier;
            this.f15007f = j14;
            this.f15008g = j15;
            this.f15009h = i14;
            this.f15010i = i15;
            this.f15011j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2773l2.m10972h(this.f15005d, this.f15006e, this.f15007f, this.f15008g, this.f15009h, interfaceC3048a, C53512x1.m167679a(this.f15010i | 1), this.f15011j);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$i */
    public static final class i extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f15012d;

        /* renamed from: e */
        public final /* synthetic */ int f15013e;

        /* renamed from: f */
        public final /* synthetic */ long f15014f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Float> f15015g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Float> f15016h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Float> f15017i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Float> f15018j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j14, int i14, long j15, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, InterfaceC53426d3<Float> interfaceC53426d33, InterfaceC53426d3<Float> interfaceC53426d34) {
            super(1);
            this.f15012d = j14;
            this.f15013e = i14;
            this.f15014f = j15;
            this.f15015g = interfaceC53426d3;
            this.f15016h = interfaceC53426d32;
            this.f15017i = interfaceC53426d33;
            this.f15018j = interfaceC53426d34;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC26244f interfaceC26244f2;
            float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
            C2773l2.m10963J(interfaceC26244f, this.f15012d, fM61966g, this.f15013e);
            if (C2773l2.m10973i(this.f15015g) - C2773l2.m10974j(this.f15016h) > 0.0f) {
                interfaceC26244f2 = interfaceC26244f;
                C2773l2.m10962I(interfaceC26244f2, C2773l2.m10973i(this.f15015g), C2773l2.m10974j(this.f15016h), this.f15014f, fM61966g, this.f15013e);
            } else {
                interfaceC26244f2 = interfaceC26244f;
            }
            if (C2773l2.m10975k(this.f15017i) - C2773l2.m10976l(this.f15018j) > 0.0f) {
                C2773l2.m10962I(interfaceC26244f2, C2773l2.m10975k(this.f15017i), C2773l2.m10976l(this.f15018j), this.f15014f, fM61966g, this.f15013e);
            }
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.l2$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f15019d;

        /* renamed from: e */
        public final /* synthetic */ long f15020e;

        /* renamed from: f */
        public final /* synthetic */ long f15021f;

        /* renamed from: g */
        public final /* synthetic */ int f15022g;

        /* renamed from: h */
        public final /* synthetic */ int f15023h;

        /* renamed from: i */
        public final /* synthetic */ int f15024i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Modifier modifier, long j14, long j15, int i14, int i15, int i16) {
            super(2);
            this.f15019d = modifier;
            this.f15020e = j14;
            this.f15021f = j15;
            this.f15022g = i14;
            this.f15023h = i15;
            this.f15024i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2773l2.m10971g(this.f15019d, this.f15020e, this.f15021f, this.f15022g, interfaceC3048a, C53512x1.m167679a(this.f15023h | 1), this.f15024i);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$k */
    public static final class k extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final k f15025d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1800);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 0), C2773l2.f14967d);
            bVar.m241283f(Float.valueOf(1.0f), 750);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$l */
    public static final class l extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final l f15026d = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1800);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 333), C2773l2.f14968e);
            bVar.m241283f(Float.valueOf(1.0f), 1183);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$m */
    public static final class m extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final m f15027d = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1800);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 1000), C2773l2.f14969f);
            bVar.m241283f(Float.valueOf(1.0f), 1567);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$n */
    public static final class n extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final n f15028d = new n();

        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1800);
            bVar.m240838e(bVar.m241283f(Float.valueOf(0.0f), 1267), C2773l2.f14970g);
            bVar.m241283f(Float.valueOf(1.0f), 1800);
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$o */
    public static final class o extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ float f15029d;

        /* compiled from: ProgressIndicator.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.l2$o$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f15030d;

            /* renamed from: e */
            public final /* synthetic */ int f15031e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1, int i14) {
                super(1);
                this.f15030d = abstractC3298c1;
                this.f15031e = i14;
            }

            /* renamed from: a */
            public final void m10992a(@NotNull AbstractC3298c1.a aVar) {
                AbstractC3298c1.a.m14004i(aVar, this.f15030d, 0, -this.f15031e, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m10992a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(float f14) {
            super(3);
            this.f15029d = f14;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m10991a(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            int iMo6757S0 = interfaceC3327m0.mo6757S0(this.f15029d);
            int i14 = iMo6757S0 * 2;
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134753o(j14, 0, i14));
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - i14, null, new a(abstractC3298c1Mo14089Y0, iMo6757S0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m10991a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* compiled from: ProgressIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.l2$p */
    public static final class p extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final p f15032d = new p();

        public p() {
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

    /* renamed from: E */
    public static final void m10958E(InterfaceC26244f interfaceC26244f, float f14, float f15, long j14, Stroke stroke) {
        float f16 = 2;
        float width = stroke.getWidth() / f16;
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d()) - (f16 * width);
        InterfaceC26244f.m77889n0(interfaceC26244f, j14, f14, f15, false, C21062h.m61909a(width, width), C21068n.m61976a(fM61968i, fM61968i), 0.0f, stroke, null, 0, 832, null);
    }

    /* renamed from: F */
    public static final void m10959F(InterfaceC26244f interfaceC26244f, long j14, Stroke stroke) {
        m10958E(interfaceC26244f, 0.0f, 360.0f, j14, stroke);
    }

    /* renamed from: G */
    public static final void m10960G(InterfaceC26244f interfaceC26244f, float f14, float f15, long j14, Stroke stroke) {
        m10958E(interfaceC26244f, f14, f15, j14, stroke);
    }

    /* renamed from: H */
    public static final void m10961H(InterfaceC26244f interfaceC26244f, float f14, float f15, float f16, long j14, Stroke stroke) {
        m10958E(interfaceC26244f, f14 + (C3180h2.m13356e(stroke.getCap(), C3180h2.INSTANCE.m13359a()) ? 0.0f : ((f15 / C42759h.m134762p(f14966c / 2)) * 57.29578f) / 2.0f), Math.max(f16, 0.1f), j14, stroke);
    }

    /* renamed from: I */
    public static final void m10962I(InterfaceC26244f interfaceC26244f, float f14, float f15, long j14, float f16, int i14) {
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
        float f17 = 2;
        float f18 = fM61966g / f17;
        boolean z14 = interfaceC26244f.getLayoutDirection() == EnumC42771t.Ltr;
        float f19 = (z14 ? f14 : 1.0f - f15) * fM61968i;
        float f24 = (z14 ? f15 : 1.0f - f14) * fM61968i;
        if (C3180h2.m13356e(i14, C3180h2.INSTANCE.m13359a()) || fM61966g > fM61968i) {
            InterfaceC26244f.m77890q0(interfaceC26244f, j14, C21062h.m61909a(f19, f18), C21062h.m61909a(f24, f18), f16, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f25 = f16 / f17;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeM143229b = C45420c.m143229b(f25, fM61968i - f25);
        float fFloatValue = ((Number) C41123b.m123984v(Float.valueOf(f19), closedFloatingPointRangeM143229b)).floatValue();
        float fFloatValue2 = ((Number) C41123b.m123984v(Float.valueOf(f24), closedFloatingPointRangeM143229b)).floatValue();
        if (Math.abs(f15 - f14) > 0.0f) {
            InterfaceC26244f.m77890q0(interfaceC26244f, j14, C21062h.m61909a(fFloatValue, f18), C21062h.m61909a(fFloatValue2, f18), f16, i14, null, 0.0f, null, 0, 480, null);
        }
    }

    /* renamed from: J */
    public static final void m10963J(InterfaceC26244f interfaceC26244f, long j14, float f14, int i14) {
        m10962I(interfaceC26244f, 0.0f, 1.0f, j14, f14, i14);
    }

    @NotNull
    /* renamed from: K */
    public static final Modifier m10964K(@NotNull Modifier modifier) {
        float fM134762p = C42759h.m134762p(10);
        return C1998d1.m7350m(C77028m.m241497e(C3303e0.m14041a(modifier, new o(fM134762p)), true, p.f15032d), 0.0f, fM134762p, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10965a(float r25, androidx.compose.p019ui.Modifier r26, long r27, float r29, long r30, int r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2773l2.m10965a(float, androidx.compose.ui.Modifier, long, float, long, int, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0277  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10966b(androidx.compose.p019ui.Modifier r30, long r31, float r33, long r34, int r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2773l2.m10966b(androidx.compose.ui.Modifier, long, float, long, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final float m10967c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: d */
    public static final float m10968d(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: e */
    public static final float m10969e(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: f */
    public static final int m10970f(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ce A[PHI: r10
  0x01ce: PHI (r10v16 long) = (r10v14 long), (r10v17 long) binds: [B:89:0x01cc, B:85:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10971g(androidx.compose.p019ui.Modifier r36, long r37, long r39, int r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2773l2.m10971g(androidx.compose.ui.Modifier, long, long, int, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10972h(float r24, androidx.compose.p019ui.Modifier r25, long r26, long r28, int r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2773l2.m10972h(float, androidx.compose.ui.Modifier, long, long, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final float m10973i(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: j */
    public static final float m10974j(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: k */
    public static final float m10975k(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: l */
    public static final float m10976l(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }
}
