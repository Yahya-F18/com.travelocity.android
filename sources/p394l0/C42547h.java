package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: NavigationRailTokens.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0019\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001d\u0010\u001e\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010&\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b\u0005\u0010\u001dR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\bR\u001d\u00105\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010\u001b\u001a\u0004\b4\u0010\u001dR\u0017\u00108\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b6\u0010!\u001a\u0004\b7\u0010#R\u001d\u0010:\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b\n\u0010\u001dR\u001d\u0010<\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u0010\u001b\u001a\u0004\b\r\u0010\u001dR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010Z\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u001d\u0010f\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bd\u0010\u001b\u001a\u0004\be\u0010\u001dR\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\bg\u0010\bR\u001d\u0010j\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bi\u0010\u001b\u001a\u0004\b\u0010\u0010\u001dR\u0017\u0010m\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bk\u0010!\u001a\u0004\bl\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006n"}, m122960d2 = {"Ll0/h;", "", "<init>", "()V", "Ll0/c;", "b", "Ll0/c;", "getActiveFocusIconColor", "()Ll0/c;", "ActiveFocusIconColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getActiveFocusLabelTextColor", "ActiveFocusLabelTextColor", "d", "getActiveHoverIconColor", "ActiveHoverIconColor", "e", "getActiveHoverLabelTextColor", "ActiveHoverLabelTextColor", PhoneLaunchActivity.TAG, "getActiveIconColor", "ActiveIconColor", "g", "getActiveIndicatorColor", "ActiveIndicatorColor", "Ll2/h;", "h", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "ActiveIndicatorHeight", "Ll0/n;", "i", "Ll0/n;", "getActiveIndicatorShape", "()Ll0/n;", "ActiveIndicatorShape", "j", "ActiveIndicatorWidth", "k", "getActiveLabelTextColor", "ActiveLabelTextColor", "l", "getActivePressedIconColor", "ActivePressedIconColor", "m", "getActivePressedLabelTextColor", "ActivePressedLabelTextColor", "n", "getContainerColor", "ContainerColor", "o", "getContainerElevation-D9Ej5fM", "ContainerElevation", "p", "getContainerShape", "ContainerShape", "q", "ContainerWidth", "r", "IconSize", "s", "getInactiveFocusIconColor", "InactiveFocusIconColor", "t", "getInactiveFocusLabelTextColor", "InactiveFocusLabelTextColor", "u", "getInactiveHoverIconColor", "InactiveHoverIconColor", Defaults.ABLY_VERSION_PARAM, "getInactiveHoverLabelTextColor", "InactiveHoverLabelTextColor", "w", "getInactiveIconColor", "InactiveIconColor", "x", "getInactiveLabelTextColor", "InactiveLabelTextColor", "y", "getInactivePressedIconColor", "InactivePressedIconColor", "z", "getInactivePressedLabelTextColor", "InactivePressedLabelTextColor", "Ll0/w;", "A", "Ll0/w;", "getLabelTextFont", "()Ll0/w;", "LabelTextFont", "B", "getMenuFocusIconColor", "MenuFocusIconColor", "C", "getMenuHoverIconColor", "MenuHoverIconColor", "D", "getMenuIconColor", "MenuIconColor", "E", "getMenuIconSize-D9Ej5fM", "MenuIconSize", "getMenuPressedIconColor", "MenuPressedIconColor", "G", "NoLabelActiveIndicatorHeight", "H", "getNoLabelActiveIndicatorShape", "NoLabelActiveIndicatorShape", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.h */
/* loaded from: classes.dex */
public final class C42547h {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w LabelTextFont;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c MenuFocusIconColor;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c MenuHoverIconColor;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c MenuIconColor;

    /* renamed from: E, reason: from kotlin metadata */
    public static final float MenuIconSize;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c MenuPressedIconColor;

    /* renamed from: G, reason: from kotlin metadata */
    public static final float NoLabelActiveIndicatorHeight;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n NoLabelActiveIndicatorShape;

