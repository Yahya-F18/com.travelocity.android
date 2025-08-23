package p724x1;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p197e2.C23846d;
import p197e2.LocaleList;
import p307i2.C33510a;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.C42775x;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.AbstractC81410i;
import p724x1.C81400d;
import p724x1.C81433t0;

/* compiled from: Savers.kt */
@Metadata(m122959d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\t\u001a\u00020\b\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0080\u0001\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\b2.\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b¢\u0006\u0002\b\u000e2#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\".\u0010\u001f\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001d0\u001c\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018\".\u0010#\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001d\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b \u0010\u0018\u0012\u0004\b!\u0010\"\" \u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018\"&\u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b(\u0010\u0018\u0012\u0004\b)\u0010\"\" \u0010-\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0018\" \u00100\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0018\"&\u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b2\u0010\u001a\"&\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b5\u0010\u001a\"&\u0010:\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010\u0018\u001a\u0004\b9\u0010\u001a\" \u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0018\" \u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0018\" \u0010C\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0018\" \u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0018\" \u0010I\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0018\" \u0010L\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0018\" \u0010O\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0018\" \u0010S\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010R\" \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010R\" \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0018\" \u0010^\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0018\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u0000*\u00020_8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bN\u0010`\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u0000*\u00020b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010c\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u0000*\u00020d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010e\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u0000*\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010g\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u0000*\u00020h8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010i\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u0000*\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010k\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u0000*\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010m\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u0000*\u00020n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010o\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u0000*\u00020p8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010q\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u0000*\u00020r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010s\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u0000*\u00020t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010u\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u0000*\u00020v8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010w¨\u0006x"}, m122960d2 = {"Lx0/k;", "T", "Original", "Saveable", "value", "saver", "Lx0/m;", "scope", "", "y", "(Ljava/lang/Object;Lx0/k;Lx0/m;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "save", "Lkotlin/Function1;", "restore", "Lx1/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lx1/o;", "x", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lx1/d;", "Lx0/k;", "h", "()Lx0/k;", "AnnotatedStringSaver", "", "Lx1/d$c;", "b", "AnnotationRangeListSaver", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAnnotationRangeSaver$annotations", "()V", "AnnotationRangeSaver", "Lx1/z0;", "d", "VerbatimTtsAnnotationSaver", "Lx1/y0;", "e", "getUrlAnnotationSaver$annotations", "UrlAnnotationSaver", "Lx1/i$b;", PhoneLaunchActivity.TAG, "LinkSaver", "Lx1/i$a;", "g", "ClickableSaver", "Lx1/v;", "i", "ParagraphStyleSaver", "Lx1/e0;", Defaults.ABLY_VERSION_PARAM, "SpanStyleSaver", "Lx1/p0;", "j", "w", "TextLinkStylesSaver", "Li2/k;", "k", "TextDecorationSaver", "Li2/o;", "l", "TextGeometricTransformSaver", "Li2/q;", "m", "TextIndentSaver", "Lc2/d0;", "n", "FontWeightSaver", "Li2/a;", "o", "BaselineShiftSaver", "Lx1/t0;", "p", "TextRangeSaver", "Landroidx/compose/ui/graphics/d2;", "q", "ShadowSaver", "Landroidx/compose/ui/graphics/Color;", "r", "Lx1/o;", "ColorSaver", "Ll2/v;", "s", "TextUnitSaver", "Ld1/g;", "t", "OffsetSaver", "Le2/e;", "u", "LocaleListSaver", "Le2/d;", "LocaleSaver", "Li2/k$a;", "(Li2/k$a;)Lx0/k;", "Saver", "Li2/o$a;", "(Li2/o$a;)Lx0/k;", "Li2/q$a;", "(Li2/q$a;)Lx0/k;", "Lc2/d0$a;", "(Lc2/d0$a;)Lx0/k;", "Li2/a$a;", "(Li2/a$a;)Lx0/k;", "Lx1/t0$a;", "(Lx1/t0$a;)Lx0/k;", "Landroidx/compose/ui/graphics/d2$a;", "(Landroidx/compose/ui/graphics/d2$a;)Lx0/k;", "Landroidx/compose/ui/graphics/Color$a;", "(Landroidx/compose/ui/graphics/Color$a;)Lx0/k;", "Ll2/v$a;", "(Ll2/v$a;)Lx0/k;", "Ld1/g$a;", "(Ld1/g$a;)Lx0/k;", "Le2/e$a;", "(Le2/e$a;)Lx0/k;", "Le2/d$a;", "(Le2/d$a;)Lx0/k;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.d0 */
/* loaded from: classes.dex */
public final class C81401d0 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81233k<C81400d, Object> f336362a = C81234l.m256829a(a.f336384d, b.f336386d);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC81233k<List<C81400d.Range<? extends Object>>, Object> f336363b = C81234l.m256829a(c.f336388d, d.f336390d);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC81233k<C81400d.Range<? extends Object>, Object> f336364c = C81234l.m256829a(e.f336392d, f.f336395d);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC81233k<VerbatimTtsAnnotation, Object> f336365d = C81234l.m256829a(r0.f336421d, s0.f336423d);

    /* renamed from: e */
    @NotNull
    public static final InterfaceC81233k<UrlAnnotation, Object> f336366e = C81234l.m256829a(p0.f336417d, q0.f336419d);

    /* renamed from: f */
    @NotNull
    public static final InterfaceC81233k<AbstractC81410i.b, Object> f336367f = C81234l.m256829a(o.f336414d, p.f336416d);

    /* renamed from: g */
    @NotNull
    public static final InterfaceC81233k<AbstractC81410i.a, Object> f336368g = C81234l.m256829a(i.f336402d, j.f336404d);

    /* renamed from: h */
    @NotNull
    public static final InterfaceC81233k<ParagraphStyle, Object> f336369h = C81234l.m256829a(x.f336429d, y.f336430d);

    /* renamed from: i */
    @NotNull
    public static final InterfaceC81233k<SpanStyle, Object> f336370i = C81234l.m256829a(b0.f336387d, c0.f336389d);

    /* renamed from: j */
    @NotNull
    public static final InterfaceC81233k<C81425p0, Object> f336371j = C81234l.m256829a(j0.f336405d, k0.f336407d);

    /* renamed from: k */
    @NotNull
    public static final InterfaceC81233k<C33520k, Object> f336372k = C81234l.m256829a(d0.f336391d, e0.f336394d);

    /* renamed from: l */
    @NotNull
    public static final InterfaceC81233k<TextGeometricTransform, Object> f336373l = C81234l.m256829a(f0.f336397d, g0.f336399d);

    /* renamed from: m */
    @NotNull
    public static final InterfaceC81233k<TextIndent, Object> f336374m = C81234l.m256829a(h0.f336401d, i0.f336403d);

    /* renamed from: n */
    @NotNull
    public static final InterfaceC81233k<FontWeight, Object> f336375n = C81234l.m256829a(m.f336410d, n.f336412d);

    /* renamed from: o */
    @NotNull
    public static final InterfaceC81233k<C33510a, Object> f336376o = C81234l.m256829a(g.f336398d, h.f336400d);

    /* renamed from: p */
    @NotNull
    public static final InterfaceC81233k<C81433t0, Object> f336377p = C81234l.m256829a(l0.f336409d, m0.f336411d);

    /* renamed from: q */
    @NotNull
    public static final InterfaceC81233k<Shadow, Object> f336378q = C81234l.m256829a(z.f336431d, a0.f336385d);

    /* renamed from: r */
    @NotNull
    public static final InterfaceC81422o<Color, Object> f336379r = m257470a(k.f336406d, l.f336408d);

    /* renamed from: s */
    @NotNull
    public static final InterfaceC81422o<C42773v, Object> f336380s = m257470a(n0.f336413d, o0.f336415d);

    /* renamed from: t */
    @NotNull
    public static final InterfaceC81422o<C21061g, Object> f336381t = m257470a(v.f336427d, w.f336428d);

    /* renamed from: u */
    @NotNull
    public static final InterfaceC81233k<LocaleList, Object> f336382u = C81234l.m256829a(q.f336418d, r.f336420d);

    /* renamed from: v */
    @NotNull
    public static final InterfaceC81233k<C23846d, Object> f336383v = C81234l.m256829a(s.f336422d, t.f336424d);

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/d;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C81400d, Object> {

        /* renamed from: d */
        public static final a f336384d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C81400d c81400d) {
            return C41063f.m123521h(C81401d0.m257493x(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String()), C81401d0.m257494y(c81400d.m257429g(), C81401d0.f336363b, interfaceC81235m), C81401d0.m257494y(c81400d.m257427e(), C81401d0.f336363b, interfaceC81235m), C81401d0.m257494y(c81400d.m257424b(), C81401d0.f336363b, interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/ui/graphics/d2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/d2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$a0 */
    public static final class a0 extends Lambda implements Function1<Object, Shadow> {

        /* renamed from: d */
        public static final a0 f336385d = new a0();

        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Shadow invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            InterfaceC81233k<Color, Object> interfaceC81233kM257479j = C81401d0.m257479j(Color.INSTANCE);
            Boolean bool = Boolean.FALSE;
            Color colorRestore = ((!Intrinsics.m123810e(obj2, bool) || (interfaceC81233kM257479j instanceof InterfaceC81422o)) && obj2 != null) ? interfaceC81233kM257479j.restore(obj2) : null;
            Intrinsics.m123812g(colorRestore);
            long value = colorRestore.getValue();
            Object obj3 = list.get(1);
            InterfaceC81233k<C21061g, Object> interfaceC81233kM257482m = C81401d0.m257482m(C21061g.INSTANCE);
            C21061g c21061gRestore = ((!Intrinsics.m123810e(obj3, bool) || (interfaceC81233kM257482m instanceof InterfaceC81422o)) && obj3 != null) ? interfaceC81233kM257482m.restore(obj3) : null;
            Intrinsics.m123812g(c21061gRestore);
            long packedValue = c21061gRestore.getPackedValue();
            Object obj4 = list.get(2);
            Float f14 = obj4 != null ? (Float) obj4 : null;
            Intrinsics.m123812g(f14);
            return new Shadow(value, packedValue, f14.floatValue(), null);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$b */
    public static final class b extends Lambda implements Function1<Object, C81400d> {

        /* renamed from: d */
        public static final b f336386d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C81400d invoke(@NotNull Object obj) {
            List list;
            List list2;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list3 = (List) obj;
            Object obj2 = list3.get(1);
            InterfaceC81233k interfaceC81233k = C81401d0.f336363b;
            Boolean bool = Boolean.FALSE;
            List list4 = null;
            List list5 = ((!Intrinsics.m123810e(obj2, bool) || (interfaceC81233k instanceof InterfaceC81422o)) && obj2 != null) ? (List) interfaceC81233k.restore(obj2) : null;
            Object obj3 = list3.get(2);
            InterfaceC81233k interfaceC81233k2 = C81401d0.f336363b;
            List list6 = ((!Intrinsics.m123810e(obj3, bool) || (interfaceC81233k2 instanceof InterfaceC81422o)) && obj3 != null) ? (List) interfaceC81233k2.restore(obj3) : null;
            Object obj4 = list3.get(0);
            String str = obj4 != null ? (String) obj4 : null;
            Intrinsics.m123812g(str);
            if (list5 != null) {
                List list7 = list5;
                if (list7.isEmpty()) {
                    list7 = null;
                }
                list = list7;
            } else {
                list = null;
            }
            if (list6 != null) {
                List list8 = list6;
                if (list8.isEmpty()) {
                    list8 = null;
                }
                list2 = list8;
            } else {
                list2 = null;
            }
            Object obj5 = list3.get(3);
            InterfaceC81233k interfaceC81233k3 = C81401d0.f336363b;
            if ((!Intrinsics.m123810e(obj5, bool) || (interfaceC81233k3 instanceof InterfaceC81422o)) && obj5 != null) {
                list4 = (List) interfaceC81233k3.restore(obj5);
            }
            return new C81400d(str, list, list2, list4);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/e0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/e0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC81235m, SpanStyle, Object> {

        /* renamed from: d */
        public static final b0 f336387d = new b0();

        public b0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull SpanStyle spanStyle) {
            Color colorM13116j = Color.m13116j(spanStyle.m257561g());
            Color.Companion companion = Color.INSTANCE;
            Object objM257494y = C81401d0.m257494y(colorM13116j, C81401d0.m257479j(companion), interfaceC81235m);
            C42773v c42773vM134860b = C42773v.m134860b(spanStyle.getFontSize());
            C42773v.Companion companion2 = C42773v.INSTANCE;
            return C41063f.m123521h(objM257494y, C81401d0.m257494y(c42773vM134860b, C81401d0.m257489t(companion2), interfaceC81235m), C81401d0.m257494y(spanStyle.getFontWeight(), C81401d0.m257481l(FontWeight.INSTANCE), interfaceC81235m), C81401d0.m257493x(spanStyle.getFontStyle()), C81401d0.m257493x(spanStyle.getFontSynthesis()), C81401d0.m257493x(-1), C81401d0.m257493x(spanStyle.getFontFeatureSettings()), C81401d0.m257494y(C42773v.m134860b(spanStyle.getLetterSpacing()), C81401d0.m257489t(companion2), interfaceC81235m), C81401d0.m257494y(spanStyle.getBaselineShift(), C81401d0.m257485p(C33510a.INSTANCE), interfaceC81235m), C81401d0.m257494y(spanStyle.getTextGeometricTransform(), C81401d0.m257487r(TextGeometricTransform.INSTANCE), interfaceC81235m), C81401d0.m257494y(spanStyle.getLocaleList(), C81401d0.m257484o(LocaleList.INSTANCE), interfaceC81235m), C81401d0.m257494y(Color.m13116j(spanStyle.getBackground()), C81401d0.m257479j(companion), interfaceC81235m), C81401d0.m257494y(spanStyle.getTextDecoration(), C81401d0.m257486q(C33520k.INSTANCE), interfaceC81235m), C81401d0.m257494y(spanStyle.getShadow(), C81401d0.m257480k(Shadow.INSTANCE), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "", "Lx1/d$c;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Ljava/util/List;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$c */
    public static final class c extends Lambda implements Function2<InterfaceC81235m, List<? extends C81400d.Range<? extends Object>>, Object> {

        /* renamed from: d */
        public static final c f336388d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull List<? extends C81400d.Range<? extends Object>> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(C81401d0.m257494y(list.get(i14), C81401d0.f336364c, interfaceC81235m));
            }
            return arrayList;
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/e0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$c0 */
    public static final class c0 extends Lambda implements Function1<Object, SpanStyle> {

        /* renamed from: d */
        public static final c0 f336389d = new c0();

        public c0() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00f8 A[PHI: r16
  0x00f8: PHI (r16v7 i2.a) = (r16v4 i2.a), (r16v8 i2.a) binds: [B:55:0x00fc, B:52:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x011c A[PHI: r17
  0x011c: PHI (r17v4 i2.o) = (r17v2 i2.o), (r17v5 i2.o) binds: [B:63:0x0120, B:60:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x013e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0161  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0167 A[PHI: r18
  0x0167: PHI (r18v6 c2.y) = (r18v3 c2.y), (r18v7 c2.y) binds: [B:78:0x016b, B:75:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0185  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x018b A[ADDED_TO_REGION] */
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final p724x1.SpanStyle invoke(@org.jetbrains.annotations.NotNull java.lang.Object r29) {
            /*
                Method dump skipped, instructions count: 445
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p724x1.C81401d0.c0.invoke(java.lang.Object):x1.e0");
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "it", "", "Lx1/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$d */
    public static final class d extends Lambda implements Function1<Object, List<? extends C81400d.Range<? extends Object>>> {

        /* renamed from: d */
        public static final d f336390d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<C81400d.Range<? extends Object>> invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object obj2 = list.get(i14);
                InterfaceC81233k interfaceC81233k = C81401d0.f336364c;
                C81400d.Range range = null;
                if ((!Intrinsics.m123810e(obj2, Boolean.FALSE) || (interfaceC81233k instanceof InterfaceC81422o)) && obj2 != null) {
                    range = (C81400d.Range) interfaceC81233k.restore(obj2);
                }
                Intrinsics.m123812g(range);
                arrayList.add(range);
            }
            return arrayList;
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Li2/k;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Li2/k;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC81235m, C33520k, Object> {

        /* renamed from: d */
        public static final d0 f336391d = new d0();

        public d0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C33520k c33520k) {
            return Integer.valueOf(c33520k.getMask());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/d$c;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/d$c;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$e */
    public static final class e extends Lambda implements Function2<InterfaceC81235m, C81400d.Range<? extends Object>, Object> {

        /* renamed from: d */
        public static final e f336392d = new e();

        /* compiled from: Savers.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: x1.d0$e$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f336393a;

            static {
                int[] iArr = new int[EnumC81404f.values().length];
                try {
                    iArr[EnumC81404f.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC81404f.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC81404f.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC81404f.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC81404f.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC81404f.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC81404f.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f336393a = iArr;
            }
        }

        public e() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C81400d.Range<? extends Object> range) {
            Object objM257494y;
            Object objM257467g = range.m257467g();
            EnumC81404f enumC81404f = objM257467g instanceof ParagraphStyle ? EnumC81404f.Paragraph : objM257467g instanceof SpanStyle ? EnumC81404f.Span : objM257467g instanceof VerbatimTtsAnnotation ? EnumC81404f.VerbatimTts : objM257467g instanceof UrlAnnotation ? EnumC81404f.Url : objM257467g instanceof AbstractC81410i.b ? EnumC81404f.Link : objM257467g instanceof AbstractC81410i.a ? EnumC81404f.Clickable : EnumC81404f.String;
            switch (a.f336393a[enumC81404f.ordinal()]) {
                case 1:
                    Object objM257467g2 = range.m257467g();
                    Intrinsics.m123813h(objM257467g2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                    objM257494y = C81401d0.m257494y((ParagraphStyle) objM257467g2, C81401d0.m257478i(), interfaceC81235m);
                    break;
                case 2:
                    Object objM257467g3 = range.m257467g();
                    Intrinsics.m123813h(objM257467g3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                    objM257494y = C81401d0.m257494y((SpanStyle) objM257467g3, C81401d0.m257491v(), interfaceC81235m);
                    break;
                case 3:
                    Object objM257467g4 = range.m257467g();
                    Intrinsics.m123813h(objM257467g4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    objM257494y = C81401d0.m257494y((VerbatimTtsAnnotation) objM257467g4, C81401d0.f336365d, interfaceC81235m);
                    break;
                case 4:
                    Object objM257467g5 = range.m257467g();
                    Intrinsics.m123813h(objM257467g5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                    objM257494y = C81401d0.m257494y((UrlAnnotation) objM257467g5, C81401d0.f336366e, interfaceC81235m);
                    break;
                case 5:
                    Object objM257467g6 = range.m257467g();
                    Intrinsics.m123813h(objM257467g6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                    objM257494y = C81401d0.m257494y((AbstractC81410i.b) objM257467g6, C81401d0.f336367f, interfaceC81235m);
                    break;
                case 6:
                    Object objM257467g7 = range.m257467g();
                    Intrinsics.m123813h(objM257467g7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                    objM257494y = C81401d0.m257494y((AbstractC81410i.a) objM257467g7, C81401d0.f336368g, interfaceC81235m);
                    break;
                case 7:
                    objM257494y = C81401d0.m257493x(range.m257467g());
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return C41063f.m123521h(C81401d0.m257493x(enumC81404f), objM257494y, C81401d0.m257493x(Integer.valueOf(range.m257468h())), C81401d0.m257493x(Integer.valueOf(range.m257466f())), C81401d0.m257493x(range.getTag()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Li2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Li2/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$e0 */
    public static final class e0 extends Lambda implements Function1<Object, C33520k> {

        /* renamed from: d */
        public static final e0 f336394d = new e0();

        public e0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33520k invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            return new C33520k(((Integer) obj).intValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/d$c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$f */
    public static final class f extends Lambda implements Function1<Object, C81400d.Range<? extends Object>> {

        /* renamed from: d */
        public static final f f336395d = new f();

        /* compiled from: Savers.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: x1.d0$f$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f336396a;

            static {
                int[] iArr = new int[EnumC81404f.values().length];
                try {
                    iArr[EnumC81404f.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC81404f.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC81404f.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC81404f.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC81404f.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC81404f.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC81404f.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f336396a = iArr;
            }
        }

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C81400d.Range<? extends Object> invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            EnumC81404f enumC81404f = obj2 != null ? (EnumC81404f) obj2 : null;
            Intrinsics.m123812g(enumC81404f);
            Object obj3 = list.get(2);
            Integer num = obj3 != null ? (Integer) obj3 : null;
            Intrinsics.m123812g(num);
            int iIntValue = num.intValue();
            Object obj4 = list.get(3);
            Integer num2 = obj4 != null ? (Integer) obj4 : null;
            Intrinsics.m123812g(num2);
            int iIntValue2 = num2.intValue();
            Object obj5 = list.get(4);
            String str = obj5 != null ? (String) obj5 : null;
            Intrinsics.m123812g(str);
            switch (a.f336396a[enumC81404f.ordinal()]) {
                case 1:
                    Object obj6 = list.get(1);
                    InterfaceC81233k<ParagraphStyle, Object> interfaceC81233kM257478i = C81401d0.m257478i();
                    if ((!Intrinsics.m123810e(obj6, Boolean.FALSE) || (interfaceC81233kM257478i instanceof InterfaceC81422o)) && obj6 != null) {
                        c81436vRestore = interfaceC81233kM257478i.restore(obj6);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 2:
                    Object obj7 = list.get(1);
                    InterfaceC81233k<SpanStyle, Object> interfaceC81233kM257491v = C81401d0.m257491v();
                    if ((!Intrinsics.m123810e(obj7, Boolean.FALSE) || (interfaceC81233kM257491v instanceof InterfaceC81422o)) && obj7 != null) {
                        c81436vRestore = interfaceC81233kM257491v.restore(obj7);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 3:
                    Object obj8 = list.get(1);
                    InterfaceC81233k interfaceC81233k = C81401d0.f336365d;
                    if ((!Intrinsics.m123810e(obj8, Boolean.FALSE) || (interfaceC81233k instanceof InterfaceC81422o)) && obj8 != null) {
                        c81436vRestore = (VerbatimTtsAnnotation) interfaceC81233k.restore(obj8);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 4:
                    Object obj9 = list.get(1);
                    InterfaceC81233k interfaceC81233k2 = C81401d0.f336366e;
                    if ((!Intrinsics.m123810e(obj9, Boolean.FALSE) || (interfaceC81233k2 instanceof InterfaceC81422o)) && obj9 != null) {
                        c81436vRestore = (UrlAnnotation) interfaceC81233k2.restore(obj9);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 5:
                    Object obj10 = list.get(1);
                    InterfaceC81233k interfaceC81233k3 = C81401d0.f336367f;
                    if ((!Intrinsics.m123810e(obj10, Boolean.FALSE) || (interfaceC81233k3 instanceof InterfaceC81422o)) && obj10 != null) {
                        c81436vRestore = (AbstractC81410i.b) interfaceC81233k3.restore(obj10);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 6:
                    Object obj11 = list.get(1);
                    InterfaceC81233k interfaceC81233k4 = C81401d0.f336368g;
                    if ((!Intrinsics.m123810e(obj11, Boolean.FALSE) || (interfaceC81233k4 instanceof InterfaceC81422o)) && obj11 != null) {
                        c81436vRestore = (AbstractC81410i.a) interfaceC81233k4.restore(obj11);
                    }
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                case 7:
                    Object obj12 = list.get(1);
                    c81436vRestore = obj12 != null ? (String) obj12 : null;
                    Intrinsics.m123812g(c81436vRestore);
                    return new C81400d.Range<>(c81436vRestore, iIntValue, iIntValue2, str);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Li2/o;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Li2/o;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$f0 */
    public static final class f0 extends Lambda implements Function2<InterfaceC81235m, TextGeometricTransform, Object> {

        /* renamed from: d */
        public static final f0 f336397d = new f0();

        public f0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull TextGeometricTransform textGeometricTransform) {
            return C41063f.m123521h(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Li2/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;F)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$g */
    public static final class g extends Lambda implements Function2<InterfaceC81235m, C33510a, Object> {

        /* renamed from: d */
        public static final g f336398d = new g();

        public g() {
            super(2);
        }

        /* renamed from: a */
        public final Object m257507a(@NotNull InterfaceC81235m interfaceC81235m, float f14) {
            return Float.valueOf(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC81235m interfaceC81235m, C33510a c33510a) {
            return m257507a(interfaceC81235m, c33510a.getMultiplier());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Li2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Li2/o;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$g0 */
    public static final class g0 extends Lambda implements Function1<Object, TextGeometricTransform> {

        /* renamed from: d */
        public static final g0 f336399d = new g0();

        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextGeometricTransform invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
            List list = (List) obj;
            return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Li2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Li2/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$h */
    public static final class h extends Lambda implements Function1<Object, C33510a> {

        /* renamed from: d */
        public static final h f336400d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33510a invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Float");
            return C33510a.m99412c(C33510a.m99413d(((Float) obj).floatValue()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Li2/q;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Li2/q;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$h0 */
    public static final class h0 extends Lambda implements Function2<InterfaceC81235m, TextIndent, Object> {

        /* renamed from: d */
        public static final h0 f336401d = new h0();

        public h0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull TextIndent textIndent) {
            C42773v c42773vM134860b = C42773v.m134860b(textIndent.getFirstLine());
            C42773v.Companion companion = C42773v.INSTANCE;
            return C41063f.m123521h(C81401d0.m257494y(c42773vM134860b, C81401d0.m257489t(companion), interfaceC81235m), C81401d0.m257494y(C42773v.m134860b(textIndent.getRestLine()), C81401d0.m257489t(companion), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/i$a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/i$a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$i */
    public static final class i extends Lambda implements Function2<InterfaceC81235m, AbstractC81410i.a, Object> {

        /* renamed from: d */
        public static final i f336402d = new i();

        public i() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull AbstractC81410i.a aVar) {
            return C41063f.m123521h(C81401d0.m257493x(aVar.getTag()), C81401d0.m257494y(aVar.getStyles(), C81401d0.m257492w(), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Li2/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Li2/q;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$i0 */
    public static final class i0 extends Lambda implements Function1<Object, TextIndent> {

        /* renamed from: d */
        public static final i0 f336403d = new i0();

        public i0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextIndent invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            C42773v.Companion companion = C42773v.INSTANCE;
            InterfaceC81233k<C42773v, Object> interfaceC81233kM257489t = C81401d0.m257489t(companion);
            Boolean bool = Boolean.FALSE;
            C42773v c42773vRestore = null;
            C42773v c42773vRestore2 = ((!Intrinsics.m123810e(obj2, bool) || (interfaceC81233kM257489t instanceof InterfaceC81422o)) && obj2 != null) ? interfaceC81233kM257489t.restore(obj2) : null;
            Intrinsics.m123812g(c42773vRestore2);
            long packedValue = c42773vRestore2.getPackedValue();
            Object obj3 = list.get(1);
            InterfaceC81233k<C42773v, Object> interfaceC81233kM257489t2 = C81401d0.m257489t(companion);
            if ((!Intrinsics.m123810e(obj3, bool) || (interfaceC81233kM257489t2 instanceof InterfaceC81422o)) && obj3 != null) {
                c42773vRestore = interfaceC81233kM257489t2.restore(obj3);
            }
            Intrinsics.m123812g(c42773vRestore);
            return new TextIndent(packedValue, c42773vRestore.getPackedValue(), null);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/i$a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$j */
    public static final class j extends Lambda implements Function1<Object, AbstractC81410i.a> {

        /* renamed from: d */
        public static final j f336404d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC81410i.a invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            String str = obj2 != null ? (String) obj2 : null;
            Intrinsics.m123812g(str);
            Object obj3 = list.get(1);
            InterfaceC81233k<C81425p0, Object> interfaceC81233kM257492w = C81401d0.m257492w();
            return new AbstractC81410i.a(str, ((!Intrinsics.m123810e(obj3, Boolean.FALSE) || (interfaceC81233kM257492w instanceof InterfaceC81422o)) && obj3 != null) ? interfaceC81233kM257492w.restore(obj3) : null, null);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/p0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/p0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$j0 */
    public static final class j0 extends Lambda implements Function2<InterfaceC81235m, C81425p0, Object> {

        /* renamed from: d */
        public static final j0 f336405d = new j0();

        public j0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C81425p0 c81425p0) {
            return C41063f.m123521h(C81401d0.m257494y(c81425p0.getStyle(), C81401d0.m257491v(), interfaceC81235m), C81401d0.m257494y(c81425p0.getFocusedStyle(), C81401d0.m257491v(), interfaceC81235m), C81401d0.m257494y(c81425p0.getHoveredStyle(), C81401d0.m257491v(), interfaceC81235m), C81401d0.m257494y(c81425p0.getPressedStyle(), C81401d0.m257491v(), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/ui/graphics/Color;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$k */
    public static final class k extends Lambda implements Function2<InterfaceC81235m, Color, Object> {

        /* renamed from: d */
        public static final k f336406d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final Object m257515a(@NotNull InterfaceC81235m interfaceC81235m, long j14) {
            return j14 == 16 ? Boolean.FALSE : Integer.valueOf(ColorKt.m279789toArgb8_81llA(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC81235m interfaceC81235m, Color color) {
            return m257515a(interfaceC81235m, color.getValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/p0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/p0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$k0 */
    public static final class k0 extends Lambda implements Function1<Object, C81425p0> {

        /* renamed from: d */
        public static final k0 f336407d = new k0();

        public k0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C81425p0 invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            InterfaceC81233k<SpanStyle, Object> interfaceC81233kM257491v = C81401d0.m257491v();
            Boolean bool = Boolean.FALSE;
            SpanStyle spanStyleRestore = null;
            SpanStyle spanStyleRestore2 = ((!Intrinsics.m123810e(obj2, bool) || (interfaceC81233kM257491v instanceof InterfaceC81422o)) && obj2 != null) ? interfaceC81233kM257491v.restore(obj2) : null;
            Object obj3 = list.get(1);
            InterfaceC81233k<SpanStyle, Object> interfaceC81233kM257491v2 = C81401d0.m257491v();
            SpanStyle spanStyleRestore3 = ((!Intrinsics.m123810e(obj3, bool) || (interfaceC81233kM257491v2 instanceof InterfaceC81422o)) && obj3 != null) ? interfaceC81233kM257491v2.restore(obj3) : null;
            Object obj4 = list.get(2);
            InterfaceC81233k<SpanStyle, Object> interfaceC81233kM257491v3 = C81401d0.m257491v();
            SpanStyle spanStyleRestore4 = ((!Intrinsics.m123810e(obj4, bool) || (interfaceC81233kM257491v3 instanceof InterfaceC81422o)) && obj4 != null) ? interfaceC81233kM257491v3.restore(obj4) : null;
            Object obj5 = list.get(3);
            InterfaceC81233k<SpanStyle, Object> interfaceC81233kM257491v4 = C81401d0.m257491v();
            if ((!Intrinsics.m123810e(obj5, bool) || (interfaceC81233kM257491v4 instanceof InterfaceC81422o)) && obj5 != null) {
                spanStyleRestore = interfaceC81233kM257491v4.restore(obj5);
            }
            return new C81425p0(spanStyleRestore2, spanStyleRestore3, spanStyleRestore4, spanStyleRestore);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/Color;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$l */
    public static final class l extends Lambda implements Function1<Object, Color> {

        /* renamed from: d */
        public static final l f336408d = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Color invoke(@NotNull Object obj) {
            long jColor;
            if (Intrinsics.m123810e(obj, Boolean.FALSE)) {
                jColor = Color.INSTANCE.m13138h();
            } else {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
                jColor = ColorKt.Color(((Integer) obj).intValue());
            }
            return Color.m13116j(jColor);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/t0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$l0 */
    public static final class l0 extends Lambda implements Function2<InterfaceC81235m, C81433t0, Object> {

        /* renamed from: d */
        public static final l0 f336409d = new l0();

        public l0() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final Object m257518a(@NotNull InterfaceC81235m interfaceC81235m, long j14) {
            return C41063f.m123521h(C81401d0.m257493x(Integer.valueOf(C81433t0.m257767n(j14))), C81401d0.m257493x(Integer.valueOf(C81433t0.m257762i(j14))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC81235m interfaceC81235m, C81433t0 c81433t0) {
            return m257518a(interfaceC81235m, c81433t0.getPackedValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lc2/d0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lc2/d0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$m */
    public static final class m extends Lambda implements Function2<InterfaceC81235m, FontWeight, Object> {

        /* renamed from: d */
        public static final m f336410d = new m();

        public m() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull FontWeight fontWeight) {
            return Integer.valueOf(fontWeight.m31074s());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/t0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$m0 */
    public static final class m0 extends Lambda implements Function1<Object, C81433t0> {

        /* renamed from: d */
        public static final m0 f336411d = new m0();

        public m0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C81433t0 invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Integer num = obj2 != null ? (Integer) obj2 : null;
            Intrinsics.m123812g(num);
            int iIntValue = num.intValue();
            Object obj3 = list.get(1);
            Integer num2 = obj3 != null ? (Integer) obj3 : null;
            Intrinsics.m123812g(num2);
            return C81433t0.m257755b(C81435u0.m257778b(iIntValue, num2.intValue()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lc2/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lc2/d0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$n */
    public static final class n extends Lambda implements Function1<Object, FontWeight> {

        /* renamed from: d */
        public static final n f336412d = new n();

        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FontWeight invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            return new FontWeight(((Integer) obj).intValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Ll2/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$n0 */
    public static final class n0 extends Lambda implements Function2<InterfaceC81235m, C42773v, Object> {

        /* renamed from: d */
        public static final n0 f336413d = new n0();

        public n0() {
            super(2);
        }

        /* renamed from: a */
        public final Object m257522a(@NotNull InterfaceC81235m interfaceC81235m, long j14) {
            return C42773v.m134863e(j14, C42773v.INSTANCE.m134870a()) ? Boolean.FALSE : C41063f.m123521h(C81401d0.m257493x(Float.valueOf(C42773v.m134866h(j14))), C81401d0.m257493x(C42775x.m134883d(C42773v.m134865g(j14))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC81235m interfaceC81235m, C42773v c42773v) {
            return m257522a(interfaceC81235m, c42773v.getPackedValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/i$b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/i$b;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$o */
    public static final class o extends Lambda implements Function2<InterfaceC81235m, AbstractC81410i.b, Object> {

        /* renamed from: d */
        public static final o f336414d = new o();

        public o() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull AbstractC81410i.b bVar) {
            return C41063f.m123521h(C81401d0.m257493x(bVar.getUrl()), C81401d0.m257494y(bVar.getStyles(), C81401d0.m257492w(), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Ll2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ll2/v;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$o0 */
    public static final class o0 extends Lambda implements Function1<Object, C42773v> {

        /* renamed from: d */
        public static final o0 f336415d = new o0();

        public o0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C42773v invoke(@NotNull Object obj) {
            if (Intrinsics.m123810e(obj, Boolean.FALSE)) {
                return C42773v.m134860b(C42773v.INSTANCE.m134870a());
            }
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f14 = obj2 != null ? (Float) obj2 : null;
            Intrinsics.m123812g(f14);
            float fFloatValue = f14.floatValue();
            Object obj3 = list.get(1);
            C42775x c42775x = obj3 != null ? (C42775x) obj3 : null;
            Intrinsics.m123812g(c42775x);
            return C42773v.m134860b(C42774w.m134871a(fFloatValue, c42775x.getType()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/i$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/i$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$p */
    public static final class p extends Lambda implements Function1<Object, AbstractC81410i.b> {

        /* renamed from: d */
        public static final p f336416d = new p();

        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC81410i.b invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            C81425p0 c81425p0Restore = null;
            String str = obj2 != null ? (String) obj2 : null;
            Intrinsics.m123812g(str);
            Object obj3 = list.get(1);
            InterfaceC81233k<C81425p0, Object> interfaceC81233kM257492w = C81401d0.m257492w();
            if ((!Intrinsics.m123810e(obj3, Boolean.FALSE) || (interfaceC81233kM257492w instanceof InterfaceC81422o)) && obj3 != null) {
                c81425p0Restore = interfaceC81233kM257492w.restore(obj3);
            }
            return new AbstractC81410i.b(str, c81425p0Restore, null, 4, null);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/y0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/y0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$p0 */
    public static final class p0 extends Lambda implements Function2<InterfaceC81235m, UrlAnnotation, Object> {

        /* renamed from: d */
        public static final p0 f336417d = new p0();

        public p0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull UrlAnnotation urlAnnotation) {
            return C81401d0.m257493x(urlAnnotation.getUrl());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Le2/e;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Le2/e;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$q */
    public static final class q extends Lambda implements Function2<InterfaceC81235m, LocaleList, Object> {

        /* renamed from: d */
        public static final q f336418d = new q();

        public q() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull LocaleList localeList) {
            List<C23846d> listM70123n = localeList.m70123n();
            ArrayList arrayList = new ArrayList(listM70123n.size());
            int size = listM70123n.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(C81401d0.m257494y(listM70123n.get(i14), C81401d0.m257483n(C23846d.INSTANCE), interfaceC81235m));
            }
            return arrayList;
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/y0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$q0 */
    public static final class q0 extends Lambda implements Function1<Object, UrlAnnotation> {

        /* renamed from: d */
        public static final q0 f336419d = new q0();

        public q0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UrlAnnotation invoke(@NotNull Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.m123812g(str);
            return new UrlAnnotation(str);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Le2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Le2/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$r */
    public static final class r extends Lambda implements Function1<Object, LocaleList> {

        /* renamed from: d */
        public static final r f336420d = new r();

        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LocaleList invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object obj2 = list.get(i14);
                InterfaceC81233k<C23846d, Object> interfaceC81233kM257483n = C81401d0.m257483n(C23846d.INSTANCE);
                C23846d c23846dRestore = null;
                if ((!Intrinsics.m123810e(obj2, Boolean.FALSE) || (interfaceC81233kM257483n instanceof InterfaceC81422o)) && obj2 != null) {
                    c23846dRestore = interfaceC81233kM257483n.restore(obj2);
                }
                Intrinsics.m123812g(c23846dRestore);
                arrayList.add(c23846dRestore);
            }
            return new LocaleList(arrayList);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/z0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/z0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$r0 */
    public static final class r0 extends Lambda implements Function2<InterfaceC81235m, VerbatimTtsAnnotation, Object> {

        /* renamed from: d */
        public static final r0 f336421d = new r0();

        public r0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull VerbatimTtsAnnotation verbatimTtsAnnotation) {
            return C81401d0.m257493x(verbatimTtsAnnotation.getVerbatim());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Le2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Le2/d;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$s */
    public static final class s extends Lambda implements Function2<InterfaceC81235m, C23846d, Object> {

        /* renamed from: d */
        public static final s f336422d = new s();

        public s() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C23846d c23846d) {
            return c23846d.m70118b();
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/z0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$s0 */
    public static final class s0 extends Lambda implements Function1<Object, VerbatimTtsAnnotation> {

        /* renamed from: d */
        public static final s0 f336423d = new s0();

        public s0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VerbatimTtsAnnotation invoke(@NotNull Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.m123812g(str);
            return new VerbatimTtsAnnotation(str);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Le2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Le2/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$t */
    public static final class t extends Lambda implements Function1<Object, C23846d> {

        /* renamed from: d */
        public static final t f336424d = new t();

        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C23846d invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
            return new C23846d((String) obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"x1/d0$u", "Lx1/o;", "Lx0/m;", "value", "save", "(Lx0/m;Ljava/lang/Object;)Ljava/lang/Object;", "restore", "(Ljava/lang/Object;)Ljava/lang/Object;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.d0$u */
    public static final class u<Original, Saveable> implements InterfaceC81422o<Original, Saveable> {

        /* renamed from: a */
        public final /* synthetic */ Function2<InterfaceC81235m, Original, Saveable> f336425a;

        /* renamed from: b */
        public final /* synthetic */ Function1<Saveable, Original> f336426b;

        /* JADX WARN: Multi-variable type inference failed */
        public u(Function2<? super InterfaceC81235m, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
            this.f336425a = function2;
            this.f336426b = function1;
        }

        @Override // p723x0.InterfaceC81233k
        public Original restore(@NotNull Saveable value) {
            return this.f336426b.invoke(value);
        }

        @Override // p723x0.InterfaceC81233k
        public Saveable save(@NotNull InterfaceC81235m interfaceC81235m, Original original) {
            return this.f336425a.invoke(interfaceC81235m, original);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$v */
    public static final class v extends Lambda implements Function2<InterfaceC81235m, C21061g, Object> {

        /* renamed from: d */
        public static final v f336427d = new v();

        public v() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final Object m257534a(@NotNull InterfaceC81235m interfaceC81235m, long j14) {
            return C21061g.m61893j(j14, C21061g.INSTANCE.m61907b()) ? Boolean.FALSE : C41063f.m123521h(C81401d0.m257493x(Float.valueOf(C21061g.m61896m(j14))), C81401d0.m257493x(Float.valueOf(C21061g.m61897n(j14))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC81235m interfaceC81235m, C21061g c21061g) {
            return m257534a(interfaceC81235m, c21061g.getPackedValue());
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ld1/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$w */
    public static final class w extends Lambda implements Function1<Object, C21061g> {

        /* renamed from: d */
        public static final w f336428d = new w();

        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C21061g invoke(@NotNull Object obj) {
            if (Intrinsics.m123810e(obj, Boolean.FALSE)) {
                return C21061g.m61887d(C21061g.INSTANCE.m61907b());
            }
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f14 = obj2 != null ? (Float) obj2 : null;
            Intrinsics.m123812g(f14);
            float fFloatValue = f14.floatValue();
            Object obj3 = list.get(1);
            Float f15 = obj3 != null ? (Float) obj3 : null;
            Intrinsics.m123812g(f15);
            return C21061g.m61887d(C21062h.m61909a(fFloatValue, f15.floatValue()));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lx1/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lx1/v;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$x */
    public static final class x extends Lambda implements Function2<InterfaceC81235m, ParagraphStyle, Object> {

        /* renamed from: d */
        public static final x f336429d = new x();

        public x() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull ParagraphStyle c81436v) {
            return C41063f.m123521h(C81401d0.m257493x(C33519j.m99518h(c81436v.getTextAlign())), C81401d0.m257493x(C33521l.m99548g(c81436v.getTextDirection())), C81401d0.m257494y(C42773v.m134860b(c81436v.getLineHeight()), C81401d0.m257489t(C42773v.INSTANCE), interfaceC81235m), C81401d0.m257494y(c81436v.getTextIndent(), C81401d0.m257488s(TextIndent.INSTANCE), interfaceC81235m));
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lx1/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lx1/v;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: x1.d0$y */
    public static final class y extends Lambda implements Function1<Object, ParagraphStyle> {

        /* renamed from: d */
        public static final y f336430d = new y();

        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ParagraphStyle invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            TextIndent textIndentRestore = null;
            C33519j c33519j = obj2 != null ? (C33519j) obj2 : null;
            Intrinsics.m123812g(c33519j);
            int value = c33519j.getValue();
            Object obj3 = list.get(1);
            C33521l c33521l = obj3 != null ? (C33521l) obj3 : null;
            Intrinsics.m123812g(c33521l);
            int value2 = c33521l.getValue();
            Object obj4 = list.get(2);
            InterfaceC81233k<C42773v, Object> interfaceC81233kM257489t = C81401d0.m257489t(C42773v.INSTANCE);
            Boolean bool = Boolean.FALSE;
            C42773v c42773vRestore = ((!Intrinsics.m123810e(obj4, bool) || (interfaceC81233kM257489t instanceof InterfaceC81422o)) && obj4 != null) ? interfaceC81233kM257489t.restore(obj4) : null;
            Intrinsics.m123812g(c42773vRestore);
            long packedValue = c42773vRestore.getPackedValue();
            Object obj5 = list.get(3);
            InterfaceC81233k<TextIndent, Object> interfaceC81233kM257488s = C81401d0.m257488s(TextIndent.INSTANCE);
            if ((!Intrinsics.m123810e(obj5, bool) || (interfaceC81233kM257488s instanceof InterfaceC81422o)) && obj5 != null) {
                textIndentRestore = interfaceC81233kM257488s.restore(obj5);
            }
            return new ParagraphStyle(value, value2, packedValue, textIndentRestore, null, null, 0, 0, null, 496, null);
        }
    }

    /* compiled from: Savers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/ui/graphics/d2;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/ui/graphics/d2;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.d0$z */
    public static final class z extends Lambda implements Function2<InterfaceC81235m, Shadow, Object> {

        /* renamed from: d */
        public static final z f336431d = new z();

        public z() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull Shadow c3164d2) {
            return C41063f.m123521h(C81401d0.m257494y(Color.m13116j(c3164d2.getColor()), C81401d0.m257479j(Color.INSTANCE), interfaceC81235m), C81401d0.m257494y(C21061g.m61887d(c3164d2.getOffset()), C81401d0.m257482m(C21061g.INSTANCE), interfaceC81235m), C81401d0.m257493x(Float.valueOf(c3164d2.getBlurRadius())));
        }
    }

    /* renamed from: a */
    public static final <Original, Saveable> InterfaceC81422o<Original, Saveable> m257470a(Function2<? super InterfaceC81235m, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
        return new u(function2, function1);
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC81233k<C81400d, Object> m257477h() {
        return f336362a;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC81233k<ParagraphStyle, Object> m257478i() {
        return f336369h;
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC81233k<Color, Object> m257479j(@NotNull Color.Companion companion) {
        return f336379r;
    }

    @NotNull
    /* renamed from: k */
    public static final InterfaceC81233k<Shadow, Object> m257480k(@NotNull Shadow.Companion aVar) {
        return f336378q;
    }

    @NotNull
    /* renamed from: l */
    public static final InterfaceC81233k<FontWeight, Object> m257481l(@NotNull FontWeight.Companion companion) {
        return f336375n;
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC81233k<C21061g, Object> m257482m(@NotNull C21061g.Companion companion) {
        return f336381t;
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC81233k<C23846d, Object> m257483n(@NotNull C23846d.Companion companion) {
        return f336383v;
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC81233k<LocaleList, Object> m257484o(@NotNull LocaleList.Companion companion) {
        return f336382u;
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC81233k<C33510a, Object> m257485p(@NotNull C33510a.Companion companion) {
        return f336376o;
    }

    @NotNull
    /* renamed from: q */
    public static final InterfaceC81233k<C33520k, Object> m257486q(@NotNull C33520k.Companion companion) {
        return f336372k;
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC81233k<TextGeometricTransform, Object> m257487r(@NotNull TextGeometricTransform.Companion companion) {
        return f336373l;
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC81233k<TextIndent, Object> m257488s(@NotNull TextIndent.Companion companion) {
        return f336374m;
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC81233k<C42773v, Object> m257489t(@NotNull C42773v.Companion companion) {
        return f336380s;
    }

    @NotNull
    /* renamed from: u */
    public static final InterfaceC81233k<C81433t0, Object> m257490u(@NotNull C81433t0.Companion companion) {
        return f336377p;
    }

    @NotNull
    /* renamed from: v */
    public static final InterfaceC81233k<SpanStyle, Object> m257491v() {
        return f336370i;
    }

    @NotNull
    /* renamed from: w */
    public static final InterfaceC81233k<C81425p0, Object> m257492w() {
        return f336371j;
    }

    @NotNull
    /* renamed from: y */
    public static final <T extends InterfaceC81233k<Original, Saveable>, Original, Saveable> Object m257494y(Original original, @NotNull T t14, @NotNull InterfaceC81235m interfaceC81235m) {
        Object objSave;
        return (original == null || (objSave = t14.save(interfaceC81235m, original)) == null) ? Boolean.FALSE : objSave;
    }

    /* renamed from: x */
    public static final <T> T m257493x(T t14) {
        return t14;
    }
}
