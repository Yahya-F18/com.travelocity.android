package p724x1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.InterfaceC33523n;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;

/* compiled from: SpanStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B¿\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"BÁ\u0001\b\u0016\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010$J\u001b\u0010&\u001a\u00020\u00002\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b&\u0010'JÈ\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020*2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020*2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b/\u0010.J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u000200H\u0000¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u00105R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u00106\u001a\u0004\b7\u00108R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001f\u0010\t\u001a\u0004\u0018\u00010\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u00105R\u001d\u0010\u0010\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bP\u0010:\u001a\u0004\bQ\u0010<R\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bK\u0010R\u001a\u0004\bE\u0010SR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bO\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b;\u0010W\u001a\u0004\bX\u0010YR\u001d\u0010\u0018\u001a\u00020\u00178\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bA\u0010<R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bG\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b?\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bQ\u0010`\u001a\u0004\ba\u0010bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bX\u0010c\u001a\u0004\bP\u0010dR\u0017\u0010#\u001a\u00020\u00178Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0013\u0010g\u001a\u0004\u0018\u00010e8F¢\u0006\u0006\u001a\u0004\bI\u0010fR\u0011\u0010j\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\b=\u0010i\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006k"}, m122960d2 = {"Lx1/e0;", "", "Li2/n;", "textForegroundStyle", "Ll2/v;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Lc2/n;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li2/a;", "baselineShift", "Li2/o;", "textGeometricTransform", "Le2/e;", "localeList", "Landroidx/compose/ui/graphics/Color;", "background", "Li2/k;", "textDecoration", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Lx1/a0;", "platformStyle", "Lf1/g;", "drawStyle", "<init>", "(Li2/n;JLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lx1/a0;Lf1/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "color", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lx1/a0;Lf1/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "y", "(Lx1/e0;)Lx1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lx1/a0;Lf1/g;)Lx1/e0;", "", "equals", "(Ljava/lang/Object;)Z", Defaults.ABLY_VERSION_PARAM, "(Lx1/e0;)Z", "w", "", "hashCode", "()I", "x", "toString", "()Ljava/lang/String;", "Li2/n;", "t", "()Li2/n;", "b", "J", "k", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc2/d0;", "n", "()Lc2/d0;", "d", "Lc2/y;", "l", "()Lc2/y;", "e", "Lc2/z;", "m", "()Lc2/z;", PhoneLaunchActivity.TAG, "Lc2/n;", "i", "()Lc2/n;", "g", "Ljava/lang/String;", "j", "h", "o", "Li2/a;", "()Li2/a;", "Li2/o;", "u", "()Li2/o;", "Le2/e;", "p", "()Le2/e;", "Li2/k;", "s", "()Li2/k;", "Landroidx/compose/ui/graphics/d2;", "r", "()Landroidx/compose/ui/graphics/d2;", "Lx1/a0;", "q", "()Lx1/a0;", "Lf1/g;", "()Lf1/g;", "Landroidx/compose/ui/graphics/b0;", "()Landroidx/compose/ui/graphics/b0;", "brush", "", "()F", "alpha", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.e0, reason: from toString */
/* loaded from: classes.dex */
public final class SpanStyle {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC33523n textForegroundStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long fontSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FontWeight fontWeight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final C7423y fontStyle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final C7424z fontSynthesis;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AbstractC7402n fontFamily;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String fontFeatureSettings;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long letterSpacing;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final C33510a baselineShift;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TextGeometricTransform textGeometricTransform;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final LocaleList localeList;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final long background;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final C33520k textDecoration;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Shadow shadow;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final C81395a0 platformStyle;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final AbstractC26245g drawStyle;

