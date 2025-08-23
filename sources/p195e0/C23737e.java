package p195e0;

import androidx.compose.foundation.text.C2386h0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p195e0.C23735c;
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

/* compiled from: MultiParagraphLayoutCache.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ^\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b#\u0010\"J*\u0010(\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\"\u0010-\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.J(\u0010/\u001a\u00020\n*\u0004\u0018\u00010'2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u00109R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010:R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00109R$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010=R\u001c\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u0010@R.\u0010H\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b3\u0010F\"\u0004\bD\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010MR\u0016\u0010P\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00109R\u0016\u0010R\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00109R\u0011\u0010T\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b7\u0010SR\u0013\u0010U\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b5\u0010S\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m122960d2 = {"Le0/e;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "<init>", "(Lx1/d;Lx1/v0;Lc2/n$b;IZIILjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/b;", "constraints", "Ll2/t;", "layoutDirection", PhoneLaunchActivity.TAG, "(JLl2/t;)Z", OTUXParamsKeys.OT_UX_WIDTH, "d", "(ILl2/t;)I", "", "n", "(Lx1/d;Lx1/v0;Lc2/n$b;IZIILjava/util/List;)V", "h", "(Ll2/t;)I", "i", "finalConstraints", "Lx1/k;", "multiParagraph", "Lx1/o0;", "m", "(Ll2/t;JLx1/k;)Lx1/o0;", "Lx1/l;", "l", "(Ll2/t;)Lx1/l;", "e", "(JLl2/t;)Lx1/k;", "j", "(Lx1/o0;JLl2/t;)Z", "g", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "b", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc2/n$b;", "I", "Z", "Ljava/util/List;", "Le0/c;", "Le0/c;", "mMinLinesConstrainer", "Le0/a;", "J", "lastDensity", "Ll2/d;", "value", "k", "Ll2/d;", "()Ll2/d;", "(Ll2/d;)V", "density", "Lx1/l;", "paragraphIntrinsics", "Ll2/t;", "intrinsicsLayoutDirection", "Lx1/o0;", "layoutCache", "o", "cachedIntrinsicHeightInputWidth", "p", "cachedIntrinsicHeight", "()Lx1/o0;", "textLayoutResult", "layoutOrNull", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e0.e */
/* loaded from: classes.dex */
public final class C23737e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C81400d text;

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
    public List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: i, reason: from kotlin metadata */
    public C23735c mMinLinesConstrainer;

    /* renamed from: j, reason: from kotlin metadata */
    public long lastDensity;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC42755d density;

    /* renamed from: l, reason: from kotlin metadata */
    public C81416l paragraphIntrinsics;

    /* renamed from: m, reason: from kotlin metadata */
    public EnumC42771t intrinsicsLayoutDirection;

    /* renamed from: n, reason: from kotlin metadata */
    public TextLayoutResult layoutCache;

    /* renamed from: o, reason: from kotlin metadata */
    public int cachedIntrinsicHeightInputWidth;

    /* renamed from: p, reason: from kotlin metadata */
    public int cachedIntrinsicHeight;

    public /* synthetic */ C23737e(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, i14, z14, i15, i16, list);
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: b, reason: from getter */
    public final TextLayoutResult getLayoutCache() {
        return this.layoutCache;
    }

    @NotNull
    /* renamed from: c */
    public final TextLayoutResult m69745c() {
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            return textLayoutResult;
        }
        throw new IllegalStateException("You must call layoutWithConstraints first");
    }

    /* renamed from: d */
    public final int m69746d(int width, @NotNull EnumC42771t layoutDirection) {
        int i14 = this.cachedIntrinsicHeightInputWidth;
        int i15 = this.cachedIntrinsicHeight;
        if (width == i14 && i14 != -1) {
            return i15;
        }
        int iM9011a = C2386h0.m9011a(m69747e(C42754c.m134739a(0, width, 0, Integer.MAX_VALUE), layoutDirection).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iM9011a;
        return iM9011a;
    }

    /* renamed from: e */
    public final C81414k m69747e(long constraints, EnumC42771t layoutDirection) {
        C81416l c81416lM69754l = m69754l(layoutDirection);
        return new C81414k(c81416lM69754l, C23734b.m69730a(constraints, this.softWrap, this.overflow, c81416lM69754l.mo77986d()), C23734b.m69731b(this.softWrap, this.overflow, this.maxLines), C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99604b()), null);
    }

    /* renamed from: f */
    public final boolean m69748f(long constraints, @NotNull EnumC42771t layoutDirection) {
        EnumC42771t enumC42771t;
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
        if (m69752j(this.layoutCache, constraints, enumC42771t)) {
            this.layoutCache = m69755m(enumC42771t, constraints, m69747e(constraints, enumC42771t));
            return true;
        }
        TextLayoutResult textLayoutResult = this.layoutCache;
        Intrinsics.m123812g(textLayoutResult);
        if (C42753b.m134721f(constraints, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        TextLayoutResult textLayoutResult2 = this.layoutCache;
        Intrinsics.m123812g(textLayoutResult2);
        this.layoutCache = m69755m(enumC42771t, constraints, textLayoutResult2.getMultiParagraph());
        return true;
    }

    /* renamed from: g */
    public final void m69749g() {
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
    }

    /* renamed from: h */
    public final int m69750h(@NotNull EnumC42771t layoutDirection) {
        return C2386h0.m9011a(m69754l(layoutDirection).mo77986d());
    }

    /* renamed from: i */
    public final int m69751i(@NotNull EnumC42771t layoutDirection) {
        return C2386h0.m9011a(m69754l(layoutDirection).mo77985b());
    }

    /* renamed from: j */
    public final boolean m69752j(TextLayoutResult textLayoutResult, long j14, EnumC42771t enumC42771t) {
        if (textLayoutResult == null || textLayoutResult.getMultiParagraph().getIntrinsics().mo77984a() || enumC42771t != textLayoutResult.getLayoutInput().getLayoutDirection()) {
            return true;
        }
        if (C42753b.m134721f(j14, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        return C42753b.m134727l(j14) != C42753b.m134727l(textLayoutResult.getLayoutInput().getConstraints()) || ((float) C42753b.m134726k(j14)) < textLayoutResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() || textLayoutResult.getMultiParagraph().getDidExceedMaxLines();
    }

    /* renamed from: k */
    public final void m69753k(InterfaceC42755d interfaceC42755d) {
        InterfaceC42755d interfaceC42755d2 = this.density;
        long jM69724d = interfaceC42755d != null ? C23733a.m69724d(interfaceC42755d) : C23733a.INSTANCE.m69729a();
        if (interfaceC42755d2 == null) {
            this.density = interfaceC42755d;
            this.lastDensity = jM69724d;
        } else if (interfaceC42755d == null || !C23733a.m69725e(this.lastDensity, jM69724d)) {
            this.density = interfaceC42755d;
            this.lastDensity = jM69724d;
            m69749g();
        }
    }

    /* renamed from: l */
    public final C81416l m69754l(EnumC42771t layoutDirection) {
        C81416l c81416l = this.paragraphIntrinsics;
        if (c81416l == null || layoutDirection != this.intrinsicsLayoutDirection || c81416l.mo77984a()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            C81400d c81400d = this.text;
            TextStyle textStyleM257844d = C81439w0.m257844d(this.style, layoutDirection);
            InterfaceC42755d interfaceC42755d = this.density;
            Intrinsics.m123812g(interfaceC42755d);
            AbstractC7402n.b bVar = this.fontFamilyResolver;
            List<C81400d.Range<Placeholder>> listM123527n = this.placeholders;
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            c81416l = new C81416l(c81400d, textStyleM257844d, listM123527n, interfaceC42755d, bVar);
        }
        this.paragraphIntrinsics = c81416l;
        return c81416l;
    }

    /* renamed from: m */
    public final TextLayoutResult m69755m(EnumC42771t layoutDirection, long finalConstraints, C81414k multiParagraph) {
        float fMin = Math.min(multiParagraph.getIntrinsics().mo77986d(), multiParagraph.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        C81400d c81400d = this.text;
        TextStyle textStyle = this.style;
        List<C81400d.Range<Placeholder>> listM123527n = this.placeholders;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        int i14 = this.maxLines;
        boolean z14 = this.softWrap;
        int i15 = this.overflow;
        InterfaceC42755d interfaceC42755d = this.density;
        Intrinsics.m123812g(interfaceC42755d);
        return new TextLayoutResult(new TextLayoutInput(c81400d, textStyle, listM123527n, i14, z14, i15, interfaceC42755d, layoutDirection, this.fontFamilyResolver, finalConstraints, (DefaultConstructorMarker) null), multiParagraph, C42754c.m134744f(finalConstraints, C42770s.m134851a(C2386h0.m9011a(fMin), C2386h0.m9011a(multiParagraph.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))), null);
    }

    /* renamed from: n */
    public final void m69756n(@NotNull C81400d text, @NotNull TextStyle style, @NotNull AbstractC7402n.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines, List<C81400d.Range<Placeholder>> placeholders) {
        this.text = text;
        this.style = style;
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        this.placeholders = placeholders;
        m69749g();
    }

    public C23737e(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16, List<C81400d.Range<Placeholder>> list) {
        this.text = c81400d;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i14;
        this.softWrap = z14;
        this.maxLines = i15;
        this.minLines = i16;
        this.placeholders = list;
        this.lastDensity = C23733a.INSTANCE.m69729a();
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
