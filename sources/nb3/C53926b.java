package nb3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: Semantics.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b+\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR5\u0010\u0011\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0006\u0010\u0010R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR5\u0010\u0018\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0010R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\tR5\u0010\"\u001a\u00020\u0019*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00198F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010\tR5\u0010(\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b&\u0010\u0007\u001a\u0004\b'\u0010\u000f\"\u0004\b\u001d\u0010\u0010R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\tR5\u0010.\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b,\u0010\u0007\u001a\u0004\b-\u0010\u000f\"\u0004\b\u001a\u0010\u0010R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u0010\tR5\u00104\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b2\u0010\u0007\u001a\u0004\b3\u0010\u000f\"\u0004\b\r\u0010\u0010R(\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u0010\t\"\u0004\b7\u00108R5\u0010<\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b:\u0010\u0007\u001a\u0004\b;\u0010\u000f\"\u0004\b\u0015\u0010\u0010R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0007\u001a\u0004\b>\u0010\t\"\u0004\b?\u00108R5\u0010C\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bA\u0010\u0007\u001a\u0004\bB\u0010\u000f\"\u0004\b\u0012\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006D"}, m122960d2 = {"Lnb3/b;", "", "<init>", "()V", "Lv1/v;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getBackgroundColorKey", "()Lv1/v;", "backgroundColorKey", "Lv1/w;", "<set-?>", "d", "getBackgroundColor-vNxB06k", "(Lv1/w;)J", "(Lv1/w;J)V", "backgroundColor", "e", "getBackgroundBorderColorKey", "backgroundBorderColorKey", PhoneLaunchActivity.TAG, "getBackgroundBorderColor-vNxB06k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "backgroundBorderColor", "Ll2/h;", "g", "getBackgroundBorderWidthKey", "backgroundBorderWidthKey", "h", "getBackgroundBorderWidth-u2uoSUM", "(Lv1/w;)F", "b", "(Lv1/w;F)V", "backgroundBorderWidth", "i", "getPinTailBorderColorKey", "pinTailBorderColorKey", "j", "getPinTailBorderColor-vNxB06k", "pinTailBorderColor", "k", "getPinTailBackgroundColorKey", "pinTailBackgroundColorKey", "l", "getPinTailBackgroundColor-vNxB06k", "pinTailBackgroundColor", "m", "getPinIconColorKey", "pinIconColorKey", "n", "getPinIconColor-vNxB06k", "pinIconColor", "o", "getPinObfuscatedBorderColorKey", "setPinObfuscatedBorderColorKey", "(Lv1/v;)V", "pinObfuscatedBorderColorKey", "p", "getPinObfuscatedBorderColor-vNxB06k", "pinObfuscatedBorderColor", "q", "getPinObfuscatedBackgroundColorKey", "setPinObfuscatedBackgroundColorKey", "pinObfuscatedBackgroundColorKey", "r", "getPinObfuscatedBackgroundColor-vNxB06k", "pinObfuscatedBackgroundColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nb3.b */
/* loaded from: classes7.dex */
public final class C53926b {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> backgroundColorKey;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v backgroundColor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> backgroundBorderColorKey;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v backgroundBorderColor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C42759h> backgroundBorderWidthKey;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final C77037v backgroundBorderWidth;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> pinTailBorderColorKey;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final C77037v pinTailBorderColor;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> pinTailBackgroundColorKey;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final C77037v pinTailBackgroundColor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> pinIconColorKey;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final C77037v pinIconColor;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static C77037v<Color> pinObfuscatedBorderColorKey;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final C77037v pinObfuscatedBorderColor;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static C77037v<Color> pinObfuscatedBackgroundColorKey;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final C77037v pinObfuscatedBackgroundColor;

    /* renamed from: s */
    public static final int f216203s;

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f216186b = {Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "backgroundColor", "getBackgroundColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "backgroundBorderColor", "getBackgroundBorderColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "backgroundBorderWidth", "getBackgroundBorderWidth-u2uoSUM(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "pinTailBorderColor", "getPinTailBorderColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "pinTailBackgroundColor", "getPinTailBackgroundColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "pinIconColor", "getPinIconColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "pinObfuscatedBorderColor", "getPinObfuscatedBorderColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53926b.class, "pinObfuscatedBackgroundColor", "getPinObfuscatedBackgroundColor-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0))};

    /* renamed from: a */
    @NotNull
    public static final C53926b f216185a = new C53926b();

    static {
        C77037v<Color> c77037v = new C77037v<>("color", null, 2, null);
        backgroundColorKey = c77037v;
        backgroundColor = c77037v;
        C77037v<Color> c77037v2 = new C77037v<>("color", null, 2, null);
        backgroundBorderColorKey = c77037v2;
        backgroundBorderColor = c77037v2;
        C77037v<C42759h> c77037v3 = new C77037v<>(OTUXParamsKeys.OT_UX_WIDTH, null, 2, null);
        backgroundBorderWidthKey = c77037v3;
        backgroundBorderWidth = c77037v3;
        C77037v<Color> c77037v4 = new C77037v<>("colorFilter", null, 2, null);
        pinTailBorderColorKey = c77037v4;
        pinTailBorderColor = c77037v4;
        C77037v<Color> c77037v5 = new C77037v<>("colorFilter", null, 2, null);
        pinTailBackgroundColorKey = c77037v5;
        pinTailBackgroundColor = c77037v5;
        C77037v<Color> c77037v6 = new C77037v<>("colorFilter", null, 2, null);
        pinIconColorKey = c77037v6;
        pinIconColor = c77037v6;
        C77037v<Color> c77037v7 = new C77037v<>("color", null, 2, null);
        pinObfuscatedBorderColorKey = c77037v7;
        pinObfuscatedBorderColor = c77037v7;
        C77037v<Color> c77037v8 = new C77037v<>("color", null, 2, null);
        pinObfuscatedBackgroundColorKey = c77037v8;
        pinObfuscatedBackgroundColor = c77037v8;
        f216203s = 8;
    }

    /* renamed from: a */
    public final void m168938a(@NotNull InterfaceC77038w backgroundBorderColor2, long j14) {
        Intrinsics.checkNotNullParameter(backgroundBorderColor2, "$this$backgroundBorderColor");
        backgroundBorderColor.m241682d(backgroundBorderColor2, f216186b[1], Color.m13116j(j14));
    }

    /* renamed from: b */
    public final void m168939b(@NotNull InterfaceC77038w backgroundBorderWidth2, float f14) {
        Intrinsics.checkNotNullParameter(backgroundBorderWidth2, "$this$backgroundBorderWidth");
        backgroundBorderWidth.m241682d(backgroundBorderWidth2, f216186b[2], C42759h.m134760k(f14));
    }

    /* renamed from: c */
    public final void m168940c(@NotNull InterfaceC77038w backgroundColor2, long j14) {
        Intrinsics.checkNotNullParameter(backgroundColor2, "$this$backgroundColor");
        backgroundColor.m241682d(backgroundColor2, f216186b[0], Color.m13116j(j14));
    }

    /* renamed from: d */
    public final void m168941d(@NotNull InterfaceC77038w pinIconColor2, long j14) {
        Intrinsics.checkNotNullParameter(pinIconColor2, "$this$pinIconColor");
        pinIconColor.m241682d(pinIconColor2, f216186b[5], Color.m13116j(j14));
    }

    /* renamed from: e */
    public final void m168942e(@NotNull InterfaceC77038w pinObfuscatedBackgroundColor2, long j14) {
        Intrinsics.checkNotNullParameter(pinObfuscatedBackgroundColor2, "$this$pinObfuscatedBackgroundColor");
        pinObfuscatedBackgroundColor.m241682d(pinObfuscatedBackgroundColor2, f216186b[7], Color.m13116j(j14));
    }

    /* renamed from: f */
    public final void m168943f(@NotNull InterfaceC77038w pinObfuscatedBorderColor2, long j14) {
        Intrinsics.checkNotNullParameter(pinObfuscatedBorderColor2, "$this$pinObfuscatedBorderColor");
        pinObfuscatedBorderColor.m241682d(pinObfuscatedBorderColor2, f216186b[6], Color.m13116j(j14));
    }

    /* renamed from: g */
    public final void m168944g(@NotNull InterfaceC77038w pinTailBackgroundColor2, long j14) {
        Intrinsics.checkNotNullParameter(pinTailBackgroundColor2, "$this$pinTailBackgroundColor");
        pinTailBackgroundColor.m241682d(pinTailBackgroundColor2, f216186b[4], Color.m13116j(j14));
    }

    /* renamed from: h */
    public final void m168945h(@NotNull InterfaceC77038w pinTailBorderColor2, long j14) {
        Intrinsics.checkNotNullParameter(pinTailBorderColor2, "$this$pinTailBorderColor");
        pinTailBorderColor.m241682d(pinTailBorderColor2, f216186b[3], Color.m13116j(j14));
    }
}
