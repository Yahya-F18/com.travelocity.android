package p724x1;

import androidx.compose.p019ui.graphics.C3168e2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC7402n;
import kotlin.C7389g0;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p307i2.C33510a;
import p307i2.C33511b;
import p307i2.C33520k;
import p307i2.C33522m;
import p307i2.C33525p;
import p307i2.InterfaceC33523n;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;
import p396l2.C42774w;

/* compiled from: SpanStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aÀ\u0001\u0010\u0002\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u000103H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u00105\u001a\u001f\u00107\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b7\u00108\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00109\"\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109\"\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m122960d2 = {"Ll2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "t", PhoneLaunchActivity.TAG, "(JJF)J", "T", "fraction", "d", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Lx1/e0;", "start", "stop", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/e0;Lx1/e0;F)Lx1/e0;", "Lx1/a0;", "e", "(Lx1/a0;Lx1/a0;F)Lx1/a0;", "style", "h", "(Lx1/e0;)Lx1/e0;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/b0;", "brush", "alpha", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Lc2/n;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li2/a;", "baselineShift", "Li2/o;", "textGeometricTransform", "Le2/e;", "localeList", "background", "Li2/k;", "textDecoration", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "platformStyle", "Lf1/g;", "drawStyle", "(Lx1/e0;JLandroidx/compose/ui/graphics/b0;FJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lx1/a0;Lf1/g;)Lx1/e0;", "other", "g", "(Lx1/e0;Lx1/a0;)Lx1/a0;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Li2/n;", "Li2/n;", "DefaultColorForegroundStyle", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.f0 */
/* loaded from: classes.dex */
public final class C81405f0 {

    /* renamed from: a */
    public static final long f336457a = C42774w.m134876f(14);

    /* renamed from: b */
    public static final long f336458b = C42774w.m134876f(0);

    /* renamed from: c */
    public static final long f336459c;

    /* renamed from: d */
    public static final long f336460d;

    /* renamed from: e */
    @NotNull
    public static final InterfaceC33523n f336461e;

    /* compiled from: SpanStyle.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li2/n;", "g", "()Li2/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.f0$a */
    public static final class a extends Lambda implements Function0<InterfaceC33523n> {

        /* renamed from: d */
        public static final a f336462d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC33523n invoke() {
            return C81405f0.f336461e;
        }
    }

