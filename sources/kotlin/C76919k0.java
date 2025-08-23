package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EasingFunctions.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\bh\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0004\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\u0004\"\u0017\u0010#\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0004\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\u0004\"\u0017\u0010(\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b'\u0010\u0004\"\u0017\u0010+\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b)\u0010\u0002\u001a\u0004\b*\u0010\u0004\"\u0017\u0010.\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b,\u0010\u0002\u001a\u0004\b-\u0010\u0004\"\u0017\u00101\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0002\u001a\u0004\b0\u0010\u0004\"\u0017\u00104\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b2\u0010\u0002\u001a\u0004\b3\u0010\u0004\"\u0017\u00107\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b5\u0010\u0002\u001a\u0004\b6\u0010\u0004\"\u0017\u0010:\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010\u0004\"\u0017\u0010=\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b;\u0010\u0002\u001a\u0004\b<\u0010\u0004\"\u0017\u0010@\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b?\u0010\u0004\"\u0017\u0010C\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bA\u0010\u0002\u001a\u0004\bB\u0010\u0004\"\u0017\u0010F\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010\u0004\"\u0017\u0010I\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bG\u0010\u0002\u001a\u0004\bH\u0010\u0004\"\u0017\u0010L\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bJ\u0010\u0002\u001a\u0004\bK\u0010\u0004\"\u0017\u0010O\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bM\u0010\u0002\u001a\u0004\bN\u0010\u0004\"\u0017\u0010R\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bP\u0010\u0002\u001a\u0004\bQ\u0010\u0004\"\u0017\u0010U\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bS\u0010\u0002\u001a\u0004\bT\u0010\u0004\"\u0017\u0010X\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bV\u0010\u0002\u001a\u0004\bW\u0010\u0004\"\u0017\u0010[\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bY\u0010\u0002\u001a\u0004\bZ\u0010\u0004\"\u0017\u0010^\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\\\u0010\u0002\u001a\u0004\b]\u0010\u0004\"\u0017\u0010a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b_\u0010\u0002\u001a\u0004\b`\u0010\u0004\"\u0017\u0010d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bb\u0010\u0002\u001a\u0004\bc\u0010\u0004\"\u0017\u0010g\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\be\u0010\u0002\u001a\u0004\bf\u0010\u0004¨\u0006h"}, m122960d2 = {"Lv/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/d0;", "getEase", "()Lv/d0;", "Ease", "b", "getEaseOut", "EaseOut", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEaseIn", "EaseIn", "d", "m", "EaseInOut", "e", "getEaseInSine", "EaseInSine", PhoneLaunchActivity.TAG, "getEaseOutSine", "EaseOutSine", "g", "getEaseInOutSine", "EaseInOutSine", "h", "getEaseInCubic", "EaseInCubic", "i", "getEaseOutCubic", "EaseOutCubic", "j", "getEaseInOutCubic", "EaseInOutCubic", "k", "getEaseInQuint", "EaseInQuint", "l", "getEaseOutQuint", "EaseOutQuint", "getEaseInOutQuint", "EaseInOutQuint", "n", "getEaseInCirc", "EaseInCirc", "o", "getEaseOutCirc", "EaseOutCirc", "p", "getEaseInOutCirc", "EaseInOutCirc", "q", "getEaseInQuad", "EaseInQuad", "r", "getEaseOutQuad", "EaseOutQuad", "s", "getEaseInOutQuad", "EaseInOutQuad", "t", "getEaseInQuart", "EaseInQuart", "u", "getEaseOutQuart", "EaseOutQuart", Defaults.ABLY_VERSION_PARAM, "getEaseInOutQuart", "EaseInOutQuart", "w", "getEaseInExpo", "EaseInExpo", "x", "getEaseOutExpo", "EaseOutExpo", "y", "getEaseInOutExpo", "EaseInOutExpo", "z", "getEaseInBack", "EaseInBack", "A", "getEaseOutBack", "EaseOutBack", "B", "getEaseInOutBack", "EaseInOutBack", "C", "getEaseInElastic", "EaseInElastic", "D", "getEaseOutElastic", "EaseOutElastic", "E", "getEaseInOutElastic", "EaseInOutElastic", "F", "getEaseOutBounce", "EaseOutBounce", "G", "getEaseInBounce", "EaseInBounce", "H", "getEaseInOutBounce", "EaseInOutBounce", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.k0 */
/* loaded from: classes.dex */
public final class C76919k0 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76891d0 f312213a = new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76891d0 f312214b = new CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC76891d0 f312215c = new CubicBezierEasing(0.42f, 0.0f, 1.0f, 1.0f);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC76891d0 f312216d = new CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);

    /* renamed from: e */
    @NotNull
    public static final InterfaceC76891d0 f312217e = new CubicBezierEasing(0.12f, 0.0f, 0.39f, 0.0f);

    /* renamed from: f */
    @NotNull
    public static final InterfaceC76891d0 f312218f = new CubicBezierEasing(0.61f, 1.0f, 0.88f, 1.0f);

    /* renamed from: g */
    @NotNull
    public static final InterfaceC76891d0 f312219g = new CubicBezierEasing(0.37f, 0.0f, 0.63f, 1.0f);

    /* renamed from: h */
    @NotNull
    public static final InterfaceC76891d0 f312220h = new CubicBezierEasing(0.32f, 0.0f, 0.67f, 0.0f);

    /* renamed from: i */
    @NotNull
    public static final InterfaceC76891d0 f312221i = new CubicBezierEasing(0.33f, 1.0f, 0.68f, 1.0f);

    /* renamed from: j */
    @NotNull
    public static final InterfaceC76891d0 f312222j = new CubicBezierEasing(0.65f, 0.0f, 0.35f, 1.0f);

    /* renamed from: k */
    @NotNull
    public static final InterfaceC76891d0 f312223k = new CubicBezierEasing(0.64f, 0.0f, 0.78f, 0.0f);

    /* renamed from: l */
    @NotNull
    public static final InterfaceC76891d0 f312224l = new CubicBezierEasing(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: m */
    @NotNull
    public static final InterfaceC76891d0 f312225m = new CubicBezierEasing(0.83f, 0.0f, 0.17f, 1.0f);

    /* renamed from: n */
    @NotNull
    public static final InterfaceC76891d0 f312226n = new CubicBezierEasing(0.55f, 0.0f, 1.0f, 0.45f);

    /* renamed from: o */
    @NotNull
    public static final InterfaceC76891d0 f312227o = new CubicBezierEasing(0.0f, 0.55f, 0.45f, 1.0f);

    /* renamed from: p */
    @NotNull
    public static final InterfaceC76891d0 f312228p = new CubicBezierEasing(0.85f, 0.0f, 0.15f, 1.0f);

    /* renamed from: q */
    @NotNull
    public static final InterfaceC76891d0 f312229q = new CubicBezierEasing(0.11f, 0.0f, 0.5f, 0.0f);

    /* renamed from: r */
    @NotNull
    public static final InterfaceC76891d0 f312230r = new CubicBezierEasing(0.5f, 1.0f, 0.89f, 1.0f);

    /* renamed from: s */
    @NotNull
    public static final InterfaceC76891d0 f312231s = new CubicBezierEasing(0.45f, 0.0f, 0.55f, 1.0f);

    /* renamed from: t */
    @NotNull
    public static final InterfaceC76891d0 f312232t = new CubicBezierEasing(0.5f, 0.0f, 0.75f, 0.0f);

    /* renamed from: u */
    @NotNull
    public static final InterfaceC76891d0 f312233u = new CubicBezierEasing(0.25f, 1.0f, 0.5f, 1.0f);

    /* renamed from: v */
    @NotNull
    public static final InterfaceC76891d0 f312234v = new CubicBezierEasing(0.76f, 0.0f, 0.24f, 1.0f);

    /* renamed from: w */
    @NotNull
    public static final InterfaceC76891d0 f312235w = new CubicBezierEasing(0.7f, 0.0f, 0.84f, 0.0f);

    /* renamed from: x */
    @NotNull
    public static final InterfaceC76891d0 f312236x = new CubicBezierEasing(0.16f, 1.0f, 0.3f, 1.0f);

    /* renamed from: y */
    @NotNull
    public static final InterfaceC76891d0 f312237y = new CubicBezierEasing(0.87f, 0.0f, 0.13f, 1.0f);

    /* renamed from: z */
    @NotNull
    public static final InterfaceC76891d0 f312238z = new CubicBezierEasing(0.36f, 0.0f, 0.66f, -0.56f);

    /* renamed from: A */
    @NotNull
    public static final InterfaceC76891d0 f312205A = new CubicBezierEasing(0.34f, 1.56f, 0.64f, 1.0f);

    /* renamed from: B */
    @NotNull
    public static final InterfaceC76891d0 f312206B = new CubicBezierEasing(0.68f, -0.6f, 0.32f, 1.6f);

    /* renamed from: C */
    @NotNull
    public static final InterfaceC76891d0 f312207C = new InterfaceC76891d0() { // from class: v.e0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241003h(f14);
        }
    };

    /* renamed from: D */
    @NotNull
    public static final InterfaceC76891d0 f312208D = new InterfaceC76891d0() { // from class: v.f0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241007l(f14);
        }
    };

    /* renamed from: E */
    @NotNull
    public static final InterfaceC76891d0 f312209E = new InterfaceC76891d0() { // from class: v.g0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241005j(f14);
        }
    };

    /* renamed from: F */
    @NotNull
    public static final InterfaceC76891d0 f312210F = new InterfaceC76891d0() { // from class: v.h0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241006k(f14);
        }
    };

    /* renamed from: G */
    @NotNull
    public static final InterfaceC76891d0 f312211G = new InterfaceC76891d0() { // from class: v.i0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241002g(f14);
        }
    };

    /* renamed from: H */
    @NotNull
    public static final InterfaceC76891d0 f312212H = new InterfaceC76891d0() { // from class: v.j0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76919k0.m241004i(f14);
        }
    };

    /* renamed from: g */
    public static final float m241002g(float f14) {
        return 1 - f312210F.mo27573a(1.0f - f14);
    }

    /* renamed from: h */
    public static final float m241003h(float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        if (f14 == 1.0f) {
            return 1.0f;
        }
        float f15 = f14 * 10.0f;
        return (float) ((-((float) Math.pow(2.0f, f15 - 10.0f))) * Math.sin((f15 - 10.75f) * 2.0943951023931953d));
    }

    /* renamed from: i */
    public static final float m241004i(float f14) {
        return (((double) f14) < 0.5d ? 1 - f312210F.mo27573a(1.0f - (f14 * 2.0f)) : 1 + f312210F.mo27573a((f14 * 2.0f) - 1.0f)) / 2.0f;
    }

    /* renamed from: j */
    public static final float m241005j(float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        if (f14 == 1.0f) {
            return 1.0f;
        }
        if (0.0f > f14 || f14 > 0.5f) {
            return ((float) ((((float) Math.pow(r8, ((-20.0f) * f14) + 10.0f)) * Math.sin(((f14 * 20.0f) - 11.125f) * 1.3962634015954636d)) / 2.0f)) + 1.0f;
        }
        float f15 = f14 * 20.0f;
        return (float) ((-(((float) Math.pow(r0, f15 - 10.0f)) * Math.sin((f15 - 11.125f) * 1.3962634015954636d))) / 2.0f);
    }

    /* renamed from: k */
    public static final float m241006k(float f14) {
        if (f14 < 0.36363637f) {
            return 7.5625f * f14 * f14;
        }
        if (f14 < 0.72727275f) {
            float f15 = f14 - 0.54545456f;
            return (7.5625f * f15 * f15) + 0.75f;
        }
        if (f14 < 0.90909094f) {
            float f16 = f14 - 0.8181818f;
            return (7.5625f * f16 * f16) + 0.9375f;
        }
        float f17 = f14 - 0.95454544f;
        return (7.5625f * f17 * f17) + 0.984375f;
    }

    /* renamed from: l */
    public static final float m241007l(float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        if (f14 == 1.0f) {
            return 1.0f;
        }
        return (float) ((((float) Math.pow(2.0f, (-10.0f) * f14)) * Math.sin(((f14 * 10.0f) - 0.75f) * 2.0943951023931953d)) + 1.0f);
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC76891d0 m241008m() {
        return f312216d;
    }
}
