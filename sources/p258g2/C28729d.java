package p258g2;

import android.graphics.Typeface;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p197e2.LocaleList;
import p227f2.C26271i;
import p307i2.C33510a;
import p307i2.C33528s;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;
import p396l2.C42775x;
import p396l2.InterfaceC42755d;
import p724x1.SpanStyle;

/* compiled from: TextPaintExtensions.android.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a6\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Lf2/i;", "Lx1/e0;", "style", "Lkotlin/Function4;", "Lc2/n;", "Lc2/d0;", "Lc2/y;", "Lc2/z;", "Landroid/graphics/Typeface;", "resolveTypeface", "Ll2/d;", "density", "", "requiresLetterSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf2/i;Lx1/e0;Lkotlin/jvm/functions/Function4;Ll2/d;Z)Lx1/e0;", "Ll2/v;", "letterSpacing", "Landroidx/compose/ui/graphics/Color;", "background", "Li2/a;", "baselineShift", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JZJLi2/a;)Lx1/e0;", "Li2/s;", "textMotion", "", "e", "(Lf2/i;Li2/s;)V", "d", "(Lx1/e0;)Z", "", "blurRadius", "b", "(F)F", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g2.d */
/* loaded from: classes.dex */
public final class C28729d {
    /* renamed from: a */
    public static final SpanStyle m85662a(@NotNull C26271i c26271i, @NotNull SpanStyle spanStyle, @NotNull Function4<? super AbstractC7402n, ? super FontWeight, ? super C7423y, ? super C7424z, ? extends Typeface> function4, @NotNull InterfaceC42755d interfaceC42755d, boolean z14) {
        long jM134865g = C42773v.m134865g(spanStyle.getFontSize());
        C42775x.Companion companion = C42775x.INSTANCE;
        if (C42775x.m134886g(jM134865g, companion.m134891b())) {
            c26271i.setTextSize(interfaceC42755d.mo6758X0(spanStyle.getFontSize()));
        } else if (C42775x.m134886g(jM134865g, companion.m134890a())) {
            c26271i.setTextSize(c26271i.getTextSize() * C42773v.m134866h(spanStyle.getFontSize()));
        }
        if (m85665d(spanStyle)) {
            AbstractC7402n fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.m31078d();
            }
            C7423y fontStyle = spanStyle.getFontStyle();
            C7423y c7423yM31186c = C7423y.m31186c(fontStyle != null ? fontStyle.getValue() : C7423y.INSTANCE.m31194b());
            C7424z fontSynthesis = spanStyle.getFontSynthesis();
            c26271i.setTypeface(function4.invoke(fontFamily, fontWeight, c7423yM31186c, C7424z.m31199e(fontSynthesis != null ? fontSynthesis.getValue() : C7424z.INSTANCE.m31208a())));
        }
        if (spanStyle.getLocaleList() != null && !Intrinsics.m123810e(spanStyle.getLocaleList(), LocaleList.INSTANCE.m70125a())) {
            C28726a.f106628a.m85631b(c26271i, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !Intrinsics.m123810e(spanStyle.getFontFeatureSettings(), "")) {
            c26271i.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !Intrinsics.m123810e(spanStyle.getTextGeometricTransform(), TextGeometricTransform.INSTANCE.m99573a())) {
            c26271i.setTextScaleX(c26271i.getTextScaleX() * spanStyle.getTextGeometricTransform().getScaleX());
            c26271i.setTextSkewX(c26271i.getTextSkewX() + spanStyle.getTextGeometricTransform().getSkewX());
        }
        c26271i.m78008f(spanStyle.m257561g());
        c26271i.m78007e(spanStyle.m257560f(), C21067m.INSTANCE.m61974a(), spanStyle.m257557c());
        c26271i.m78010h(spanStyle.getShadow());
        c26271i.m78011i(spanStyle.getTextDecoration());
        c26271i.m78009g(spanStyle.getDrawStyle());
        if (C42775x.m134886g(C42773v.m134865g(spanStyle.getLetterSpacing()), companion.m134891b()) && C42773v.m134866h(spanStyle.getLetterSpacing()) != 0.0f) {
            float textSize = c26271i.getTextSize() * c26271i.getTextScaleX();
            float fMo6758X0 = interfaceC42755d.mo6758X0(spanStyle.getLetterSpacing());
            if (textSize != 0.0f) {
                c26271i.setLetterSpacing(fMo6758X0 / textSize);
            }
        } else if (C42775x.m134886g(C42773v.m134865g(spanStyle.getLetterSpacing()), companion.m134890a())) {
            c26271i.setLetterSpacing(C42773v.m134866h(spanStyle.getLetterSpacing()));
        }
        return m85664c(spanStyle.getLetterSpacing(), z14, spanStyle.getBackground(), spanStyle.getBaselineShift());
    }

    /* renamed from: b */
    public static final float m85663b(float f14) {
        if (f14 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f14;
    }

    /* renamed from: c */
    public static final SpanStyle m85664c(long j14, boolean z14, long j15, C33510a c33510a) {
        long jM13138h = j15;
        boolean z15 = false;
        boolean z16 = z14 && C42775x.m134886g(C42773v.m134865g(j14), C42775x.INSTANCE.m134891b()) && C42773v.m134866h(j14) != 0.0f;
        Color.Companion companion = Color.INSTANCE;
        boolean z17 = (Color.m13122p(jM13138h, companion.m13138h()) || Color.m13122p(jM13138h, companion.m13137g())) ? false : true;
        if (c33510a != null) {
            if (!C33510a.m99415f(c33510a.getMultiplier(), C33510a.INSTANCE.m99419a())) {
                z15 = true;
            }
        }
        if (!z16 && !z17 && !z15) {
            return null;
        }
        long jM134870a = z16 ? j14 : C42773v.INSTANCE.m134870a();
        if (!z17) {
            jM13138h = companion.m13138h();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, jM134870a, z15 ? c33510a : null, null, null, jM13138h, null, null, null, null, 63103, null);
    }

    /* renamed from: d */
    public static final boolean m85665d(@NotNull SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.getFontStyle() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    /* renamed from: e */
    public static final void m85666e(@NotNull C26271i c26271i, C33528s c33528s) {
        if (c33528s == null) {
            c33528s = C33528s.INSTANCE.m99583a();
        }
        c26271i.setFlags(c33528s.getSubpixelTextPositioning() ? c26271i.getFlags() | 128 : c26271i.getFlags() & (-129));
        int linearity = c33528s.getLinearity();
        C33528s.b.Companion companion = C33528s.b.INSTANCE;
        if (C33528s.b.m99588e(linearity, companion.m99591b())) {
            c26271i.setFlags(c26271i.getFlags() | 64);
            c26271i.setHinting(0);
        } else if (C33528s.b.m99588e(linearity, companion.m99590a())) {
            c26271i.getFlags();
            c26271i.setHinting(1);
        } else if (!C33528s.b.m99588e(linearity, companion.m99592c())) {
            c26271i.getFlags();
        } else {
            c26271i.getFlags();
            c26271i.setHinting(0);
        }
    }
}
