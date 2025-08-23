package androidx.compose.foundation.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81414k;
import p724x1.C81416l;
import p724x1.C81439w0;
import p724x1.Placeholder;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextDelegate.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000  2\u00020\u0001:\u0001%Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ,\u0010 \u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eø\u0001\u0000¢\u0006\u0004\b \u0010!J\"\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b%\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b)\u0010;R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b9\u0010=R$\u0010D\u001a\u0004\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010I\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\u001bR\u0011\u0010J\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u00100R\u0014\u0010K\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010A\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, m122960d2 = {"Landroidx/compose/foundation/text/g0;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "maxLines", "minLines", "", "softWrap", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "<init>", "(Lx1/d;Lx1/v0;IIZILl2/d;Lc2/n$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/t;", "layoutDirection", "", "m", "(Ll2/t;)V", "Ll2/b;", "constraints", "Lx1/o0;", "prevResult", "l", "(JLl2/t;Lx1/o0;)Lx1/o0;", "Lx1/k;", "n", "(JLl2/t;)Lx1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "k", "()Lx1/d;", "b", "Lx1/v0;", "j", "()Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "()I", "e", "Z", "i", "()Z", PhoneLaunchActivity.TAG, "g", "Ll2/d;", "()Ll2/d;", "h", "Lc2/n$b;", "()Lc2/n$b;", "Ljava/util/List;", "()Ljava/util/List;", "Lx1/l;", "Lx1/l;", "getParagraphIntrinsics$foundation_release", "()Lx1/l;", "setParagraphIntrinsics$foundation_release", "(Lx1/l;)V", "paragraphIntrinsics", "Ll2/t;", "getIntrinsicsLayoutDirection$foundation_release", "()Ll2/t;", "setIntrinsicsLayoutDirection$foundation_release", "intrinsicsLayoutDirection", "maxIntrinsicWidth", "nonNullIntrinsics", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.g0 */
/* loaded from: classes.dex */
public final class C2383g0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81400d text;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextStyle style;

    /* renamed from: c, reason: from kotlin metadata */
    public final int maxLines;

    /* renamed from: d, reason: from kotlin metadata */
    public final int minLines;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean softWrap;

    /* renamed from: f, reason: from kotlin metadata */
    public final int overflow;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7402n.b fontFamilyResolver;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: j, reason: from kotlin metadata */
    public C81416l paragraphIntrinsics;

    /* renamed from: k, reason: from kotlin metadata */
    public EnumC42771t intrinsicsLayoutDirection;

    public /* synthetic */ C2383g0(C81400d c81400d, TextStyle textStyle, int i14, int i15, boolean z14, int i16, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, i14, i15, z14, i16, interfaceC42755d, bVar, list);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC7402n.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    /* renamed from: c */
    public final int m8985c() {
        return C2386h0.m9011a(m8988f().mo77986d());
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinLines() {
        return this.minLines;
    }

    /* renamed from: f */
    public final C81416l m8988f() {
        C81416l c81416l = this.paragraphIntrinsics;
        if (c81416l != null) {
            return c81416l;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* renamed from: g, reason: from getter */
    public final int getOverflow() {
        return this.overflow;
    }

    @NotNull
    /* renamed from: h */
    public final List<C81400d.Range<Placeholder>> m8990h() {
        return this.placeholders;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSoftWrap() {
        return this.softWrap;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final C81400d getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: l */
    public final TextLayoutResult m8994l(long constraints, @NotNull EnumC42771t layoutDirection, TextLayoutResult prevResult) {
        if (prevResult != null && C2647w0.m10434a(prevResult, this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints)) {
            return prevResult.m257691a(new TextLayoutInput(prevResult.getLayoutInput().getText(), this.style, prevResult.getLayoutInput().m257681g(), prevResult.getLayoutInput().getMaxLines(), prevResult.getLayoutInput().getSoftWrap(), prevResult.getLayoutInput().getOverflow(), prevResult.getLayoutInput().getDensity(), prevResult.getLayoutInput().getLayoutDirection(), prevResult.getLayoutInput().getFontFamilyResolver(), constraints, (DefaultConstructorMarker) null), C42754c.m134744f(constraints, C42770s.m134851a(C2386h0.m9011a(prevResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), C2386h0.m9011a(prevResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))));
        }
        C81414k c81414kM8996n = m8996n(constraints, layoutDirection);
        return new TextLayoutResult(new TextLayoutInput(this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints, (DefaultConstructorMarker) null), c81414kM8996n, C42754c.m134744f(constraints, C42770s.m134851a(C2386h0.m9011a(c81414kM8996n.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), C2386h0.m9011a(c81414kM8996n.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))), null);
    }

    /* renamed from: m */
    public final void m8995m(@NotNull EnumC42771t layoutDirection) {
        C81416l c81416l = this.paragraphIntrinsics;
        if (c81416l == null || layoutDirection != this.intrinsicsLayoutDirection || c81416l.mo77984a()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            c81416l = new C81416l(this.text, C81439w0.m257844d(this.style, layoutDirection), this.placeholders, this.density, this.fontFamilyResolver);
        }
        this.paragraphIntrinsics = c81416l;
    }

    /* renamed from: n */
    public final C81414k m8996n(long constraints, EnumC42771t layoutDirection) {
        m8995m(layoutDirection);
        int iM134729n = C42753b.m134729n(constraints);
        int iM134727l = ((this.softWrap || C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b())) && C42753b.m134723h(constraints)) ? C42753b.m134727l(constraints) : Integer.MAX_VALUE;
        int i14 = (this.softWrap || !C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b())) ? this.maxLines : 1;
        if (iM134729n != iM134727l) {
            iM134727l = C41123b.m123979q(m8985c(), iM134729n, iM134727l);
        }
        return new C81414k(m8988f(), C42753b.INSTANCE.m134735b(0, iM134727l, 0, C42753b.m134726k(constraints)), i14, C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b()), null);
    }

    public C2383g0(C81400d c81400d, TextStyle textStyle, int i14, int i15, boolean z14, int i16, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, List<C81400d.Range<Placeholder>> list) {
        this.text = c81400d;
        this.style = textStyle;
        this.maxLines = i14;
        this.minLines = i15;
        this.softWrap = z14;
        this.overflow = i16;
        this.density = interfaceC42755d;
        this.fontFamilyResolver = bVar;
        this.placeholders = list;
        if (i14 <= 0) {
            throw new IllegalArgumentException("no maxLines");
        }
        if (i15 <= 0) {
            throw new IllegalArgumentException("no minLines");
        }
        if (i15 > i14) {
            throw new IllegalArgumentException("minLines greater than maxLines");
        }
    }

    public /* synthetic */ C2383g0(C81400d c81400d, TextStyle textStyle, int i14, int i15, boolean z14, int i16, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, List list, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, (i17 & 4) != 0 ? Integer.MAX_VALUE : i14, (i17 & 8) != 0 ? 1 : i15, (i17 & 16) != 0 ? true : z14, (i17 & 32) != 0 ? C33529t.INSTANCE.m99603a() : i16, interfaceC42755d, bVar, (i17 & 256) != 0 ? C41063f.m123527n() : list, null);
    }
}
