package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33521l;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextIndent;
import p396l2.C42773v;

/* compiled from: ParagraphStyle.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018Jr\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b%\u0010 R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010 R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b1\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u001d\u0010\u000f\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b,\u0010 R\u001d\u0010\u0011\u001a\u00020\u00108\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b(\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b'\u00106\u001a\u0004\b7\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Lx1/v;", "", "Li2/j;", "textAlign", "Li2/l;", "textDirection", "Ll2/v;", "lineHeight", "Li2/q;", "textIndent", "Lx1/z;", "platformStyle", "Li2/h;", "lineHeightStyle", "Li2/f;", "lineBreak", "Li2/e;", HeadingElement.JSON_PROPERTY_HYPHENS, "Li2/s;", "textMotion", "<init>", "(IIJLi2/q;Lx1/z;Li2/h;IILi2/s;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "l", "(Lx1/v;)Lx1/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIJLi2/q;Lx1/z;Li2/h;IILi2/s;)Lx1/v;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "h", "b", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "e", "()J", "d", "Li2/q;", "j", "()Li2/q;", "Lx1/z;", "g", "()Lx1/z;", PhoneLaunchActivity.TAG, "Li2/h;", "()Li2/h;", "Li2/s;", "k", "()Li2/s;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.v, reason: from toString */
/* loaded from: classes.dex */
public final class ParagraphStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int textAlign;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int textDirection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long lineHeight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TextIndent textIndent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PlatformParagraphStyle platformStyle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LineHeightStyle lineHeightStyle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int lineBreak;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int hyphens;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final C33528s textMotion;

    public /* synthetic */ ParagraphStyle(int i14, int i15, long j14, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, j14, textIndent, platformParagraphStyle, lineHeightStyle, i16, i17, c33528s);
    }

    /* renamed from: b */
    public static /* synthetic */ ParagraphStyle m257782b(ParagraphStyle paragraphStyle, int i14, int i15, long j14, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = paragraphStyle.textAlign;
        }
        if ((i18 & 2) != 0) {
            i15 = paragraphStyle.textDirection;
        }
        if ((i18 & 4) != 0) {
            j14 = paragraphStyle.lineHeight;
        }
        if ((i18 & 8) != 0) {
            textIndent = paragraphStyle.textIndent;
        }
        if ((i18 & 16) != 0) {
            platformParagraphStyle = paragraphStyle.platformStyle;
        }
        if ((i18 & 32) != 0) {
            lineHeightStyle = paragraphStyle.lineHeightStyle;
        }
        if ((i18 & 64) != 0) {
            i16 = paragraphStyle.lineBreak;
        }
        if ((i18 & 128) != 0) {
            i17 = paragraphStyle.hyphens;
        }
        if ((i18 & 256) != 0) {
            c33528s = paragraphStyle.textMotion;
        }
        int i19 = i17;
        C33528s c33528s2 = c33528s;
        long j15 = j14;
        return paragraphStyle.m257783a(i14, i15, j15, textIndent, platformParagraphStyle, lineHeightStyle, i16, i19, c33528s2);
    }

    @NotNull
    /* renamed from: a */
    public final ParagraphStyle m257783a(int textAlign, int textDirection, long lineHeight, TextIndent textIndent, PlatformParagraphStyle platformStyle, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, C33528s textMotion) {
        return new ParagraphStyle(textAlign, textDirection, lineHeight, textIndent, platformStyle, lineHeightStyle, lineBreak, hyphens, textMotion, null);
    }

    /* renamed from: c, reason: from getter */
    public final int getHyphens() {
        return this.hyphens;
    }

    /* renamed from: d, reason: from getter */
    public final int getLineBreak() {
        return this.lineBreak;
    }

    /* renamed from: e, reason: from getter */
    public final long getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParagraphStyle)) {
            return false;
        }
        ParagraphStyle paragraphStyle = (ParagraphStyle) other;
        return C33519j.m99521k(this.textAlign, paragraphStyle.textAlign) && C33521l.m99551j(this.textDirection, paragraphStyle.textDirection) && C42773v.m134863e(this.lineHeight, paragraphStyle.lineHeight) && Intrinsics.m123810e(this.textIndent, paragraphStyle.textIndent) && Intrinsics.m123810e(this.platformStyle, paragraphStyle.platformStyle) && Intrinsics.m123810e(this.lineHeightStyle, paragraphStyle.lineHeightStyle) && C33515f.m99444f(this.lineBreak, paragraphStyle.lineBreak) && C33514e.m99432g(this.hyphens, paragraphStyle.hyphens) && Intrinsics.m123810e(this.textMotion, paragraphStyle.textMotion);
    }

    /* renamed from: f, reason: from getter */
    public final LineHeightStyle getLineHeightStyle() {
        return this.lineHeightStyle;
    }

    /* renamed from: g, reason: from getter */
    public final PlatformParagraphStyle getPlatformStyle() {
        return this.platformStyle;
    }

    /* renamed from: h, reason: from getter */
    public final int getTextAlign() {
        return this.textAlign;
    }

    public int hashCode() {
        int iM99522l = ((((C33519j.m99522l(this.textAlign) * 31) + C33521l.m99552k(this.textDirection)) * 31) + C42773v.m134867i(this.lineHeight)) * 31;
        TextIndent textIndent = this.textIndent;
        int iHashCode = (iM99522l + (textIndent != null ? textIndent.hashCode() : 0)) * 31;
        PlatformParagraphStyle platformParagraphStyle = this.platformStyle;
        int iHashCode2 = (iHashCode + (platformParagraphStyle != null ? platformParagraphStyle.hashCode() : 0)) * 31;
        LineHeightStyle lineHeightStyle = this.lineHeightStyle;
        int iHashCode3 = (((((iHashCode2 + (lineHeightStyle != null ? lineHeightStyle.hashCode() : 0)) * 31) + C33515f.m99448j(this.lineBreak)) * 31) + C33514e.m99433h(this.hyphens)) * 31;
        C33528s c33528s = this.textMotion;
        return iHashCode3 + (c33528s != null ? c33528s.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getTextDirection() {
        return this.textDirection;
    }

    /* renamed from: j, reason: from getter */
    public final TextIndent getTextIndent() {
        return this.textIndent;
    }

    /* renamed from: k, reason: from getter */
    public final C33528s getTextMotion() {
        return this.textMotion;
    }

    @NotNull
    /* renamed from: l */
    public final ParagraphStyle m257793l(ParagraphStyle other) {
        return other == null ? this : C81438w.m257836a(this, other.textAlign, other.textDirection, other.lineHeight, other.textIndent, other.platformStyle, other.lineHeightStyle, other.lineBreak, other.hyphens, other.textMotion);
    }

    @NotNull
    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C33519j.m99523m(this.textAlign)) + ", textDirection=" + ((Object) C33521l.m99553l(this.textDirection)) + ", lineHeight=" + ((Object) C42773v.m134868j(this.lineHeight)) + ", textIndent=" + this.textIndent + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + this.lineHeightStyle + ", lineBreak=" + ((Object) C33515f.m99449k(this.lineBreak)) + ", hyphens=" + ((Object) C33514e.m99434i(this.hyphens)) + ", textMotion=" + this.textMotion + ')';
    }

    public ParagraphStyle(int i14, int i15, long j14, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s) {
        this.textAlign = i14;
        this.textDirection = i15;
        this.lineHeight = j14;
        this.textIndent = textIndent;
        this.platformStyle = platformParagraphStyle;
        this.lineHeightStyle = lineHeightStyle;
        this.lineBreak = i16;
        this.hyphens = i17;
        this.textMotion = c33528s;
        if (C42773v.m134863e(j14, C42773v.INSTANCE.m134870a()) || C42773v.m134866h(j14) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C42773v.m134866h(j14) + ')').toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ParagraphStyle(int i14, int i15, long j14, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        int iM99531g = (i18 & 1) != 0 ? C33519j.INSTANCE.m99531g() : i14;
        int iM99560f = (i18 & 2) != 0 ? C33521l.INSTANCE.m99560f() : i15;
        long jM134870a = (i18 & 4) != 0 ? C42773v.INSTANCE.m134870a() : j14;
        TextIndent textIndent2 = (i18 & 8) != 0 ? null : textIndent;
        PlatformParagraphStyle platformParagraphStyle2 = (i18 & 16) != 0 ? null : platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = (i18 & 32) != 0 ? null : lineHeightStyle;
        int iM99452b = (i18 & 64) != 0 ? C33515f.INSTANCE.m99452b() : i16;
        int iM99438c = (i18 & 128) != 0 ? C33514e.INSTANCE.m99438c() : i17;
        this(iM99531g, iM99560f, jM134870a, textIndent2, platformParagraphStyle2, lineHeightStyle2, iM99452b, iM99438c, (i18 & 256) == 0 ? c33528s : null, null);
    }
}
