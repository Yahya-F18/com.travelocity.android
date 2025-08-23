package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33521l;
import p307i2.C33527r;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextIndent;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.EnumC42771t;

/* compiled from: ParagraphStyle.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001af\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Lx1/v;", "start", "stop", "", "fraction", "b", "(Lx1/v;Lx1/v;F)Lx1/v;", "Lx1/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/z;Lx1/z;F)Lx1/z;", "style", "Ll2/t;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "e", "(Lx1/v;Ll2/t;)Lx1/v;", "Li2/j;", "textAlign", "Li2/l;", "textDirection", "Ll2/v;", "lineHeight", "Li2/q;", "textIndent", "platformStyle", "Li2/h;", "lineHeightStyle", "Li2/f;", "lineBreak", "Li2/e;", HeadingElement.JSON_PROPERTY_HYPHENS, "Li2/s;", "textMotion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/v;IIJLi2/q;Lx1/z;Li2/h;IILi2/s;)Lx1/v;", "other", "d", "(Lx1/v;Lx1/z;)Lx1/z;", "J", "DefaultLineHeight", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.w */
/* loaded from: classes.dex */
public final class C81438w {

    /* renamed from: a */
    public static final long f336564a = C42773v.INSTANCE.m134870a();

    @NotNull
    /* renamed from: a */
    public static final ParagraphStyle m257836a(@NotNull ParagraphStyle paragraphStyle, int i14, int i15, long j14, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s) {
        long j15;
        int textAlign = i14;
        TextIndent textIndent2 = textIndent;
        C33519j.Companion companion = C33519j.INSTANCE;
        if (C33519j.m99521k(textAlign, companion.m99531g()) || C33519j.m99521k(textAlign, paragraphStyle.getTextAlign())) {
            if (C42774w.m134877g(j14)) {
                j15 = j14;
            } else {
                j15 = j14;
                if (C42773v.m134863e(j15, paragraphStyle.getLineHeight())) {
                }
            }
            if ((textIndent2 == null || Intrinsics.m123810e(textIndent2, paragraphStyle.getTextIndent())) && ((C33521l.m99551j(i15, C33521l.INSTANCE.m99560f()) || C33521l.m99551j(i15, paragraphStyle.getTextDirection())) && ((platformParagraphStyle == null || Intrinsics.m123810e(platformParagraphStyle, paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || Intrinsics.m123810e(lineHeightStyle, paragraphStyle.getLineHeightStyle())) && ((C33515f.m99444f(i16, C33515f.INSTANCE.m99452b()) || C33515f.m99444f(i16, paragraphStyle.getLineBreak())) && ((C33514e.m99432g(i17, C33514e.INSTANCE.m99438c()) || C33514e.m99432g(i17, paragraphStyle.getHyphens())) && (c33528s == null || Intrinsics.m123810e(c33528s, paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j15 = j14;
        }
        long lineHeight = C42774w.m134877g(j15) ? paragraphStyle.getLineHeight() : j15;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (C33519j.m99521k(textAlign, companion.m99531g())) {
            textAlign = paragraphStyle.getTextAlign();
        }
        return new ParagraphStyle(textAlign, !C33521l.m99551j(i15, C33521l.INSTANCE.m99560f()) ? i15 : paragraphStyle.getTextDirection(), lineHeight, textIndent3, m257839d(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !C33515f.m99444f(i16, C33515f.INSTANCE.m99452b()) ? i16 : paragraphStyle.getLineBreak(), !C33514e.m99432g(i17, C33514e.INSTANCE.m99438c()) ? i17 : paragraphStyle.getHyphens(), c33528s == null ? paragraphStyle.getTextMotion() : c33528s, null);
    }

    @NotNull
    /* renamed from: b */
    public static final ParagraphStyle m257837b(@NotNull ParagraphStyle paragraphStyle, @NotNull ParagraphStyle paragraphStyle2, float f14) {
        int value = ((C33519j) C81405f0.m257584d(C33519j.m99518h(paragraphStyle.getTextAlign()), C33519j.m99518h(paragraphStyle2.getTextAlign()), f14)).getValue();
        int value2 = ((C33521l) C81405f0.m257584d(C33521l.m99548g(paragraphStyle.getTextDirection()), C33521l.m99548g(paragraphStyle2.getTextDirection()), f14)).getValue();
        long jM257586f = C81405f0.m257586f(paragraphStyle.getLineHeight(), paragraphStyle2.getLineHeight(), f14);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.m99578a();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.INSTANCE.m99578a();
        }
        return new ParagraphStyle(value, value2, jM257586f, C33527r.m99579a(textIndent, textIndent2, f14), m257838c(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f14), (LineHeightStyle) C81405f0.m257584d(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f14), ((C33515f) C81405f0.m257584d(C33515f.m99441c(paragraphStyle.getLineBreak()), C33515f.m99441c(paragraphStyle2.getLineBreak()), f14)).getMask(), ((C33514e) C81405f0.m257584d(C33514e.m99429d(paragraphStyle.getHyphens()), C33514e.m99429d(paragraphStyle2.getHyphens()), f14)).getValue(), (C33528s) C81405f0.m257584d(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f14), null);
    }

    /* renamed from: c */
    public static final PlatformParagraphStyle m257838c(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f14) {
        if (platformParagraphStyle == null && platformParagraphStyle2 == null) {
            return null;
        }
        if (platformParagraphStyle == null) {
            platformParagraphStyle = PlatformParagraphStyle.INSTANCE.m257872a();
        }
        if (platformParagraphStyle2 == null) {
            platformParagraphStyle2 = PlatformParagraphStyle.INSTANCE.m257872a();
        }
        return C81398c.m257419b(platformParagraphStyle, platformParagraphStyle2, f14);
    }

    /* renamed from: d */
    public static final PlatformParagraphStyle m257839d(ParagraphStyle paragraphStyle, PlatformParagraphStyle platformParagraphStyle) {
        return paragraphStyle.getPlatformStyle() == null ? platformParagraphStyle : platformParagraphStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().m257871d(platformParagraphStyle);
    }

    @NotNull
    /* renamed from: e */
    public static final ParagraphStyle m257840e(@NotNull ParagraphStyle paragraphStyle, @NotNull EnumC42771t enumC42771t) {
        int textAlign = paragraphStyle.getTextAlign();
        C33519j.Companion companion = C33519j.INSTANCE;
        int iM99530f = C33519j.m99521k(textAlign, companion.m99531g()) ? companion.m99530f() : paragraphStyle.getTextAlign();
        int iM257845e = C81439w0.m257845e(enumC42771t, paragraphStyle.getTextDirection());
        long lineHeight = C42774w.m134877g(paragraphStyle.getLineHeight()) ? f336564a : paragraphStyle.getLineHeight();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.m99578a();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int lineBreak = paragraphStyle.getLineBreak();
        C33515f.Companion companion2 = C33515f.INSTANCE;
        int iM99451a = C33515f.m99444f(lineBreak, companion2.m99452b()) ? companion2.m99451a() : paragraphStyle.getLineBreak();
        int hyphens = paragraphStyle.getHyphens();
        C33514e.Companion companion3 = C33514e.INSTANCE;
        int iM99437b = C33514e.m99432g(hyphens, companion3.m99438c()) ? companion3.m99437b() : paragraphStyle.getHyphens();
        C33528s textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = C33528s.INSTANCE.m99583a();
        }
        return new ParagraphStyle(iM99530f, iM257845e, lineHeight, textIndent2, platformStyle, lineHeightStyle, iM99451a, iM99437b, textMotion, null);
    }
}
