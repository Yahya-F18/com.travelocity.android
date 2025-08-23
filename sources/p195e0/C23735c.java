package p195e0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42757f;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81434u;
import p724x1.C81439w0;
import p724x1.TextStyle;

/* compiled from: MinLinesConstrainer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001\u0012B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Le0/c;", "", "Ll2/t;", "layoutDirection", "Lx1/v0;", "inputTextStyle", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "<init>", "(Ll2/t;Lx1/v0;Ll2/d;Lc2/n$b;)V", "Ll2/b;", "inConstraints", "", "minLines", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JI)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/t;", "g", "()Ll2/t;", "b", "Lx1/v0;", PhoneLaunchActivity.TAG, "()Lx1/v0;", "Ll2/d;", "d", "()Ll2/d;", "Lc2/n$b;", "e", "()Lc2/n$b;", "resolvedStyle", "", "F", "lineHeightCache", "oneLineHeightCache", "h", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e0.c */
/* loaded from: classes.dex */
public final class C23735c {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f83148i = 8;

    /* renamed from: j */
    public static C23735c f83149j;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextStyle inputTextStyle;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7402n.b fontFamilyResolver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextStyle resolvedStyle;

    /* renamed from: f, reason: from kotlin metadata */
    public float lineHeightCache;

    /* renamed from: g, reason: from kotlin metadata */
    public float oneLineHeightCache;

    /* compiled from: MinLinesConstrainer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Le0/c$a;", "", "<init>", "()V", "Le0/c;", "minMaxUtil", "Ll2/t;", "layoutDirection", "Lx1/v0;", "paramStyle", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le0/c;Ll2/t;Lx1/v0;Ll2/d;Lc2/n$b;)Le0/c;", "last", "Le0/c;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C23735c m69740a(C23735c minMaxUtil, @NotNull EnumC42771t layoutDirection, @NotNull TextStyle paramStyle, @NotNull InterfaceC42755d density, @NotNull AbstractC7402n.b fontFamilyResolver) {
            if (minMaxUtil != null && layoutDirection == minMaxUtil.getLayoutDirection() && Intrinsics.m123810e(paramStyle, minMaxUtil.getInputTextStyle()) && density.getDensity() == minMaxUtil.getDensity().getDensity() && fontFamilyResolver == minMaxUtil.getFontFamilyResolver()) {
                return minMaxUtil;
            }
            C23735c c23735c = C23735c.f83149j;
            if (c23735c != null && layoutDirection == c23735c.getLayoutDirection() && Intrinsics.m123810e(paramStyle, c23735c.getInputTextStyle()) && density.getDensity() == c23735c.getDensity().getDensity() && fontFamilyResolver == c23735c.getFontFamilyResolver()) {
                return c23735c;
            }
            C23735c c23735c2 = new C23735c(layoutDirection, C81439w0.m257844d(paramStyle, layoutDirection), C42757f.m134755a(density.getDensity(), density.getFontScale()), fontFamilyResolver, null);
            C23735c.f83149j = c23735c2;
            return c23735c2;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C23735c(EnumC42771t enumC42771t, TextStyle textStyle, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC42771t, textStyle, interfaceC42755d, bVar);
    }

    /* renamed from: c */
    public final long m69735c(long inConstraints, int minLines) {
        float height = this.oneLineHeightCache;
        float height2 = this.lineHeightCache;
        if (Float.isNaN(height) || Float.isNaN(height2)) {
            height = C81434u.m257773a(C23736d.f83157a, this.resolvedStyle, C42754c.m134740b(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, (64 & 32) != 0 ? C41063f.m123527n() : null, (64 & 64) != 0 ? C41063f.m123527n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, (64 & 256) != 0 ? false : false).getHeight();
            height2 = C81434u.m257773a(C23736d.f83158b, this.resolvedStyle, C42754c.m134740b(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, (64 & 32) != 0 ? C41063f.m123527n() : null, (64 & 64) != 0 ? C41063f.m123527n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, (64 & 256) != 0 ? false : false).getHeight() - height;
            this.oneLineHeightCache = height;
            this.lineHeightCache = height2;
        }
        return C42754c.m134739a(C42753b.m134729n(inConstraints), C42753b.m134727l(inConstraints), minLines != 1 ? C41123b.m123974l(C41123b.m123969g(Math.round(height + (height2 * (minLines - 1))), 0), C42753b.m134726k(inConstraints)) : C42753b.m134728m(inConstraints), C42753b.m134726k(inConstraints));
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC7402n.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TextStyle getInputTextStyle() {
        return this.inputTextStyle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    public C23735c(EnumC42771t enumC42771t, TextStyle textStyle, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar) {
        this.layoutDirection = enumC42771t;
        this.inputTextStyle = textStyle;
        this.density = interfaceC42755d;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = C81439w0.m257844d(textStyle, enumC42771t);
        this.lineHeightCache = Float.NaN;
        this.oneLineHeightCache = Float.NaN;
    }
}
