package p195e0;

import androidx.compose.foundation.text.C2386h0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p195e0.C23735c;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81414k;
import p724x1.C81416l;
import p724x1.C81432t;
import p724x1.C81434u;
import p724x1.C81439w0;
import p724x1.InterfaceC81424p;
import p724x1.InterfaceC81430s;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: ParagraphLayoutCache.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019JH\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'J\"\u0010)\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\"\u0010+\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0016J\u000f\u0010,\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00105R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00105R\u001c\u0010:\u001a\u0002088\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u00109R.\u0010A\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010=\u001a\u0004\b.\u0010>\"\u0004\b?\u0010@R$\u0010F\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010B\u001a\u0004\b6\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u00107\u001a\u0004\b0\u0010G\"\u0004\bH\u0010IR(\u0010O\u001a\u00020K8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b+\u00109\u001a\u0004\b2\u0010L\"\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010UR\u001c\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u00109R\u0016\u0010Y\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00105R\u0016\u0010[\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00105R\u0014\u0010]\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006^"}, m122960d2 = {"Le0/f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "<init>", "(Ljava/lang/String;Lx1/v0;Lc2/n$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/b;", "constraints", "Ll2/t;", "layoutDirection", "h", "(JLl2/t;)Z", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, "(ILl2/t;)I", "", "p", "(Ljava/lang/String;Lx1/v0;Lc2/n$b;IZII)V", "Lx1/o0;", "o", "(Lx1/v0;)Lx1/o0;", "k", "(Ll2/t;)I", "j", "toString", "()Ljava/lang/String;", "Lx1/s;", "n", "(Ll2/t;)Lx1/s;", "Lx1/p;", "g", "(JLl2/t;)Lx1/p;", "l", "i", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc2/n$b;", "d", "I", "e", "Z", "Le0/a;", "J", "lastDensity", "Ll2/d;", "value", "Ll2/d;", "()Ll2/d;", "m", "(Ll2/d;)V", "density", "Lx1/p;", "()Lx1/p;", "setParagraph$foundation_release", "(Lx1/p;)V", "paragraph", "()Z", "setDidOverflow$foundation_release", "(Z)V", "didOverflow", "Ll2/r;", "()J", "setLayoutSize-ozmzZPI$foundation_release", "(J)V", "layoutSize", "Le0/c;", "Le0/c;", "mMinLinesConstrainer", "Lx1/s;", "paragraphIntrinsics", "Ll2/t;", "intrinsicsLayoutDirection", "prevConstraints", "q", "cachedIntrinsicHeightInputWidth", "r", "cachedIntrinsicHeight", "()Lkotlin/Unit;", "observeFontChanges", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e0.f */
/* loaded from: classes.dex */
public final class C23738f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String text;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public TextStyle style;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AbstractC7402n.b fontFamilyResolver;

    /* renamed from: d, reason: from kotlin metadata */
    public int overflow;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean softWrap;

    /* renamed from: f, reason: from kotlin metadata */
    public int maxLines;

    /* renamed from: g, reason: from kotlin metadata */
    public int minLines;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastDensity;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC42755d density;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC81424p paragraph;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean didOverflow;

    /* renamed from: l, reason: from kotlin metadata */
    public long layoutSize;

    /* renamed from: m, reason: from kotlin metadata */
    public C23735c mMinLinesConstrainer;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC81430s paragraphIntrinsics;

    /* renamed from: o, reason: from kotlin metadata */
    public EnumC42771t intrinsicsLayoutDirection;

    /* renamed from: p, reason: from kotlin metadata */
    public long prevConstraints;

    /* renamed from: q, reason: from kotlin metadata */
    public int cachedIntrinsicHeightInputWidth;

    /* renamed from: r, reason: from kotlin metadata */
    public int cachedIntrinsicHeight;

    public /* synthetic */ C23738f(String str, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i14, z14, i15, i16);
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDidOverflow() {
        return this.didOverflow;
    }

    /* renamed from: c, reason: from getter */
    public final long getLayoutSize() {
        return this.layoutSize;
    }

    @NotNull
    /* renamed from: d */
    public final Unit m69760d() {
        InterfaceC81430s interfaceC81430s = this.paragraphIntrinsics;
        if (interfaceC81430s != null) {
            interfaceC81430s.mo77984a();
        }
        return Unit.f159932a;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC81424p getParagraph() {
        return this.paragraph;
    }

    /* renamed from: f */
    public final int m69762f(int width, @NotNull EnumC42771t layoutDirection) {
        int i14 = this.cachedIntrinsicHeightInputWidth;
        int i15 = this.cachedIntrinsicHeight;
        if (width == i14 && i14 != -1) {
            return i15;
        }
        int iM9011a = C2386h0.m9011a(m69763g(C42754c.m134739a(0, width, 0, Integer.MAX_VALUE), layoutDirection).getHeight());
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iM9011a;
        return iM9011a;
    }

    /* renamed from: g */
    public final InterfaceC81424p m69763g(long constraints, EnumC42771t layoutDirection) {
        InterfaceC81430s interfaceC81430sM69770n = m69770n(layoutDirection);
        return C81434u.m257775c(interfaceC81430sM69770n, C23734b.m69730a(constraints, this.softWrap, this.overflow, interfaceC81430sM69770n.mo77986d()), C23734b.m69731b(this.softWrap, this.overflow, this.maxLines), C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b()));
    }

    /* renamed from: h */
    public final boolean m69764h(long constraints, @NotNull EnumC42771t layoutDirection) {
        EnumC42771t enumC42771t;
        boolean z14 = true;
        if (this.minLines > 1) {
            C23735c.Companion companion = C23735c.INSTANCE;
            C23735c c23735c = this.mMinLinesConstrainer;
            TextStyle textStyle = this.style;
            InterfaceC42755d interfaceC42755d = this.density;
            Intrinsics.m123812g(interfaceC42755d);
            enumC42771t = layoutDirection;
            C23735c c23735cM69740a = companion.m69740a(c23735c, enumC42771t, textStyle, interfaceC42755d, this.fontFamilyResolver);
            this.mMinLinesConstrainer = c23735cM69740a;
            constraints = c23735cM69740a.m69735c(constraints, this.minLines);
        } else {
            enumC42771t = layoutDirection;
        }
        boolean z15 = false;
        if (m69768l(constraints, enumC42771t)) {
            InterfaceC81424p interfaceC81424pM69763g = m69763g(constraints, enumC42771t);
            this.prevConstraints = constraints;
            this.layoutSize = C42754c.m134744f(constraints, C42770s.m134851a(C2386h0.m9011a(interfaceC81424pM69763g.getWidth()), C2386h0.m9011a(interfaceC81424pM69763g.getHeight())));
            if (!C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99605c()) && (C42769r.m134846g(r9) < interfaceC81424pM69763g.getWidth() || C42769r.m134845f(r9) < interfaceC81424pM69763g.getHeight())) {
                z15 = true;
            }
            this.didOverflow = z15;
            this.paragraph = interfaceC81424pM69763g;
            return true;
        }
        if (!C42753b.m134721f(constraints, this.prevConstraints)) {
            InterfaceC81424p interfaceC81424p = this.paragraph;
            Intrinsics.m123812g(interfaceC81424p);
            this.layoutSize = C42754c.m134744f(constraints, C42770s.m134851a(C2386h0.m9011a(Math.min(interfaceC81424p.mo257375d(), interfaceC81424p.getWidth())), C2386h0.m9011a(interfaceC81424p.getHeight())));
            if (C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99605c()) || (C42769r.m134846g(r2) >= interfaceC81424p.getWidth() && C42769r.m134845f(r2) >= interfaceC81424p.getHeight())) {
                z14 = false;
            }
            this.didOverflow = z14;
            this.prevConstraints = constraints;
        }
        return false;
    }

    /* renamed from: i */
    public final void m69765i() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = C42753b.INSTANCE.m134736c(0, 0);
        this.layoutSize = C42770s.m134851a(0, 0);
        this.didOverflow = false;
    }

    /* renamed from: j */
    public final int m69766j(@NotNull EnumC42771t layoutDirection) {
        return C2386h0.m9011a(m69770n(layoutDirection).mo77986d());
    }

    /* renamed from: k */
    public final int m69767k(@NotNull EnumC42771t layoutDirection) {
        return C2386h0.m9011a(m69770n(layoutDirection).mo77985b());
    }

    /* renamed from: l */
    public final boolean m69768l(long constraints, EnumC42771t layoutDirection) {
        InterfaceC81430s interfaceC81430s;
        InterfaceC81424p interfaceC81424p = this.paragraph;
        if (interfaceC81424p == null || (interfaceC81430s = this.paragraphIntrinsics) == null || interfaceC81430s.mo77984a() || layoutDirection != this.intrinsicsLayoutDirection) {
            return true;
        }
        if (C42753b.m134721f(constraints, this.prevConstraints)) {
            return false;
        }
        return C42753b.m134727l(constraints) != C42753b.m134727l(this.prevConstraints) || ((float) C42753b.m134726k(constraints)) < interfaceC81424p.getHeight() || interfaceC81424p.mo257392w();
    }

    /* renamed from: m */
    public final void m69769m(InterfaceC42755d interfaceC42755d) {
        InterfaceC42755d interfaceC42755d2 = this.density;
        long jM69724d = interfaceC42755d != null ? C23733a.m69724d(interfaceC42755d) : C23733a.INSTANCE.m69729a();
        if (interfaceC42755d2 == null) {
            this.density = interfaceC42755d;
            this.lastDensity = jM69724d;
        } else if (interfaceC42755d == null || !C23733a.m69725e(this.lastDensity, jM69724d)) {
            this.density = interfaceC42755d;
            this.lastDensity = jM69724d;
            m69765i();
        }
    }

    /* renamed from: n */
    public final InterfaceC81430s m69770n(EnumC42771t layoutDirection) {
        InterfaceC81430s interfaceC81430sM257753b = this.paragraphIntrinsics;
        if (interfaceC81430sM257753b == null || layoutDirection != this.intrinsicsLayoutDirection || interfaceC81430sM257753b.mo77984a()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleM257844d = C81439w0.m257844d(this.style, layoutDirection);
            InterfaceC42755d interfaceC42755d = this.density;
            Intrinsics.m123812g(interfaceC42755d);
            interfaceC81430sM257753b = C81432t.m257753b(str, textStyleM257844d, null, null, interfaceC42755d, this.fontFamilyResolver, 12, null);
        }
        this.paragraphIntrinsics = interfaceC81430sM257753b;
        return interfaceC81430sM257753b;
    }

    /* renamed from: o */
    public final TextLayoutResult m69771o(@NotNull TextStyle style) {
        InterfaceC42755d interfaceC42755d;
        EnumC42771t enumC42771t = this.intrinsicsLayoutDirection;
        if (enumC42771t == null || (interfaceC42755d = this.density) == null) {
            return null;
        }
        C81400d c81400d = new C81400d(this.text, null, null, 6, null);
        if (this.paragraph == null || this.paragraphIntrinsics == null) {
            return null;
        }
        long jM134719d = C42753b.m134719d(this.prevConstraints, 0, 0, 0, 0, 10, null);
        return new TextLayoutResult(new TextLayoutInput(c81400d, style, C41063f.m123527n(), this.maxLines, this.softWrap, this.overflow, interfaceC42755d, enumC42771t, this.fontFamilyResolver, jM134719d, (DefaultConstructorMarker) null), new C81414k(new C81416l(c81400d, style, C41063f.m123527n(), interfaceC42755d, this.fontFamilyResolver), jM134719d, this.maxLines, C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b()), null), this.layoutSize, null);
    }

    /* renamed from: p */
    public final void m69772p(@NotNull String text, @NotNull TextStyle style, @NotNull AbstractC7402n.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines) {
        this.text = text;
        this.style = style;
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        m69765i();
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ParagraphLayoutCache(paragraph=");
        sb4.append(this.paragraph != null ? "<paragraph>" : "null");
        sb4.append(", lastDensity=");
        sb4.append((Object) C23733a.m69728h(this.lastDensity));
        sb4.append(')');
        return sb4.toString();
    }

    public C23738f(String str, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i14;
        this.softWrap = z14;
        this.maxLines = i15;
        this.minLines = i16;
        this.lastDensity = C23733a.INSTANCE.m69729a();
        this.layoutSize = C42770s.m134851a(0, 0);
        this.prevConstraints = C42753b.INSTANCE.m134736c(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
