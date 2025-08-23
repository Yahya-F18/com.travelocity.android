package p759y;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42774w;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: ContextMenuUi.android.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0010\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0013\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\fR\u001d\u0010\u0016\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0018\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001d\u0010!\u001a\u00020\u001d8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u001d\u0010$\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\"\u0010\fR\u001d\u0010&\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u0014\u0010\fR\u001d\u0010,\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00105\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u001d\u00108\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Ly/h;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Lx1/v0;", "j", "(J)Lx1/v0;", "Ll2/h;", "b", "F", "()F", "ContainerWidthMin", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ContainerWidthMax", "d", "g", "ListItemHeight", "e", "h", "MenuContainerElevation", PhoneLaunchActivity.TAG, "CornerRadius", "Landroidx/compose/ui/c$c;", "Landroidx/compose/ui/c$c;", "()Landroidx/compose/ui/c$c;", "LabelVerticalTextAlignment", "Li2/j;", "I", "getLabelHorizontalTextAlignment-e0LSkKk", "()I", "LabelHorizontalTextAlignment", "i", "HorizontalPadding", "VerticalPadding", "k", "IconSize", "Ll2/v;", "l", "J", "getFontSize-XSAIIZE", "()J", "FontSize", "Lc2/d0;", "m", "Lc2/d0;", "getFontWeight", "()Lc2/d0;", "FontWeight", "n", "getLineHeight-XSAIIZE", "LineHeight", "o", "getLetterSpacing-XSAIIZE", "LetterSpacing", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y.h */
/* loaded from: classes.dex */
public final class C84430h {

    /* renamed from: a */
    @NotNull
    public static final C84430h f347920a = new C84430h();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float ContainerWidthMin = C42759h.m134762p(112);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float ContainerWidthMax = C42759h.m134762p(280);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float ListItemHeight = C42759h.m134762p(48);

    /* renamed from: e, reason: from kotlin metadata */
    public static final float MenuContainerElevation = C42759h.m134762p(3);

    /* renamed from: f, reason: from kotlin metadata */
    public static final float CornerRadius = C42759h.m134762p(4);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c.c LabelVerticalTextAlignment = InterfaceC3070c.INSTANCE.m12806i();

    /* renamed from: h, reason: from kotlin metadata */
    public static final int LabelHorizontalTextAlignment = C33519j.INSTANCE.m99530f();

    /* renamed from: i, reason: from kotlin metadata */
    public static final float HorizontalPadding = C42759h.m134762p(12);

    /* renamed from: j, reason: from kotlin metadata */
    public static final float VerticalPadding = C42759h.m134762p(8);

    /* renamed from: k, reason: from kotlin metadata */
    public static final float IconSize = C42759h.m134762p(24);

    /* renamed from: l, reason: from kotlin metadata */
    public static final long FontSize = C42774w.m134876f(14);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight FontWeight = FontWeight.INSTANCE.m31077c();

    /* renamed from: n, reason: from kotlin metadata */
    public static final long LineHeight = C42774w.m134876f(20);

    /* renamed from: o, reason: from kotlin metadata */
    public static final long LetterSpacing = C42774w.m134875e(0.1f);

    /* renamed from: a */
    public final float m265651a() {
        return ContainerWidthMax;
    }

    /* renamed from: b */
    public final float m265652b() {
        return ContainerWidthMin;
    }

    /* renamed from: c */
    public final float m265653c() {
        return CornerRadius;
    }

    /* renamed from: d */
    public final float m265654d() {
        return HorizontalPadding;
    }

    /* renamed from: e */
    public final float m265655e() {
        return IconSize;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC3070c.c m265656f() {
        return LabelVerticalTextAlignment;
    }

    /* renamed from: g */
    public final float m265657g() {
        return ListItemHeight;
    }

    /* renamed from: h */
    public final float m265658h() {
        return MenuContainerElevation;
    }

    /* renamed from: i */
    public final float m265659i() {
        return VerticalPadding;
    }

    @NotNull
    /* renamed from: j */
    public final TextStyle m265660j(long color) {
        int i14 = LabelHorizontalTextAlignment;
        return new TextStyle(color, FontSize, FontWeight, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, LetterSpacing, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, i14, 0, LineHeight, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16613240, (DefaultConstructorMarker) null);
    }
}
