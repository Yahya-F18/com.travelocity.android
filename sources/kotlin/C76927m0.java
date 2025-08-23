package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Easing.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\r\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u0017\u0010\f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u000b\u0010\u0004¨\u0006\r"}, m122960d2 = {"Lv/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/d0;", "d", "()Lv/d0;", "FastOutSlowInEasing", "b", PhoneLaunchActivity.TAG, "LinearOutSlowInEasing", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "FastOutLinearInEasing", "e", "LinearEasing", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.m0 */
/* loaded from: classes.dex */
public final class C76927m0 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76891d0 f312260a = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76891d0 f312261b = new CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC76891d0 f312262c = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC76891d0 f312263d = new InterfaceC76891d0() { // from class: v.l0
        @Override // kotlin.InterfaceC76891d0
        /* renamed from: a */
        public final float mo27573a(float f14) {
            return C76927m0.m241040b(f14);
        }
    };

    @NotNull
    /* renamed from: c */
    public static final InterfaceC76891d0 m241041c() {
        return f312262c;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC76891d0 m241042d() {
        return f312260a;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC76891d0 m241043e() {
        return f312263d;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC76891d0 m241044f() {
        return f312261b;
    }

    /* renamed from: b */
    public static final float m241040b(float f14) {
        return f14;
    }
}