    /* renamed from: a */
    @NotNull
    public static final C42547h f169189a = new C42547h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveFocusIconColor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveFocusLabelTextColor;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveHoverIconColor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveHoverLabelTextColor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveIconColor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveIndicatorColor;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float ActiveIndicatorHeight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ActiveIndicatorShape;

    /* renamed from: j, reason: from kotlin metadata */
    public static final float ActiveIndicatorWidth;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveLabelTextColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActivePressedIconColor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActivePressedLabelTextColor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ContainerColor;

    /* renamed from: o, reason: from kotlin metadata */
    public static final float ContainerElevation;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ContainerShape;

    /* renamed from: q, reason: from kotlin metadata */
    public static final float ContainerWidth;

    /* renamed from: r, reason: from kotlin metadata */
    public static final float IconSize;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveFocusIconColor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveFocusLabelTextColor;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveHoverIconColor;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveHoverLabelTextColor;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveIconColor;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveLabelTextColor;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactivePressedIconColor;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactivePressedLabelTextColor;

    static {
        EnumC42542c enumC42542c = EnumC42542c.OnSecondaryContainer;
        ActiveFocusIconColor = enumC42542c;
        EnumC42542c enumC42542c2 = EnumC42542c.OnSurface;
        ActiveFocusLabelTextColor = enumC42542c2;
        ActiveHoverIconColor = enumC42542c;
        ActiveHoverLabelTextColor = enumC42542c2;
        ActiveIconColor = enumC42542c;
        ActiveIndicatorColor = EnumC42542c.SecondaryContainer;
        ActiveIndicatorHeight = C42759h.m134762p((float) 32.0d);
        EnumC42553n enumC42553n = EnumC42553n.CornerFull;
        ActiveIndicatorShape = enumC42553n;
        float f14 = (float) 56.0d;
        ActiveIndicatorWidth = C42759h.m134762p(f14);
        ActiveLabelTextColor = enumC42542c2;
        ActivePressedIconColor = enumC42542c;
        ActivePressedLabelTextColor = enumC42542c2;
        ContainerColor = EnumC42542c.Surface;
        ContainerElevation = C42544e.f169135a.m133952a();
        ContainerShape = EnumC42553n.CornerNone;
        ContainerWidth = C42759h.m134762p((float) 80.0d);
        float f15 = (float) 24.0d;
        IconSize = C42759h.m134762p(f15);
        InactiveFocusIconColor = enumC42542c2;
        InactiveFocusLabelTextColor = enumC42542c2;
        InactiveHoverIconColor = enumC42542c2;
        InactiveHoverLabelTextColor = enumC42542c2;
        EnumC42542c enumC42542c3 = EnumC42542c.OnSurfaceVariant;
        InactiveIconColor = enumC42542c3;
        InactiveLabelTextColor = enumC42542c3;
        InactivePressedIconColor = enumC42542c2;
        InactivePressedLabelTextColor = enumC42542c2;
        LabelTextFont = EnumC42562w.LabelMedium;
        MenuFocusIconColor = enumC42542c2;
        MenuHoverIconColor = enumC42542c2;
        MenuIconColor = enumC42542c3;
        MenuIconSize = C42759h.m134762p(f15);
        MenuPressedIconColor = enumC42542c2;
        NoLabelActiveIndicatorHeight = C42759h.m134762p(f14);
        NoLabelActiveIndicatorShape = enumC42553n;
    }

    /* renamed from: a */
    public final float m133961a() {
        return ActiveIndicatorHeight;
    }

    /* renamed from: b */
    public final float m133962b() {
        return ActiveIndicatorWidth;
    }

    /* renamed from: c */
    public final float m133963c() {
        return ContainerWidth;
    }

    /* renamed from: d */
    public final float m133964d() {
        return IconSize;
    }

    /* renamed from: e */
    public final float m133965e() {
        return NoLabelActiveIndicatorHeight;
    }
}