    static {
        Color.Companion companion = Color.INSTANCE;
        f336459c = companion.m13137g();
        long jM13131a = companion.m13131a();
        f336460d = jM13131a;
        f336461e = InterfaceC33523n.INSTANCE.m99568b(jM13131a);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b A[PHI: r11
  0x002b: PHI (r11v7 long) = 
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v8 long)
 binds: [B:35:0x0096, B:47:0x00c8, B:44:0x00bc, B:41:0x00b0, B:38:0x00a4, B:33:0x0088, B:28:0x0079, B:24:0x0067, B:21:0x005f, B:18:0x0053, B:15:0x0047, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0171  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p724x1.SpanStyle m257582b(@org.jetbrains.annotations.NotNull p724x1.SpanStyle r21, long r22, androidx.compose.p019ui.graphics.AbstractC3154b0 r24, float r25, long r26, kotlin.FontWeight r28, kotlin.C7423y r29, kotlin.C7424z r30, kotlin.AbstractC7402n r31, java.lang.String r32, long r33, p307i2.C33510a r35, p307i2.TextGeometricTransform r36, p197e2.LocaleList r37, long r38, p307i2.C33520k r40, androidx.compose.p019ui.graphics.Shadow r41, p724x1.C81395a0 r42, p226f1.AbstractC26245g r43) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p724x1.C81405f0.m257582b(x1.e0, long, androidx.compose.ui.graphics.b0, float, long, c2.d0, c2.y, c2.z, c2.n, java.lang.String, long, i2.a, i2.o, e2.e, long, i2.k, androidx.compose.ui.graphics.d2, x1.a0, f1.g):x1.e0");
    }

    @NotNull
    /* renamed from: c */
    public static final SpanStyle m257583c(@NotNull SpanStyle spanStyle, @NotNull SpanStyle spanStyle2, float f14) {
        InterfaceC33523n interfaceC33523nM99562b = C33522m.m99562b(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f14);
        AbstractC7402n abstractC7402n = (AbstractC7402n) m257584d(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f14);
        long jM257586f = m257586f(spanStyle.getFontSize(), spanStyle2.getFontSize(), f14);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.m31078d();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.INSTANCE.m31078d();
        }
        FontWeight fontWeightM31090a = C7389g0.m31090a(fontWeight, fontWeight2, f14);
        C7423y c7423y = (C7423y) m257584d(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f14);
        C7424z c7424z = (C7424z) m257584d(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f14);
        String str = (String) m257584d(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f14);
        long jM257586f2 = m257586f(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f14);
        C33510a baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : C33510a.m99413d(0.0f);
        C33510a baselineShift2 = spanStyle2.getBaselineShift();
        float fM99421a = C33511b.m99421a(multiplier, baselineShift2 != null ? baselineShift2.getMultiplier() : C33510a.m99413d(0.0f), f14);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.m99573a();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.INSTANCE.m99573a();
        }
        TextGeometricTransform textGeometricTransformM99574a = C33525p.m99574a(textGeometricTransform, textGeometricTransform2, f14);
        LocaleList localeList = (LocaleList) m257584d(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f14);
        long jM279786lerpjxsXWHM = ColorKt.m279786lerpjxsXWHM(spanStyle.getBackground(), spanStyle2.getBackground(), f14);
        C33520k c33520k = (C33520k) m257584d(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f14);
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(interfaceC33523nM99562b, jM257586f, fontWeightM31090a, c7423y, c7424z, abstractC7402n, str, jM257586f2, C33510a.m99412c(fM99421a), textGeometricTransformM99574a, localeList, jM279786lerpjxsXWHM, c33520k, C3168e2.m13276a(shadow, shadow2, f14), m257585e(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f14), (AbstractC26245g) m257584d(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f14), (DefaultConstructorMarker) null);
    }

    /* renamed from: d */
    public static final <T> T m257584d(T t14, T t15, float f14) {
        return ((double) f14) < 0.5d ? t14 : t15;
    }

    /* renamed from: e */
    public static final C81395a0 m257585e(C81395a0 c81395a0, C81395a0 c81395a02, float f14) {
        if (c81395a0 == null && c81395a02 == null) {
            return null;
        }
        if (c81395a0 == null) {
            c81395a0 = C81395a0.INSTANCE.m257399a();
        }
        if (c81395a02 == null) {
            c81395a02 = C81395a0.INSTANCE.m257399a();
        }
        return C81398c.m257420c(c81395a0, c81395a02, f14);
    }

    /* renamed from: f */
    public static final long m257586f(long j14, long j15, float f14) {
        return (C42774w.m134877g(j14) || C42774w.m134877g(j15)) ? ((C42773v) m257584d(C42773v.m134860b(j14), C42773v.m134860b(j15), f14)).getPackedValue() : C42774w.m134878h(j14, j15, f14);
    }

    /* renamed from: g */
    public static final C81395a0 m257587g(SpanStyle spanStyle, C81395a0 c81395a0) {
        return spanStyle.getPlatformStyle() == null ? c81395a0 : c81395a0 == null ? spanStyle.getPlatformStyle() : spanStyle.getPlatformStyle().m257398b(c81395a0);
    }

    @NotNull
    /* renamed from: h */
    public static final SpanStyle m257588h(@NotNull SpanStyle spanStyle) {
        InterfaceC33523n interfaceC33523nM99566c = spanStyle.getTextForegroundStyle().m99566c(a.f336462d);
        long fontSize = C42774w.m134877g(spanStyle.getFontSize()) ? f336457a : spanStyle.getFontSize();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.m31078d();
        }
        FontWeight fontWeight2 = fontWeight;
        C7423y fontStyle = spanStyle.getFontStyle();
        C7423y c7423yM31186c = C7423y.m31186c(fontStyle != null ? fontStyle.getValue() : C7423y.INSTANCE.m31194b());
        C7424z fontSynthesis = spanStyle.getFontSynthesis();
        C7424z c7424zM31199e = C7424z.m31199e(fontSynthesis != null ? fontSynthesis.getValue() : C7424z.INSTANCE.m31208a());
        AbstractC7402n fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = AbstractC7402n.INSTANCE.m31124a();
        }
        AbstractC7402n abstractC7402n = fontFamily;
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long letterSpacing = C42774w.m134877g(spanStyle.getLetterSpacing()) ? f336458b : spanStyle.getLetterSpacing();
        C33510a baselineShift = spanStyle.getBaselineShift();
        C33510a c33510aM99412c = C33510a.m99412c(baselineShift != null ? baselineShift.getMultiplier() : C33510a.INSTANCE.m99419a());
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.m99573a();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.INSTANCE.m70125a();
        }
        LocaleList localeList2 = localeList;
        long background = spanStyle.getBackground();
        if (background == 16) {
            background = f336459c;
        }
        long j14 = background;
        C33520k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = C33520k.INSTANCE.m99540c();
        }
        C33520k c33520k = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.m13271a();
        }
        Shadow shadow2 = shadow;
        C81395a0 platformStyle = spanStyle.getPlatformStyle();
        AbstractC26245g drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = C26248j.f95199a;
        }
        return new SpanStyle(interfaceC33523nM99566c, fontSize, fontWeight2, c7423yM31186c, c7424zM31199e, abstractC7402n, str, letterSpacing, c33510aM99412c, textGeometricTransform2, localeList2, j14, c33520k, shadow2, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }
}