    public /* synthetic */ SpanStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, c81395a0, abstractC26245g);
    }

    /* renamed from: b */
    public static /* synthetic */ SpanStyle m257555b(SpanStyle spanStyle, long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g, int i14, Object obj) {
        long jM257561g = (i14 & 1) != 0 ? spanStyle.m257561g() : j14;
        return spanStyle.m257556a(jM257561g, (i14 & 2) != 0 ? spanStyle.fontSize : j15, (i14 & 4) != 0 ? spanStyle.fontWeight : fontWeight, (i14 & 8) != 0 ? spanStyle.fontStyle : c7423y, (i14 & 16) != 0 ? spanStyle.fontSynthesis : c7424z, (i14 & 32) != 0 ? spanStyle.fontFamily : abstractC7402n, (i14 & 64) != 0 ? spanStyle.fontFeatureSettings : str, (i14 & 128) != 0 ? spanStyle.letterSpacing : j16, (i14 & 256) != 0 ? spanStyle.baselineShift : c33510a, (i14 & 512) != 0 ? spanStyle.textGeometricTransform : textGeometricTransform, (i14 & 1024) != 0 ? spanStyle.localeList : localeList, (i14 & 2048) != 0 ? spanStyle.background : j17, (i14 & 4096) != 0 ? spanStyle.textDecoration : c33520k, (i14 & Segment.SIZE) != 0 ? spanStyle.shadow : c3164d2, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? spanStyle.platformStyle : c81395a0, (i14 & 32768) != 0 ? spanStyle.drawStyle : abstractC26245g);
    }

    @NotNull
    /* renamed from: a */
    public final SpanStyle m257556a(long color, long fontSize, FontWeight fontWeight, C7423y fontStyle, C7424z fontSynthesis, AbstractC7402n fontFamily, String fontFeatureSettings, long letterSpacing, C33510a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, C33520k textDecoration, Shadow shadow, C81395a0 platformStyle, AbstractC26245g drawStyle) {
        return new SpanStyle(Color.m13122p(color, m257561g()) ? this.textForegroundStyle : InterfaceC33523n.INSTANCE.m99568b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    /* renamed from: c */
    public final float m257557c() {
        return this.textForegroundStyle.mo99422a();
    }

    /* renamed from: d, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* renamed from: e, reason: from getter */
    public final C33510a getBaselineShift() {
        return this.baselineShift;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpanStyle)) {
            return false;
        }
        SpanStyle spanStyle = (SpanStyle) other;
        return m257576v(spanStyle) && m257577w(spanStyle);
    }

    /* renamed from: f */
    public final AbstractC3154b0 m257560f() {
        return this.textForegroundStyle.mo99424e();
    }

    /* renamed from: g */
    public final long m257561g() {
        return this.textForegroundStyle.mo99423d();
    }

    /* renamed from: h, reason: from getter */
    public final AbstractC26245g getDrawStyle() {
        return this.drawStyle;
    }

    public int hashCode() {
        int iM13128v = Color.m13128v(m257561g()) * 31;
        AbstractC3154b0 abstractC3154b0M257560f = m257560f();
        int iHashCode = (((((iM13128v + (abstractC3154b0M257560f != null ? abstractC3154b0M257560f.hashCode() : 0)) * 31) + Float.hashCode(m257557c())) * 31) + C42773v.m134867i(this.fontSize)) * 31;
        FontWeight fontWeight = this.fontWeight;
        int weight = (iHashCode + (fontWeight != null ? fontWeight.getWeight() : 0)) * 31;
        C7423y c7423y = this.fontStyle;
        int iM31190g = (weight + (c7423y != null ? C7423y.m31190g(c7423y.getValue()) : 0)) * 31;
        C7424z c7424z = this.fontSynthesis;
        int iM31203i = (iM31190g + (c7424z != null ? C7424z.m31203i(c7424z.getValue()) : 0)) * 31;
        AbstractC7402n abstractC7402n = this.fontFamily;
        int iHashCode2 = (iM31203i + (abstractC7402n != null ? abstractC7402n.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + C42773v.m134867i(this.letterSpacing)) * 31;
        C33510a c33510a = this.baselineShift;
        int iM99416g = (iHashCode3 + (c33510a != null ? C33510a.m99416g(c33510a.getMultiplier()) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode4 = (iM99416g + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iHashCode5 = (((iHashCode4 + (localeList != null ? localeList.hashCode() : 0)) * 31) + Color.m13128v(this.background)) * 31;
        C33520k c33520k = this.textDecoration;
        int iHashCode6 = (iHashCode5 + (c33520k != null ? c33520k.hashCode() : 0)) * 31;
        Shadow c3164d2 = this.shadow;
        int iHashCode7 = (iHashCode6 + (c3164d2 != null ? c3164d2.hashCode() : 0)) * 31;
        C81395a0 c81395a0 = this.platformStyle;
        int iHashCode8 = (iHashCode7 + (c81395a0 != null ? c81395a0.hashCode() : 0)) * 31;
        AbstractC26245g abstractC26245g = this.drawStyle;
        return iHashCode8 + (abstractC26245g != null ? abstractC26245g.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final AbstractC7402n getFontFamily() {
        return this.fontFamily;
    }

    /* renamed from: j, reason: from getter */
    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    /* renamed from: k, reason: from getter */
    public final long getFontSize() {
        return this.fontSize;
    }

    /* renamed from: l, reason: from getter */
    public final C7423y getFontStyle() {
        return this.fontStyle;
    }

    /* renamed from: m, reason: from getter */
    public final C7424z getFontSynthesis() {
        return this.fontSynthesis;
    }

    /* renamed from: n, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* renamed from: o, reason: from getter */
    public final long getLetterSpacing() {
        return this.letterSpacing;
    }

    /* renamed from: p, reason: from getter */
    public final LocaleList getLocaleList() {
        return this.localeList;
    }

    /* renamed from: q, reason: from getter */
    public final C81395a0 getPlatformStyle() {
        return this.platformStyle;
    }

    /* renamed from: r, reason: from getter */
    public final Shadow getShadow() {
        return this.shadow;
    }

    /* renamed from: s, reason: from getter */
    public final C33520k getTextDecoration() {
        return this.textDecoration;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final InterfaceC33523n getTextForegroundStyle() {
        return this.textForegroundStyle;
    }

    @NotNull
    public String toString() {
        return "SpanStyle(color=" + ((Object) Color.m13129w(m257561g())) + ", brush=" + m257560f() + ", alpha=" + m257557c() + ", fontSize=" + ((Object) C42773v.m134868j(this.fontSize)) + ", fontWeight=" + this.fontWeight + ", fontStyle=" + this.fontStyle + ", fontSynthesis=" + this.fontSynthesis + ", fontFamily=" + this.fontFamily + ", fontFeatureSettings=" + this.fontFeatureSettings + ", letterSpacing=" + ((Object) C42773v.m134868j(this.letterSpacing)) + ", baselineShift=" + this.baselineShift + ", textGeometricTransform=" + this.textGeometricTransform + ", localeList=" + this.localeList + ", background=" + ((Object) Color.m13129w(this.background)) + ", textDecoration=" + this.textDecoration + ", shadow=" + this.shadow + ", platformStyle=" + this.platformStyle + ", drawStyle=" + this.drawStyle + ')';
    }

    /* renamed from: u, reason: from getter */
    public final TextGeometricTransform getTextGeometricTransform() {
        return this.textGeometricTransform;
    }

    /* renamed from: v */
    public final boolean m257576v(@NotNull SpanStyle other) {
        if (this == other) {
            return true;
        }
        return C42773v.m134863e(this.fontSize, other.fontSize) && Intrinsics.m123810e(this.fontWeight, other.fontWeight) && Intrinsics.m123810e(this.fontStyle, other.fontStyle) && Intrinsics.m123810e(this.fontSynthesis, other.fontSynthesis) && Intrinsics.m123810e(this.fontFamily, other.fontFamily) && Intrinsics.m123810e(this.fontFeatureSettings, other.fontFeatureSettings) && C42773v.m134863e(this.letterSpacing, other.letterSpacing) && Intrinsics.m123810e(this.baselineShift, other.baselineShift) && Intrinsics.m123810e(this.textGeometricTransform, other.textGeometricTransform) && Intrinsics.m123810e(this.localeList, other.localeList) && Color.m13122p(this.background, other.background) && Intrinsics.m123810e(this.platformStyle, other.platformStyle);
    }

    /* renamed from: w */
    public final boolean m257577w(@NotNull SpanStyle other) {
        return Intrinsics.m123810e(this.textForegroundStyle, other.textForegroundStyle) && Intrinsics.m123810e(this.textDecoration, other.textDecoration) && Intrinsics.m123810e(this.shadow, other.shadow) && Intrinsics.m123810e(this.drawStyle, other.drawStyle);
    }

    /* renamed from: x */
    public final int m257578x() {
        int iM134867i = C42773v.m134867i(this.fontSize) * 31;
        FontWeight fontWeight = this.fontWeight;
        int weight = (iM134867i + (fontWeight != null ? fontWeight.getWeight() : 0)) * 31;
        C7423y c7423y = this.fontStyle;
        int iM31190g = (weight + (c7423y != null ? C7423y.m31190g(c7423y.getValue()) : 0)) * 31;
        C7424z c7424z = this.fontSynthesis;
        int iM31203i = (iM31190g + (c7424z != null ? C7424z.m31203i(c7424z.getValue()) : 0)) * 31;
        AbstractC7402n abstractC7402n = this.fontFamily;
        int iHashCode = (iM31203i + (abstractC7402n != null ? abstractC7402n.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + C42773v.m134867i(this.letterSpacing)) * 31;
        C33510a c33510a = this.baselineShift;
        int iM99416g = (iHashCode2 + (c33510a != null ? C33510a.m99416g(c33510a.getMultiplier()) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode3 = (iM99416g + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iHashCode4 = (((iHashCode3 + (localeList != null ? localeList.hashCode() : 0)) * 31) + Color.m13128v(this.background)) * 31;
        C81395a0 c81395a0 = this.platformStyle;
        return iHashCode4 + (c81395a0 != null ? c81395a0.hashCode() : 0);
    }

    @NotNull
    /* renamed from: y */
    public final SpanStyle m257579y(SpanStyle other) {
        return other == null ? this : C81405f0.m257582b(this, other.textForegroundStyle.mo99423d(), other.textForegroundStyle.mo99424e(), other.textForegroundStyle.mo99422a(), other.fontSize, other.fontWeight, other.fontStyle, other.fontSynthesis, other.fontFamily, other.fontFeatureSettings, other.letterSpacing, other.baselineShift, other.textGeometricTransform, other.localeList, other.background, other.textDecoration, other.shadow, other.platformStyle, other.drawStyle);
    }

    public /* synthetic */ SpanStyle(InterfaceC33523n interfaceC33523n, long j14, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j15, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j16, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC33523n, j14, fontWeight, c7423y, c7424z, abstractC7402n, str, j15, c33510a, textGeometricTransform, localeList, j16, c33520k, c3164d2, c81395a0, abstractC26245g);
    }

    public SpanStyle(InterfaceC33523n interfaceC33523n, long j14, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j15, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j16, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g) {
        this.textForegroundStyle = interfaceC33523n;
        this.fontSize = j14;
        this.fontWeight = fontWeight;
        this.fontStyle = c7423y;
        this.fontSynthesis = c7424z;
        this.fontFamily = abstractC7402n;
        this.fontFeatureSettings = str;
        this.letterSpacing = j15;
        this.baselineShift = c33510a;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j16;
        this.textDecoration = c33520k;
        this.shadow = c3164d2;
        this.platformStyle = c81395a0;
        this.drawStyle = abstractC26245g;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SpanStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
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
        C33520k c33520k2 = (i14 & 4096) != 0 ? null : c33520k;
        long j18 = jM13138h;
        Shadow c3164d22 = (i14 & Segment.SIZE) != 0 ? null : c3164d2;
        C81395a0 c81395a02 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : c81395a0;
        long j19 = jM134870a;
        FontWeight fontWeight3 = fontWeight2;
        C33520k c33520k3 = c33520k2;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j24 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j25 = jM13138h2;
        this(j18, j19, fontWeight3, c7423y3, c7424z3, abstractC7402n3, str3, j24, c33510a3, textGeometricTransform3, localeList3, j25, c33520k3, c3164d22, c81395a02, (i14 & 32768) != 0 ? null : abstractC26245g, (DefaultConstructorMarker) null);
    }

    public SpanStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C81395a0 c81395a0, AbstractC26245g abstractC26245g) {
        this(InterfaceC33523n.INSTANCE.m99568b(j14), j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, c81395a0, abstractC26245g, (DefaultConstructorMarker) null);
    }
}
