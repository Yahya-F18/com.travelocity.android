package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecayAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00012\b\b\u0003\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lv/z;", "", "initialValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z;FF)F", "T", "frictionMultiplier", "absVelocityThreshold", "b", "(FF)Lv/z;", "Lv/p0;", "d", "(Lv/p0;)Lv/z;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.b0 */
/* loaded from: classes.dex */
public final class C76883b0 {
    /* renamed from: a */
    public static final float m240851a(@NotNull InterfaceC76970z<Float> interfaceC76970z, float f14, float f15) {
        return ((C76926m) interfaceC76970z.mo240833a(C76885b2.m240862e(FloatCompanionObject.f160314a)).mo240928d(C76946r.m241081a(f14), C76946r.m241081a(f15))).getValue();
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC76970z<T> m240852b(float f14, float f15) {
        return m240854d(new C76943q0(f14, f15));
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC76970z m240853c(float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        if ((i14 & 2) != 0) {
            f15 = 0.1f;
        }
        return m240852b(f14, f15);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC76970z<T> m240854d(@NotNull InterfaceC76939p0 interfaceC76939p0) {
        return new C76879a0(interfaceC76939p0);
    }
}
