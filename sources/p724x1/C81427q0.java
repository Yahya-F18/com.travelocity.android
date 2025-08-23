package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;

/* compiled from: TextMeasurer.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u008a\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!Jt\u0010#\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\"2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Lx1/q0;", "", "Lc2/n$b;", "defaultFontFamilyResolver", "Ll2/d;", "defaultDensity", "Ll2/t;", "defaultLayoutDirection", "", "cacheSize", "<init>", "(Lc2/n$b;Ll2/d;Ll2/t;I)V", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "maxLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ll2/b;", "constraints", "layoutDirection", "density", "fontFamilyResolver", "skipCache", "Lx1/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/d;Lx1/v0;IZILjava/util/List;JLl2/t;Ll2/d;Lc2/n$b;Z)Lx1/o0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lx1/v0;IZIJLl2/t;Ll2/d;Lc2/n$b;Z)Lx1/o0;", "Lc2/n$b;", "b", "Ll2/d;", "Ll2/t;", "d", "I", "Lx1/m0;", "e", "Lx1/m0;", "textLayoutCache", PhoneLaunchActivity.TAG, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.q0 */
/* loaded from: classes.dex */
public final class C81427q0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7402n.b defaultFontFamilyResolver;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d defaultDensity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t defaultLayoutDirection;

    /* renamed from: d, reason: from kotlin metadata */
    public final int cacheSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final C81419m0 textLayoutCache;

    /* compiled from: TextMeasurer.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx1/q0$a;", "", "<init>", "()V", "Lx1/n0;", "textLayoutInput", "Lx1/o0;", "b", "(Lx1/n0;)Lx1/o0;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.q0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final TextLayoutResult m257746b(TextLayoutInput textLayoutInput) {
            C81416l c81416l = new C81416l(textLayoutInput.getText(), C81439w0.m257844d(textLayoutInput.getStyle(), textLayoutInput.getLayoutDirection()), textLayoutInput.m257681g(), textLayoutInput.getDensity(), textLayoutInput.getFontFamilyResolver());
            int iM134729n = C42753b.m134729n(textLayoutInput.getConstraints());
            int iM134727l = ((textLayoutInput.getSoftWrap() || C33529t.m99599g(textLayoutInput.getOverflow(), C33529t.INSTANCE.m99604b())) && C42753b.m134723h(textLayoutInput.getConstraints())) ? C42753b.m134727l(textLayoutInput.getConstraints()) : Integer.MAX_VALUE;
            int maxLines = (textLayoutInput.getSoftWrap() || !C33529t.m99599g(textLayoutInput.getOverflow(), C33529t.INSTANCE.m99604b())) ? textLayoutInput.getMaxLines() : 1;
            if (iM134729n != iM134727l) {
                iM134727l = C41123b.m123979q(C81434u.m257776d(c81416l.mo77986d()), iM134729n, iM134727l);
            }
            return new TextLayoutResult(textLayoutInput, new C81414k(c81416l, C42753b.INSTANCE.m134735b(0, iM134727l, 0, C42753b.m134726k(textLayoutInput.getConstraints())), maxLines, C33529t.m99599g(textLayoutInput.getOverflow(), C33529t.INSTANCE.m99604b()), null), C42754c.m134744f(textLayoutInput.getConstraints(), C42770s.m134851a((int) Math.ceil(r4.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), (int) Math.ceil(r4.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))), null);
        }

        public Companion() {
        }
    }

    public C81427q0(@NotNull AbstractC7402n.b bVar, @NotNull InterfaceC42755d interfaceC42755d, @NotNull EnumC42771t enumC42771t, int i14) {
        this.defaultFontFamilyResolver = bVar;
        this.defaultDensity = interfaceC42755d;
        this.defaultLayoutDirection = enumC42771t;
        this.cacheSize = i14;
        this.textLayoutCache = i14 > 0 ? new C81419m0(i14) : null;
    }

    /* renamed from: b */
    public static /* synthetic */ TextLayoutResult m257741b(C81427q0 c81427q0, String str, TextStyle textStyle, int i14, boolean z14, int i15, long j14, EnumC42771t enumC42771t, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, boolean z15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            textStyle = TextStyle.INSTANCE.m257835a();
        }
        TextStyle textStyle2 = textStyle;
        if ((i16 & 4) != 0) {
            i14 = C33529t.INSTANCE.m99603a();
        }
        return c81427q0.m257743a(str, textStyle2, i14, (i16 & 8) != 0 ? true : z14, (i16 & 16) != 0 ? Integer.MAX_VALUE : i15, (i16 & 32) != 0 ? C42754c.m134740b(0, 0, 0, 0, 15, null) : j14, (i16 & 64) != 0 ? c81427q0.defaultLayoutDirection : enumC42771t, (i16 & 128) != 0 ? c81427q0.defaultDensity : interfaceC42755d, (i16 & 256) != 0 ? c81427q0.defaultFontFamilyResolver : bVar, (i16 & 512) != 0 ? false : z15);
    }

    /* renamed from: d */
    public static /* synthetic */ TextLayoutResult m257742d(C81427q0 c81427q0, C81400d c81400d, TextStyle textStyle, int i14, boolean z14, int i15, List list, long j14, EnumC42771t enumC42771t, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, boolean z15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            textStyle = TextStyle.INSTANCE.m257835a();
        }
        return c81427q0.m257744c(c81400d, textStyle, (i16 & 4) != 0 ? C33529t.INSTANCE.m99603a() : i14, (i16 & 8) != 0 ? true : z14, (i16 & 16) != 0 ? Integer.MAX_VALUE : i15, (i16 & 32) != 0 ? C41063f.m123527n() : list, (i16 & 64) != 0 ? C42754c.m134740b(0, 0, 0, 0, 15, null) : j14, (i16 & 128) != 0 ? c81427q0.defaultLayoutDirection : enumC42771t, (i16 & 256) != 0 ? c81427q0.defaultDensity : interfaceC42755d, (i16 & 512) != 0 ? c81427q0.defaultFontFamilyResolver : bVar, (i16 & 1024) != 0 ? false : z15);
    }

    @NotNull
    /* renamed from: a */
    public final TextLayoutResult m257743a(@NotNull String text, @NotNull TextStyle style, int overflow, boolean softWrap, int maxLines, long constraints, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density, @NotNull AbstractC7402n.b fontFamilyResolver, boolean skipCache) {
        return m257742d(this, new C81400d(text, null, null, 6, null), style, overflow, softWrap, maxLines, null, constraints, layoutDirection, density, fontFamilyResolver, skipCache, 32, null);
    }

    @NotNull
    /* renamed from: c */
    public final TextLayoutResult m257744c(@NotNull C81400d text, @NotNull TextStyle style, int overflow, boolean softWrap, int maxLines, @NotNull List<C81400d.Range<Placeholder>> placeholders, long constraints, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density, @NotNull AbstractC7402n.b fontFamilyResolver, boolean skipCache) {
        C81419m0 c81419m0;
        TextLayoutInput textLayoutInput = new TextLayoutInput(text, style, placeholders, maxLines, softWrap, overflow, density, layoutDirection, fontFamilyResolver, constraints, (DefaultConstructorMarker) null);
        TextLayoutResult textLayoutResultM257669a = (skipCache || (c81419m0 = this.textLayoutCache) == null) ? null : c81419m0.m257669a(textLayoutInput);
        if (textLayoutResultM257669a != null) {
            return textLayoutResultM257669a.m257691a(textLayoutInput, C42754c.m134744f(constraints, C42770s.m134851a(C81434u.m257776d(textLayoutResultM257669a.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), C81434u.m257776d(textLayoutResultM257669a.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))));
        }
        TextLayoutResult textLayoutResultM257746b = INSTANCE.m257746b(textLayoutInput);
        C81419m0 c81419m02 = this.textLayoutCache;
        if (c81419m02 != null) {
            c81419m02.m257670b(textLayoutInput, textLayoutResultM257746b);
        }
        return textLayoutResultM257746b;
    }
}
