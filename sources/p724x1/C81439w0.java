package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p307i2.C33521l;
import p396l2.EnumC42771t;

/* compiled from: TextStyle.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\"\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lx1/v0;", "start", "stop", "", "fraction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/v0;Lx1/v0;F)Lx1/v0;", "style", "Ll2/t;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "d", "(Lx1/v0;Ll2/t;)Lx1/v0;", "layoutDirection", "Li2/l;", "textDirection", "e", "(Ll2/t;I)I", "Lx1/a0;", "platformSpanStyle", "Lx1/z;", "platformParagraphStyle", "Lx1/c0;", "b", "(Lx1/a0;Lx1/z;)Lx1/c0;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.w0 */
/* loaded from: classes.dex */
public final class C81439w0 {

    /* compiled from: TextStyle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.w0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f336565a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f336565a = iArr;
        }
    }

    /* renamed from: b */
    public static final PlatformTextStyle m257842b(C81395a0 c81395a0, PlatformParagraphStyle platformParagraphStyle) {
        if (c81395a0 == null && platformParagraphStyle == null) {
            return null;
        }
        return C81398c.m257418a(c81395a0, platformParagraphStyle);
    }

    @NotNull
    /* renamed from: c */
    public static final TextStyle m257843c(@NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, float f14) {
        return new TextStyle(C81405f0.m257583c(textStyle.getSpanStyle(), textStyle2.getSpanStyle(), f14), C81438w.m257837b(textStyle.getParagraphStyle(), textStyle2.getParagraphStyle(), f14));
    }

    @NotNull
    /* renamed from: d */
    public static final TextStyle m257844d(@NotNull TextStyle textStyle, @NotNull EnumC42771t enumC42771t) {
        return new TextStyle(C81405f0.m257588h(textStyle.m257833y()), C81438w.m257840e(textStyle.m257830v(), enumC42771t), textStyle.getPlatformStyle());
    }

    /* renamed from: e */
    public static final int m257845e(@NotNull EnumC42771t enumC42771t, int i14) {
        C33521l.Companion companion = C33521l.INSTANCE;
        if (C33521l.m99551j(i14, companion.m99555a())) {
            int i15 = a.f336565a[enumC42771t.ordinal()];
            if (i15 == 1) {
                return companion.m99556b();
            }
            if (i15 == 2) {
                return companion.m99557c();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!C33521l.m99551j(i14, companion.m99560f())) {
            return i14;
        }
        int i16 = a.f336565a[enumC42771t.ordinal()];
        if (i16 == 1) {
            return companion.m99558d();
        }
        if (i16 == 2) {
            return companion.m99559e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
