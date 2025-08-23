package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;
import p724x1.SpanStyle;

/* compiled from: AndroidClipboardManager.android.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010?\u001a\u0004\b@\u0010A\"\u0004\b/\u0010BR(\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\b'\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR(\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bM\u0010\"\u001a\u0004\bU\u0010$\"\u0004\b!\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010X\"\u0004\bO\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bI\u0010^\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, m122960d2 = {"Landroidx/compose/ui/platform/y1;", "", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/v;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Lc2/n;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li2/a;", "baselineShift", "Li2/o;", "textGeometricTransform", "Le2/e;", "localeList", "background", "Li2/k;", "textDecoration", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "<init>", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx1/e0;", "m", "()Lx1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getColor-0d7_KjU", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)V", "b", "getFontSize-XSAIIZE", "e", "Lc2/d0;", "getFontWeight", "()Lc2/d0;", "h", "(Lc2/d0;)V", "d", "Lc2/y;", "getFontStyle-4Lr2A7w", "()Lc2/y;", PhoneLaunchActivity.TAG, "(Lc2/y;)V", "Lc2/z;", "getFontSynthesis-ZQGJjVo", "()Lc2/z;", "g", "(Lc2/z;)V", "Lc2/n;", "getFontFamily", "()Lc2/n;", "setFontFamily", "(Lc2/n;)V", "Ljava/lang/String;", "getFontFeatureSettings", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getLetterSpacing-XSAIIZE", "i", "Li2/a;", "getBaselineShift-5SSeXJ0", "()Li2/a;", "(Li2/a;)V", "j", "Li2/o;", "getTextGeometricTransform", "()Li2/o;", "l", "(Li2/o;)V", "k", "Le2/e;", "getLocaleList", "()Le2/e;", "setLocaleList", "(Le2/e;)V", "getBackground-0d7_KjU", "Li2/k;", "getTextDecoration", "()Li2/k;", "(Li2/k;)V", "n", "Landroidx/compose/ui/graphics/d2;", "getShadow", "()Landroidx/compose/ui/graphics/d2;", "(Landroidx/compose/ui/graphics/d2;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.y1 */
/* loaded from: classes.dex */
public final class C3551y1 {

    /* renamed from: a, reason: from kotlin metadata */
    public long color;

    /* renamed from: b, reason: from kotlin metadata */
    public long fontSize;

    /* renamed from: c, reason: from kotlin metadata */
    public FontWeight fontWeight;

    /* renamed from: d, reason: from kotlin metadata */
    public C7423y fontStyle;

    /* renamed from: e, reason: from kotlin metadata */
    public C7424z fontSynthesis;

    /* renamed from: f, reason: from kotlin metadata */
    public AbstractC7402n fontFamily;

    /* renamed from: g, reason: from kotlin metadata */
    public String fontFeatureSettings;

    /* renamed from: h, reason: from kotlin metadata */
    public long letterSpacing;

    /* renamed from: i, reason: from kotlin metadata */
    public C33510a baselineShift;

    /* renamed from: j, reason: from kotlin metadata */
    public TextGeometricTransform textGeometricTransform;

    /* renamed from: k, reason: from kotlin metadata */
    public LocaleList localeList;

    /* renamed from: l, reason: from kotlin metadata */
    public long background;

    /* renamed from: m, reason: from kotlin metadata */
    public C33520k textDecoration;

    /* renamed from: n, reason: from kotlin metadata */
    public Shadow shadow;

    public /* synthetic */ C3551y1(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow shadow, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, shadow);
    }

    /* renamed from: a */
    public final void m15372a(long j14) {
        this.background = j14;
    }

    /* renamed from: b */
    public final void m15373b(C33510a c33510a) {
        this.baselineShift = c33510a;
    }

    /* renamed from: c */
    public final void m15374c(long j14) {
        this.color = j14;
    }

    /* renamed from: d */
    public final void m15375d(String str) {
        this.fontFeatureSettings = str;
    }

    /* renamed from: e */
    public final void m15376e(long j14) {
        this.fontSize = j14;
    }

    /* renamed from: f */
    public final void m15377f(C7423y c7423y) {
        this.fontStyle = c7423y;
    }

    /* renamed from: g */
    public final void m15378g(C7424z c7424z) {
        this.fontSynthesis = c7424z;
    }

    /* renamed from: h */
    public final void m15379h(FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    /* renamed from: i */
    public final void m15380i(long j14) {
        this.letterSpacing = j14;
    }

    /* renamed from: j */
    public final void m15381j(Shadow shadow) {
        this.shadow = shadow;
    }

    /* renamed from: k */
    public final void m15382k(C33520k c33520k) {
        this.textDecoration = c33520k;
    }

    /* renamed from: l */
    public final void m15383l(TextGeometricTransform textGeometricTransform) {
        this.textGeometricTransform = textGeometricTransform;
    }

    @NotNull
    /* renamed from: m */
    public final SpanStyle m15384m() {
        return new SpanStyle(this.color, this.fontSize, this.fontWeight, this.fontStyle, this.fontSynthesis, this.fontFamily, this.fontFeatureSettings, this.letterSpacing, this.baselineShift, this.textGeometricTransform, this.localeList, this.background, this.textDecoration, this.shadow, null, null, 49152, null);
    }

    public C3551y1(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow shadow) {
        this.color = j14;
        this.fontSize = j15;
        this.fontWeight = fontWeight;
        this.fontStyle = c7423y;
        this.fontSynthesis = c7424z;
        this.fontFamily = abstractC7402n;
        this.fontFeatureSettings = str;
        this.letterSpacing = j16;
        this.baselineShift = c33510a;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j17;
        this.textDecoration = c33520k;
        this.shadow = shadow;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C3551y1(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow shadow, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long jM13138h = (i14 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM134870a = (i14 & 2) != 0 ? C42773v.INSTANCE.m134870a() : j15;
        FontWeight fontWeight2 = (i14 & 4) != 0 ? null : fontWeight;
        C7423y c7423y2 = (i14 & 8) != 0 ? null : c7423y;
        C7424z c7424z2 = (i14 & 16) != 0 ? null : c7424z;
        AbstractC7402n abstractC7402n2 = (i14 & 32) != 0 ? null : abstractC7402n;
        String str2 = (i14 & 64) != 0 ? null : str;
        long jM134870a2 = (i14 & 128) != 0 ? C42773v.INSTANCE.m134870a() : j16;
        C33510a c33510a2 = (i14 & 256) != 0 ? null : c33510a;
        TextGeometricTransform textGeometricTransform2 = (i14 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i14 & 1024) != 0 ? null : localeList;
        long jM13138h2 = (i14 & 2048) != 0 ? Color.INSTANCE.m13138h() : j17;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j18 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j19 = jM13138h2;
        this(jM13138h, jM134870a, fontWeight2, c7423y3, c7424z3, abstractC7402n3, str3, j18, c33510a3, textGeometricTransform3, localeList3, j19, (i14 & 4096) != 0 ? null : c33520k, (i14 & Segment.SIZE) != 0 ? null : shadow, null);
    }
}
