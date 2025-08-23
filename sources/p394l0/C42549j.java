package p394l0;

import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: PrimaryNavigationTabTokens.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0019\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u001b\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0015\u0010\rR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u001d\u00100\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\rR\u001d\u00103\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\rR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010[\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\b\u0017\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m122960d2 = {"Ll0/j;", "", "<init>", "()V", "Ll0/c;", "b", "Ll0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll0/c;", "ActiveIndicatorColor", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "()F", "ActiveIndicatorHeight", "Landroidx/compose/foundation/shape/d;", "d", "Landroidx/compose/foundation/shape/d;", "getActiveIndicatorShape", "()Landroidx/compose/foundation/shape/d;", "ActiveIndicatorShape", "e", "ContainerColor", PhoneLaunchActivity.TAG, "getContainerElevation-D9Ej5fM", "ContainerElevation", "g", "ContainerHeight", "Ll0/n;", "h", "Ll0/n;", "getContainerShape", "()Ll0/n;", "ContainerShape", "i", "getActiveFocusIconColor", "ActiveFocusIconColor", "j", "getActiveHoverIconColor", "ActiveHoverIconColor", "k", "getActiveIconColor", "ActiveIconColor", "l", "getActivePressedIconColor", "ActivePressedIconColor", "m", "getIconAndLabelTextContainerHeight-D9Ej5fM", "IconAndLabelTextContainerHeight", "n", "getIconSize-D9Ej5fM", "IconSize", "o", "getInactiveFocusIconColor", "InactiveFocusIconColor", "p", "getInactiveHoverIconColor", "InactiveHoverIconColor", "q", "getInactiveIconColor", "InactiveIconColor", "r", "getInactivePressedIconColor", "InactivePressedIconColor", "s", "getActiveFocusLabelTextColor", "ActiveFocusLabelTextColor", "t", "getActiveHoverLabelTextColor", "ActiveHoverLabelTextColor", "u", "ActiveLabelTextColor", Defaults.ABLY_VERSION_PARAM, "getActivePressedLabelTextColor", "ActivePressedLabelTextColor", "w", "getInactiveFocusLabelTextColor", "InactiveFocusLabelTextColor", "x", "getInactiveHoverLabelTextColor", "InactiveHoverLabelTextColor", "y", "getInactiveLabelTextColor", "InactiveLabelTextColor", "z", "getInactivePressedLabelTextColor", "InactivePressedLabelTextColor", "Ll0/w;", "A", "Ll0/w;", "()Ll0/w;", "LabelTextFont", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.j */
/* loaded from: classes.dex */
public final class C42549j {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w LabelTextFont;

    /* renamed from: a */
    @NotNull
    public static final C42549j f169308a = new C42549j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveIndicatorColor;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float ActiveIndicatorHeight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final RoundedCornerShape ActiveIndicatorShape;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ContainerColor;

    /* renamed from: f, reason: from kotlin metadata */
    public static final float ContainerElevation;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float ContainerHeight;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ContainerShape;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveFocusIconColor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveHoverIconColor;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveIconColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActivePressedIconColor;

    /* renamed from: m, reason: from kotlin metadata */
    public static final float IconAndLabelTextContainerHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public static final float IconSize;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveFocusIconColor;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveHoverIconColor;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveIconColor;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactivePressedIconColor;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveFocusLabelTextColor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveHoverLabelTextColor;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveLabelTextColor;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActivePressedLabelTextColor;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveFocusLabelTextColor;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveHoverLabelTextColor;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveLabelTextColor;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactivePressedLabelTextColor;

    static {
        EnumC42542c enumC42542c = EnumC42542c.Primary;
        ActiveIndicatorColor = enumC42542c;
        float f14 = (float) 3.0d;
        ActiveIndicatorHeight = C42759h.m134762p(f14);
        ActiveIndicatorShape = C2329e.m8720d(C42759h.m134762p(f14));
        ContainerColor = EnumC42542c.Surface;
        ContainerElevation = C42544e.f169135a.m133952a();
        ContainerHeight = C42759h.m134762p((float) 48.0d);
        ContainerShape = EnumC42553n.CornerNone;
        ActiveFocusIconColor = enumC42542c;
        ActiveHoverIconColor = enumC42542c;
        ActiveIconColor = enumC42542c;
        ActivePressedIconColor = enumC42542c;
        IconAndLabelTextContainerHeight = C42759h.m134762p((float) 64.0d);
        IconSize = C42759h.m134762p((float) 24.0d);
        EnumC42542c enumC42542c2 = EnumC42542c.OnSurface;
        InactiveFocusIconColor = enumC42542c2;
        InactiveHoverIconColor = enumC42542c2;
        EnumC42542c enumC42542c3 = EnumC42542c.OnSurfaceVariant;
        InactiveIconColor = enumC42542c3;
        InactivePressedIconColor = enumC42542c2;
        ActiveFocusLabelTextColor = enumC42542c;
        ActiveHoverLabelTextColor = enumC42542c;
        ActiveLabelTextColor = enumC42542c;
        ActivePressedLabelTextColor = enumC42542c;
        InactiveFocusLabelTextColor = enumC42542c2;
        InactiveHoverLabelTextColor = enumC42542c2;
        InactiveLabelTextColor = enumC42542c3;
        InactivePressedLabelTextColor = enumC42542c2;
        LabelTextFont = EnumC42562w.TitleSmall;
    }

    @NotNull
    /* renamed from: a */
    public final EnumC42542c m134003a() {
        return ActiveIndicatorColor;
    }

    /* renamed from: b */
    public final float m134004b() {
        return ActiveIndicatorHeight;
    }

    @NotNull
    /* renamed from: c */
    public final EnumC42542c m134005c() {
        return ActiveLabelTextColor;
    }

    @NotNull
    /* renamed from: d */
    public final EnumC42542c m134006d() {
        return ContainerColor;
    }

    /* renamed from: e */
    public final float m134007e() {
        return ContainerHeight;
    }

    @NotNull
    /* renamed from: f */
    public final EnumC42562w m134008f() {
        return LabelTextFont;
    }
}
